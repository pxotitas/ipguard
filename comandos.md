# Comandos e permissões

Todos os comandos precisam de `ipguard.admin`, que os operadores têm por padrão.

| Comando | O que faz |
|---|---|
| `/ipguard lookup <jogador\|ip>` | Mostra os IPs vinculados a um jogador, ou de quem é um IP, com a última vez que foi usado |
| `/ipguard unlink <jogador\|ip>` | Libera os IPs de um jogador, ou um IP específico |
| `/ipguard share <ip>` | Deixa qualquer número de contas jogar desse IP |
| `/ipguard unshare <ip>` | Volta esse IP pra uma conta só |
| `/ipguard exempt <jogador>` | Essa conta nunca é bloqueada. O jogador precisa ter entrado pelo menos uma vez |
| `/ipguard unexempt <jogador>` | Remove a exceção |
| `/ipguard reload` | Recarrega a config e o arquivo de vínculos |

## Um caso comum

Um amigo diz que não consegue entrar. Procure no console a linha `Blocked ... which is linked to ...`, ou rode `/ipguard lookup <ip dele>`. Se for irmão ou conexão compartilhada, rode `/ipguard share <ip>`. Se alguém entrou uma vez da casa de um amigo e ficou com o IP, `/ipguard unlink <ip>` libera.
