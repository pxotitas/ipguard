package ipguard.px

import com.mojang.brigadier.arguments.StringArgumentType
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import java.text.SimpleDateFormat
import java.util.Date
import java.util.UUID

class IPGuardCommand(
    private val settings: Settings,
    private val store: LinkStore,
) {
    private val dates = SimpleDateFormat("yyyy-MM-dd HH:mm")

    fun register(commands: Commands) {
        commands.register(
            Commands.literal("ipguard")
                .requires { it.sender.hasPermission("ipguard.admin") }
                .then(Commands.literal("lookup").then(target(::lookup)))
                .then(Commands.literal("unlink").then(target(::unlink)))
                .then(Commands.literal("share").then(target { ctx, ip -> share(ctx, ip, true) }))
                .then(Commands.literal("unshare").then(target { ctx, ip -> share(ctx, ip, false) }))
                .then(Commands.literal("exempt").then(target { ctx, name -> exempt(ctx, name, true) }))
                .then(Commands.literal("unexempt").then(target { ctx, name -> exempt(ctx, name, false) }))
                .then(Commands.literal("reload").executes {
                    settings.load()
                    store.load()
                    reply(it, "IPGuard reloaded.")
                    1
                })
                .build(),
            "Manage the one-account-per-IP rule.",
        )
    }

    private fun target(action: (CommandContext<CommandSourceStack>, String) -> Int) =
        Commands.argument("target", StringArgumentType.word())
            .executes { action(it, StringArgumentType.getString(it, "target")) }

    private fun lookup(ctx: CommandContext<CommandSourceStack>, target: String): Int {
        val links = if (isIp(target)) listOfNotNull(store.owner(target)) else store.linksNamed(target)
        if (links.isEmpty()) {
            reply(ctx, "Nothing linked to $target.")
            return 0
        }
        links.forEach { reply(ctx, "${it.ip} -> ${it.name} (last seen ${dates.format(Date(it.lastSeen))})") }
        return 1
    }

    private fun unlink(ctx: CommandContext<CommandSourceStack>, target: String): Int {
        val removed = if (isIp(target)) listOfNotNull(store.unlink(target))
        else store.linksNamed(target).mapNotNull { store.unlink(it.ip) }
        reply(ctx, if (removed.isEmpty()) "Nothing linked to $target." else "Freed ${removed.joinToString { it.ip }}.")
        return removed.size
    }

    private fun share(ctx: CommandContext<CommandSourceStack>, ip: String, shared: Boolean): Int {
        if (!isIp(ip)) {
            reply(ctx, "$ip is not an IP address.", NamedTextColor.RED)
            return 0
        }
        if (shared) settings.sharedIps += ip else settings.sharedIps -= ip
        settings.save()
        reply(ctx, if (shared) "$ip can now be used by any number of accounts." else "$ip is back to one account.")
        return 1
    }

    private fun exempt(ctx: CommandContext<CommandSourceStack>, name: String, exempt: Boolean): Int {
        val uuid = resolve(name)
        if (uuid == null) {
            reply(ctx, "Unknown player $name. They need to have joined once.", NamedTextColor.RED)
            return 0
        }
        if (exempt) settings.exempt += uuid else settings.exempt -= uuid
        settings.save()
        reply(ctx, if (exempt) "$name is now exempt." else "$name is no longer exempt.")
        return 1
    }

    private fun resolve(name: String): UUID? =
        store.linksNamed(name).firstOrNull()?.uuid ?: Bukkit.getOfflinePlayerIfCached(name)?.uniqueId

    private fun isIp(value: String) = value.contains('.') || value.contains(':')

    private fun reply(ctx: CommandContext<CommandSourceStack>, text: String, color: NamedTextColor = NamedTextColor.GRAY) {
        ctx.source.sender.sendMessage(Component.text(text, color))
    }
}
