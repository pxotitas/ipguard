# Como funciona

Cada endereço de IP fica vinculado a no máximo uma conta. Os vínculos ficam em `plugins/IPGuard/links.yml` e são salvos assim que mudam.

Quando alguém tenta entrar:

1. Se o IP estiver em `shared-ips`, ou a conta estiver em `exempt`, a pessoa entra e nada é vinculado.
2. Se o IP ainda não tiver vínculo, ele é vinculado a essa conta e a pessoa entra.
3. Se o IP já for da própria conta, a pessoa entra e o vínculo é atualizado.
4. Se o IP for de outra conta, a pessoa é expulsa com a `kick-message` antes de entrar. O console registra quem tentou e de quem é o IP.

## Troca de IP

Muitas operadoras trocam o seu IP de vez em quando. Com `follow-account: true` (o padrão), quando uma conta entra de um IP novo, o IP antigo é liberado. Assim a mesma pessoa continua jogando e o IP antigo fica livre pra outra.

Com `follow-account: false`, a conta mantém todos os IPs que já usou até eles expirarem ou um admin liberar.

## Expiração

IPs que nenhuma conta usou por `expire-days` dias são liberados sozinhos. A checagem roda uma vez por hora.

## Conexões compartilhadas

Alguns jogadores realmente dividem o IP: irmãos no mesmo Wi-Fi, ou operadoras que colocam várias casas atrás de um único IP público (CGNAT, comum em dados móveis e em algumas fibras). Pra esses casos, use `/ipguard share <ip>` pra liberar o IP pra várias contas, ou `/ipguard exempt <jogador>` pra uma conta só.

## Limites

Só pelo IP não dá pra diferenciar pessoas. VPN e dados móveis geram IPs novos com facilidade, então o IPGuard segura jogador honesto em uma conta, mas não para quem estiver determinado a burlar. Use junto com moderação.
