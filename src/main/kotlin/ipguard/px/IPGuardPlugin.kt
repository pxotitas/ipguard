package ipguard.px

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import org.bukkit.plugin.java.JavaPlugin

class IPGuardPlugin : JavaPlugin() {
    override fun onEnable() {
        saveDefaultConfig()
        val settings = Settings(this).apply { load() }
        val store = LinkStore(this).apply { load() }

        server.pluginManager.registerEvents(LoginListener(settings, store, logger), this)
        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) {
            IPGuardCommand(settings, store).register(it.registrar())
        }
        server.scheduler.runTaskTimerAsynchronously(this, Runnable {
            val freed = store.expire(settings.expireDays)
            if (freed > 0) logger.info("Freed $freed IP(s) that went unused for ${settings.expireDays} days.")
        }, 20L * 60, 20L * 60 * 60)
    }
}
