#  Coleta de Óleo

Aplicação desktop em Java para organizar o descarte correto de óleo de cozinha usado. Trabalho da disciplina de Programação Orientada a Objetos.

**[Vídeo de demonstração](https://youtu.be/4qebPQCnztk)**

## O problema

O óleo jogado na pia entope encanamentos e contamina a água. O sistema registra pontos de coleta, moradores vinculados a cada ponto e as coletas realizadas, para que o óleo possa virar biodiesel ou sabão.

Relacionado aos ODS 6 (Água Potável e Saneamento), 11 (Cidades Sustentáveis) e 12 (Consumo e Produção Responsáveis).

## Funcionalidades

- CRUD completo de Pontos de Coleta, Moradores, Coletas e Usuários
- Login com dois perfis de acesso e senhas armazenadas como hash SHA-256
- Validação dos campos, com mensagens de erro no formulário

| Perfil | Permissões |
|---|---|
| Administrador | CRUD de todas as entidades |
| Operador | CRUD de Moradores e Coletas, consulta de Pontos de Coleta |

## Tecnologias

Java 21 · JavaFX (sem FXML) · JDBC · MySQL · Gradle

## Arquitetura

| Camada | Pacote |
|---|---|
| Fronteira (telas) | `coletaoleo.fronteira` |
| Controle | `coletaoleo.controle` |
| Entidade | `coletaoleo.entidade` |
| DAO (interfaces e JDBC) | `coletaoleo.dao` |
| Segurança | `coletaoleo.seguranca` |

## Como executar

1. Execute o `database.sql` no MySQL. **Atenção:** ele apaga e recria o banco `coleta_oleo`.
2. Informe seu usuário e senha do MySQL em `app/src/main/java/coletaoleo/dao/Conexao.java`.
3. Use um JDK 21 com JavaFX (ex.: BellSoft Liberica Full).
4. Rode `./gradlew run` (Windows: `gradlew.bat run`).

Usuários de teste: `admin / admin123` e `operador / operador123`.

