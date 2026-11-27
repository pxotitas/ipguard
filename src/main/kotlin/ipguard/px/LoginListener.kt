package ipguard.px

import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.AsyncPlayerPreLoginEvent
import java.util.logging.Logger

class LoginListener(
    private val settings: Settings,
    private val store: LinkStore,
    private val logger: Logger,
) : Listener {

    @EventHandler(priority = EventPriority.HIGH)
    fun onPreLogin(event: AsyncPlayerPreLoginEvent) {
        if (event.loginResult != AsyncPlayerPreLoginEvent.Result.ALLOWED) return
        val ip = event.address.hostAddress
        val uuid = event.uniqueId
        if (ip in settings.sharedIps || uuid in settings.exempt) return

        val owner = store.owner(ip)
        if (owner != null && owner.uuid != uuid) {
            event.disallow(AsyncPlayerPreLoginEvent.Result.KICK_OTHER, settings.kickMessage)
            logger.info("Blocked ${event.name} from $ip, which is linked to ${owner.name}.")
            return
        }
        if (settings.followAccount) {
            store.unlinkAccount(uuid, except = ip)
        }
        store.link(ip, uuid, event.name)
    }
}
