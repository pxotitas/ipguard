# Configuration

`plugins/IPGuard/config.yml`:

```yaml
follow-account: true
expire-days: 30
shared-ips: []
exempt: []
kick-message: "<red>This connection is already linked to another account.</red><newline><gray>Only one account per IP can play here. Talk to an admin if this is a mistake.</gray>"
```

| Key | What it does |
|---|---|
| `follow-account` | When an account joins from a new IP, free its old one. Keeps players with changing IPs from getting locked out. |
| `expire-days` | Free IPs nobody has used for this many days. `0` turns it off. |
| `shared-ips` | IPs where any number of accounts may play. Managed with `/ipguard share` and `/ipguard unshare`. |
| `exempt` | Account UUIDs that are never blocked. Managed with `/ipguard exempt` and `/ipguard unexempt`. |
| `kick-message` | Shown to blocked players. Uses [MiniMessage](https://docs.papermc.io/adventure/minimessage/format/). |

Run `/ipguard reload` after editing the file by hand.
