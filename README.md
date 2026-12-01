# Rede Museu

Sistema desenvolvido em Java com Spring Boot para o gerenciamento de museus, exposições, curadores, obras de arte e prêmios.

## Entidades e relacionamentos

- **Museu:** pode possuir várias exposições.
- **Curador:** pode ser responsável por várias exposições.
- **Exposição:** pertence a um museu, possui um curador responsável, pode conter várias obras e receber vários prêmios.
- **Obra:** pertence a uma única exposição.
- **Prêmio:** está vinculado a uma única exposição, que pode receber vários prêmios.

## Regras de negócio

- Toda exposição deve estar vinculada a um museu e a um curador existentes.
- Toda obra deve pertencer a uma exposição existente.
- Todo prêmio deve estar associado a uma exposição existente.
- Os campos obrigatórios e os dados numéricos e de datas passam por validações.
- Uma exposição pode possuir várias obras e receber vários prêmios.

## Configuração

Configure o arquivo `src/main/resources/application.properties` com as informações de conexão ao MySQL, incluindo endereço, porta, nome do banco, usuário e senha.
