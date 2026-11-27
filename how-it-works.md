# How it works

Every IP address is linked to at most one account. The links live in `plugins/IPGuard/links.yml` and are saved the moment they change.

When someone tries to join:

1. If their IP is in `shared-ips`, or their account is in `exempt`, they get in and nothing is linked.
2. If the IP isn't linked yet, it's linked to them and they get in.
3. If the IP is linked to their own account, they get in and the link is refreshed.
4. If the IP is linked to another account, they're kicked with `kick-message` before joining. The console logs who tried and who owns the IP.

## Changing IPs

Many internet providers change your IP now and then. With `follow-account: true` (the default), when an account joins from a new IP, its old IP is freed, so the same person can keep playing and the old IP is open for someone else.

With `follow-account: false`, an account keeps every IP it ever used until they expire or an admin frees them.

## Expiry

IPs that no account has used for `expire-days` days are freed automatically. The check runs once an hour.

## Shared connections

Some players really do share an IP: siblings on the same Wi-Fi, or providers that put many homes behind one public IP (CGNAT, common on mobile and some fiber providers). For those, use `/ipguard share <ip>` so any number of accounts can play from it, or `/ipguard exempt <player>` for a single account.

## Limits

An IP check can't tell people apart on its own. VPNs and mobile data give new IPs easily, so IPGuard keeps honest players to one account but won't stop someone determined. Use it together with moderation.
