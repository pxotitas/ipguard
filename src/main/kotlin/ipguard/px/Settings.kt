package ipguard.px

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class Settings(private val plugin: JavaPlugin) {
    var followAccount = true
        private set
    var expireDays = 30
        private set
    var kickMessage: Component = Component.empty()
        private set
    val sharedIps: MutableSet<String> = ConcurrentHashMap.newKeySet()
    val exempt: MutableSet<UUID> = ConcurrentHashMap.newKeySet()

    fun load() {
        plugin.reloadConfig()
        val config = plugin.config
        followAccount = config.getBoolean("follow-account", true)
        expireDays = config.getInt("expire-days", 30)
        kickMessage = MiniMessage.miniMessage().deserialize(config.getString("kick-message", "")!!)
        sharedIps.clear()
        sharedIps += config.getStringList("shared-ips")
        exempt.clear()
        exempt += config.getStringList("exempt").mapNotNull { runCatching { UUID.fromString(it) }.getOrNull() }
    }

    fun save() {
        plugin.config.set("shared-ips", sharedIps.sorted())
        plugin.config.set("exempt", exempt.map(UUID::toString).sorted())
        plugin.saveConfig()
    }
}
