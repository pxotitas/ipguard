<p align="center"><img src="assets/banner.png" alt="ipguard"></p>

# IPGuard documentation

IPGuard lets only one account play from each IP address. It checks before the player loads into the world, so a blocked alt never touches the server.

[Leia em português](https://github.com/pxotitas/ipguard/tree/docs-pt)

- [How it works](how-it-works.md)
- [Configuration](configuration.md)
- [Commands and permissions](commands.md)

## Requirements

- Paper 26.3
- Java 25
- Internet access on first boot, so Paper can download the Kotlin standard library

## Installing

1. Put `ipguard-1.0.0.jar` in `plugins/`.
2. Restart the server.
3. Edit `plugins/IPGuard/config.yml` if you need to, then run `/ipguard reload`.

If you used the IPLogin plugin before, remove it. IPGuard replaces it and doesn't read its data.
