<p align="center"><img src="assets/banner.png" alt="ipguard"></p>

# Documentação do IPGuard

O IPGuard deixa só uma conta jogar por endereço de IP. A checagem acontece antes do jogador carregar no mundo, então uma conta secundária bloqueada nem chega a entrar no servidor.

[Read in English](https://github.com/pxotitas/ipguard/tree/docs)

- [Como funciona](como-funciona.md)
- [Configuração](configuracao.md)
- [Comandos e permissões](comandos.md)

## Requisitos

- Paper 26.3
- Java 25
- Internet na primeira inicialização, pra o Paper baixar a biblioteca padrão do Kotlin

## Instalação

1. Coloque o `ipguard-1.0.0.jar` em `plugins/`.
2. Reinicie o servidor.
3. Se precisar, edite `plugins/IPGuard/config.yml` e rode `/ipguard reload`.

Se você usava o plugin IPLogin, remova ele. O IPGuard substitui o IPLogin e não lê os dados dele.
