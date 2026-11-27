<p align="center"><img src="assets/banner.png" alt="ipguard"></p>

<p align="center">
  <a href="https://github.com/pxotitas/ipguard/tree/docs">Documentation</a> ·
  <a href="https://github.com/pxotitas/ipguard/tree/docs-pt">Documentação</a>
</p>

IPGuard lets only one account play from each IP address on a Paper server. It's a maintained replacement for IPLogin's alt blocking, written in Kotlin.

- **Checks before joining.** Blocked accounts are stopped at pre-login, before they load into the world.
- **Follows dynamic IPs.** When an account joins from a new IP, its old one is freed, so players whose IP changes don't get locked out.
- **Expires old links** after 30 days without use.
- **Shared IPs and exemptions** for siblings on the same Wi-Fi or providers behind CGNAT.
- **Saves right away** to `links.yml`, so a crash doesn't lose anything.

## Requirements

- Paper 26.3
- Java 25

## Build

```
./gradlew build
```

The jar ends up in `build/libs`. The Kotlin standard library isn't bundled; Paper downloads it on first boot through `plugin.yml` `libraries`.

## Layout

```
src/main/kotlin/ipguard/px
├── IPGuardPlugin.kt    wiring and the hourly expiry task
├── Settings.kt         config.yml
├── LinkStore.kt        ip to account links, links.yml
├── LoginListener.kt    the pre-login check
└── IPGuardCommand.kt   /ipguard
```
