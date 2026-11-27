# Configuração

`plugins/IPGuard/config.yml`:

```yaml
follow-account: true
expire-days: 30
shared-ips: []
exempt: []
kick-message: "<red>This connection is already linked to another account.</red><newline><gray>Only one account per IP can play here. Talk to an admin if this is a mistake.</gray>"
```

| Chave | O que faz |
|---|---|
| `follow-account` | Quando uma conta entra de um IP novo, libera o antigo. Evita que quem tem IP dinâmico fique trancado pra fora. |
| `expire-days` | Libera IPs que ninguém usou por esse número de dias. `0` desliga. |
| `shared-ips` | IPs onde qualquer número de contas pode jogar. Gerenciado com `/ipguard share` e `/ipguard unshare`. |
| `exempt` | UUIDs de contas que nunca são bloqueadas. Gerenciado com `/ipguard exempt` e `/ipguard unexempt`. |
| `kick-message` | Mensagem mostrada pra quem é bloqueado. Usa [MiniMessage](https://docs.papermc.io/adventure/minimessage/format/). Pode traduzir à vontade. |

Rode `/ipguard reload` depois de editar o arquivo na mão.
