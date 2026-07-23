# Relatorio de continuidade - 2026-07-22 - Continente 3D

Projeto: Simulador de Mundo Vivo para RPG de Fantasia

Pasta atual:

```text
C:\Users\davia\OneDrive\Área de Trabalho\Simulador-de-Mundo
```

Repositorio:

```text
https://github.com/DaviBittencourtAlvarenga/Simulador-de-Mundo.git
```

## Objetivo

Relatorio incremental que complementa os dois relatorios anteriores. Registra a configuracao desta maquina e a primeira versao funcional do continente Dewelight em 3D.

## Estado geral

O projeto continua com backend Java 17/Spring Boot, PostgreSQL, JPA e Flyway, alem do frontend estatico em Three.js. O backend nao foi alterado nesta etapa.

O frontend agora possui planeta 3D, navegacao por camadas e uma cena 3D independente para Dewelight. O terreno e gerado pelo mapa de relevo, pode ser girado por arraste e aproximado com a roda do mouse. O mar atual e plano e estatico.

## Estado do Git

```text
Branch: dessenvolvendo/casa
Commit: 2e78d85 Fazer continente em 3D
Arvore de trabalho: limpa no momento da verificacao
```

Historico recente:

```text
2e78d85 Fazer continente em 3D
bb22373 Ajustes/iniciais (#1)
6b3aed9 Primeira versao do simulador de mundo vivo
```

Se a branch ainda nao estiver no GitHub:

```powershell
git push -u origin dessenvolvendo/casa
```

Observacao: o nome atual da branch possui `dessenv​olvendo` com dois `s`.

## Programas e dependencias

Confirmados nesta maquina:

```text
Git 2.54.0
Java Temurin JDK 17.0.19
Apache Maven 3.9.16
Python 3.14.6
Node.js 24.17.0
PostgreSQL 18.1
```

O servico `postgresql-x64-18` esta em execucao.

Caminhos locais:

```text
Java: C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot
Maven: C:\Users\davia\OneDrive\Documentos\apache-maven-3.9.16
PostgreSQL: C:\Program Files\PostgreSQL\18
```

Nao e necessario baixar outro programa para continuar a versao atual. IntelliJ/VS Code e DBeaver/pgAdmin sao opcionais.

Se `mvn` nao for reconhecido, conferir:

```text
JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot
MAVEN_HOME=C:\Users\davia\OneDrive\Documentos\apache-maven-3.9.16
Path: %JAVA_HOME%\bin e %MAVEN_HOME%\bin
```

Configuracao temporaria:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot"
$env:Path += ";C:\Users\davia\OneDrive\Documentos\apache-maven-3.9.16\bin"
```

## Validacoes

```text
Tests run: 28, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Frontend validado com:

```powershell
node --check src\main\resources\static\planet.js
```

Resultado: sem erros de sintaxe.

## Continente 3D

Arquivos principais:

```text
src/main/resources/static/planet.js
src/main/resources/static/styles.css
src/main/resources/static/assets/mapa_relevo.png
```

Tambem existe `assets/mapa_relevo.png~`, aparentemente um backup de editor. Ele nao e usado pelo frontend. Conferir antes de remover.

Escala de cores:

```text
preto = agua ou area sem terreno
verde = areas baixas
amarelo = elevacao intermediaria
laranja = areas altas
vermelho = montanhas e picos
```

O `planet.js` carrega a imagem, amostra os pixels, converte cores em altura, ignora triangulos nas areas pretas e gera uma `BufferGeometry`. A propria imagem e aplicada como textura. Um plano azul representa o mar.

Resolucao atual: `160 x 128` segmentos. A cena possui camera, renderer e `OrbitControls` proprios.

Outra imagem pode substituir a atual mantendo o caminho `src/main/resources/static/assets/mapa_relevo.png`. Apos substituir, usar `Ctrl + F5`.

## Experimentos removidos

Foram testados e depois completamente desfeitos:

- biomas e cores procedurais;
- mar animado manual;
- texturas PBR do Poly Haven;
- addon `Water.js`.

Estado final: nenhuma textura externa permanece, o mar e estatico e o continente usa `mapa_relevo.png` como textura.

## Rodar o frontend

```powershell
cd "C:\Users\davia\OneDrive\Área de Trabalho\Simulador-de-Mundo\src\main\resources\static"
python -m http.server 3000
```

Abrir `http://localhost:3000`, entrar no menu e selecionar `Continentes`. Para parar: `Ctrl + C`.

## Rodar os testes

```powershell
cd "C:\Users\davia\OneDrive\Área de Trabalho\Simulador-de-Mundo"
mvn test
```

Alternativa sem Maven no `Path`:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot"
& "C:\Users\davia\OneDrive\Documentos\apache-maven-3.9.16\bin\mvn.cmd" test
```

## Identidade Git

```powershell
git config user.name "Davi Bittencourt Alvarenga"
git config user.email "davi.alvabitten@gmail.com"
```

## Proximos passos recomendados

1. Conferir visualmente o relevo mais recente.
2. Ajustar `colorToElevation` se as alturas precisarem mudar.
3. Ajustar camera, inclinacao e escala.
4. Decidir se `mapa_relevo.png~` deve ser removido.
5. Enviar `dessenv​olvendo/casa` ao GitHub.
6. Adicionar marcadores 3D das cinco cidades.
7. Definir coordenadas das cidades.
8. Ligar continentes, regioes e cidades aos endpoints reais.
9. Fazer experimentos visuais futuros em branch separada.

## Preferencias do usuario

- Evolucao incremental e explicacoes passo a passo.
- Alteracoes visuais faceis de comparar e reverter.
- Evitar dependencias e assets antes de validar o resultado.
- Manter o mapa de relevo facilmente substituivel.
- Preservar a versao anterior antes de novos experimentos.

## Prompt para o proximo Codex

```text
Estou continuando o projeto "Simulador de Mundo Vivo para RPG de Fantasia".
Leia os relatorios da pasta outputs, terminando em
relatorio_2026-07-22_continuidade_codex_continente_3d.md.

O backend usa Java 17/Spring Boot e o frontend usa Three.js.
A branch atual e dessenvolvendo/casa e o commit do continente 3D e 2e78d85.

Antes de alterar arquivos:
1. confira git status e git log;
2. confira planet.js e styles.css;
3. abra mapa_relevo.png;
4. preserve a versao atual do continente 3D;
5. explique cada mudanca passo a passo.
```
