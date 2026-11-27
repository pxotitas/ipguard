# Commands and permissions

Every command needs `ipguard.admin`, which operators have by default.

| Command | What it does |
|---|---|
| `/ipguard lookup <player\|ip>` | Shows which IPs a player is linked to, or which player owns an IP, with the last time it was used |
| `/ipguard unlink <player\|ip>` | Frees a player's IPs, or a single IP |
| `/ipguard share <ip>` | Lets any number of accounts play from that IP |
| `/ipguard unshare <ip>` | Puts that IP back to one account |
| `/ipguard exempt <player>` | That account is never blocked. The player must have joined at least once |
| `/ipguard unexempt <player>` | Removes the exemption |
| `/ipguard reload` | Reloads the config and the links file |

## A typical case

A friend says they can't join. Check the console for the `Blocked ... which is linked to ...` line, or run `/ipguard lookup <their ip>`. If it's a sibling or a shared connection, run `/ipguard share <ip>`. If someone joined from a friend's house once and took the IP, `/ipguard unlink <ip>` frees it.
