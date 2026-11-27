package ipguard.px

import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.java.JavaPlugin
import java.io.File
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

data class Link(val ip: String, val uuid: UUID, val name: String, val lastSeen: Long)

class LinkStore(private val plugin: JavaPlugin) {
    private val file = File(plugin.dataFolder, "links.yml")
    private val links = ConcurrentHashMap<String, Link>()

    fun load() {
        links.clear()
        val yaml = YamlConfiguration.loadConfiguration(file)
        for (entry in yaml.getMapList("links")) {
            val ip = entry["ip"] as? String ?: continue
            val uuid = runCatching { UUID.fromString(entry["uuid"] as String) }.getOrNull() ?: continue
            val name = entry["name"] as? String ?: "?"
            val lastSeen = (entry["last-seen"] as? Number)?.toLong() ?: System.currentTimeMillis()
            links[ip] = Link(ip, uuid, name, lastSeen)
        }
    }

    fun owner(ip: String): Link? = links[ip]

    fun linksOf(uuid: UUID): List<Link> = links.values.filter { it.uuid == uuid }

    fun linksNamed(name: String): List<Link> = links.values.filter { it.name.equals(name, ignoreCase = true) }

    fun link(ip: String, uuid: UUID, name: String) {
        links[ip] = Link(ip, uuid, name, System.currentTimeMillis())
        save()
    }

    fun unlink(ip: String): Link? = links.remove(ip)?.also { save() }

    fun unlinkAccount(uuid: UUID, except: String? = null): List<Link> {
        val removed = linksOf(uuid).filter { it.ip != except }
        if (removed.isNotEmpty()) {
            removed.forEach { links.remove(it.ip) }
            save()
        }
        return removed
    }

    fun expire(days: Int): Int {
        if (days <= 0) return 0
        val cutoff = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(days.toLong())
        val stale = links.values.filter { it.lastSeen < cutoff }
        if (stale.isNotEmpty()) {
            stale.forEach { links.remove(it.ip) }
            save()
        }
        return stale.size
    }

    @Synchronized
    fun save() {
        val yaml = YamlConfiguration()
        yaml.set("links", links.values.sortedBy { it.name.lowercase() }.map {
            mapOf("ip" to it.ip, "uuid" to it.uuid.toString(), "name" to it.name, "last-seen" to it.lastSeen)
        })
        file.parentFile.mkdirs()
        val temp = File(file.parentFile, "links.yml.tmp")
        yaml.save(temp)
        if (!temp.renameTo(file)) {
            file.delete()
            temp.renameTo(file)
        }
    }
}
