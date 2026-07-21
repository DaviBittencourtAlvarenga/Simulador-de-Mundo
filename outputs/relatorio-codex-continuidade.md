# Relatorio para continuidade no Codex

Data do relatorio: 2026-07-21

Projeto: Simulador de Mundo Vivo para RPG de Fantasia

Pasta local principal:

```text
C:\Users\tharc\Documents\Codex\2026-07-21\files-mentioned-by-the-user-projeto-2
```

Repositorio GitHub:

```text
https://github.com/DaviBittencourtAlvarenga/Simulador-de-Mundo.git
```

## Objetivo geral

O projeto e um simulador de mundo vivo para RPG de fantasia. A ideia e permitir criar mundos, cidades, familias, personagens, profissoes e eventos historicos, com passagem de tempo e simulacoes futuras de nascimento, morte, crescimento populacional, eventos sociais, economia, politica e historia emergente.

O usuario quer desenvolver de forma incremental, entendendo cada etapa. A preferencia definida foi usar Java com Spring Boot no backend, com PostgreSQL, Flyway e APIs REST. No frontend, foi iniciado um prototipo visual do planeta, inicialmente em canvas 2D e depois migrado para Three.js.

## Estado atual do projeto

O projeto contem:

- backend Spring Boot parcialmente estruturado;
- modelo de dominio inicial;
- migrations SQL com Flyway;
- testes de controller;
- frontend estatico servido temporariamente na porta `3000`;
- tela 3D inicial com planeta interativo usando Three.js;
- menu lateral simples com botao de tres tracos;
- assets locais do Three.js dentro do projeto.

## Como rodar a tela visual atual

No PowerShell:

```powershell
cd "C:\Users\tharc\Documents\Codex\2026-07-21\files-mentioned-by-the-user-projeto-2\src\main\resources\static"
python -m http.server 3000
```

Depois abrir:

```text
http://localhost:3000/
```

Enquanto estiver usando, deixar essa janela do PowerShell aberta. Para parar, usar `Ctrl + C`.

## Programas e dependencias para instalar em outra maquina

Esta secao e importante para continuar em um computador novo.

### Obrigatorio para abrir e editar o projeto

Instalar:

1. Git for Windows

Site:

```text
https://git-scm.com/download/win
```

Uso:

- clonar o repositorio;
- fazer commits;
- enviar alteracoes para o GitHub.

Comandos para conferir:

```powershell
git --version
```

2. Java JDK 17

Pode instalar uma distribuicao como Temurin/Adoptium.

Site:

```text
https://adoptium.net/temurin/releases/?version=17
```

Uso:

- compilar e rodar o backend Spring Boot.

Comando para conferir:

```powershell
java -version
```

O resultado deve indicar Java 17.

3. Apache Maven 3.9 ou superior

Site:

```text
https://maven.apache.org/download.cgi
```

Uso:

- baixar dependencias Java;
- rodar testes;
- iniciar o Spring Boot.

Comando para conferir:

```powershell
mvn -version
```

Observacao: na maquina atual, o Maven esta instalado manualmente em:

```text
C:\Users\tharc\Desktop\Nova pasta\apache-maven-3.9.16\bin\mvn.cmd
```

No computador novo, o ideal e colocar o Maven no `PATH`, para poder usar apenas `mvn`.

4. Python 3

Site:

```text
https://www.python.org/downloads/windows/
```

Uso atual:

- servir a tela estatica em `localhost:3000`.

Comando para conferir:

```powershell
python --version
```

5. Navegador moderno

Recomendado:

- Google Chrome;
- Microsoft Edge.

Uso:

- abrir a tela Three.js em `http://localhost:3000/`.

### Obrigatorio para rodar o backend com banco

6. PostgreSQL

Site:

```text
https://www.postgresql.org/download/windows/
```

Uso:

- banco de dados principal do backend.

O projeto usa Spring Boot + JPA + Flyway. As configuracoes devem ser conferidas em:

```text
src/main/resources/application.properties
```

Ao configurar em outra maquina, sera necessario criar o banco conforme o nome usado nesse arquivo e garantir usuario/senha compativeis.

7. Cliente de banco opcional

Opcional, mas recomendado:

- DBeaver;
- pgAdmin.

Uso:

- visualizar tabelas;
- conferir migrations;
- inspecionar dados do mundo simulado.

### Recomendado para desenvolvimento

8. IDE/editor

Recomendado:

- IntelliJ IDEA Community;
- Visual Studio Code;
- Eclipse.

Para Java/Spring Boot, IntelliJ IDEA Community costuma ser a opcao mais confortavel.

9. Node.js

Site:

```text
https://nodejs.org/
```

Uso atual:

- validar sintaxe do JavaScript com `node --check`.

Comando para conferir:

```powershell
node --version
```

Observacao: a tela atual nao depende de `npm install`, porque o Three.js foi salvo localmente em:

```text
src/main/resources/static/vendor/three
```

Mesmo assim, Node.js e recomendado para validacoes e futura evolucao do frontend.

### Dependencias Java do projeto

As dependencias Java ficam no `pom.xml` e o Maven baixa automaticamente. Principais dependencias:

- Spring Boot Web;
- Spring Boot Data JPA;
- Spring Boot Validation;
- Flyway;
- PostgreSQL Driver;
- Spring Boot Test.

Em uma maquina nova, depois de instalar Java e Maven, rodar:

```powershell
mvn test
```

Isso deve baixar as dependencias automaticamente para a pasta `.m2` do usuario.

### Dependencias frontend do projeto

Atualmente nao ha `npm install`.

Three.js esta versionado localmente:

```text
src/main/resources/static/vendor/three/three.module.js
src/main/resources/static/vendor/three/addons/controls/OrbitControls.js
```

Arquivos principais da tela:

```text
src/main/resources/static/index.html
src/main/resources/static/styles.css
src/main/resources/static/planet.js
```

### Ordem recomendada de instalacao na maquina nova

1. Instalar Git.
2. Instalar Java JDK 17.
3. Instalar Maven.
4. Instalar Python 3.
5. Instalar PostgreSQL.
6. Instalar um editor/IDE.
7. Clonar o repositorio GitHub.
8. Rodar a tela estatica com Python.
9. Configurar banco PostgreSQL.
10. Rodar testes com Maven.

### Comandos iniciais na maquina nova

Clonar:

```powershell
cd "C:\Users\SEU_USUARIO\Documents"
git clone https://github.com/DaviBittencourtAlvarenga/Simulador-de-Mundo.git
cd "Simulador-de-Mundo"
```

Rodar tela visual:

```powershell
cd "src\main\resources\static"
python -m http.server 3000
```

Abrir:

```text
http://localhost:3000/
```

Rodar testes do backend, depois de configurar Java/Maven:

```powershell
cd "C:\Users\SEU_USUARIO\Documents\Simulador-de-Mundo"
mvn test
```

## Como rodar o backend Spring Boot

O Maven instalado no computador foi encontrado neste caminho:

```text
C:\Users\tharc\Desktop\Nova pasta\apache-maven-3.9.16\bin\mvn.cmd
```

Comando sugerido:

```powershell
cd "C:\Users\tharc\Documents\Codex\2026-07-21\files-mentioned-by-the-user-projeto-2"
& "C:\Users\tharc\Desktop\Nova pasta\apache-maven-3.9.16\bin\mvn.cmd" spring-boot:run
```

Observacao: o backend depende de PostgreSQL conforme `src/main/resources/application.properties`. A tela atual em `localhost:3000` roda sem o backend, porque esta sendo servida como arquivos estaticos.

## Git e GitHub

O usuario inicializou o repositorio local com:

```powershell
git init
```

O remote correto do GitHub e:

```powershell
git remote add origin https://github.com/DaviBittencourtAlvarenga/Simulador-de-Mundo.git
```

O usuario tentou `git push -u origin main`, mas recebeu erro:

```text
remote: Permission to DaviBittencourtAlvarenga/Simulador-de-Mundo.git denied to Gerenciar-Suporte01.
fatal: unable to access 'https://github.com/DaviBittencourtAlvarenga/Simulador-de-Mundo.git/': The requested URL returned error: 403
```

Interpretacao: o Git esta autenticado no Windows como `Gerenciar-Suporte01`, mas o repositorio pertence a `DaviBittencourtAlvarenga`.

Solucao recomendada:

```powershell
git credential-manager github logout
git push -u origin main
```

Ao abrir o navegador, entrar com a conta `DaviBittencourtAlvarenga`.

Alternativa: adicionar `Gerenciar-Suporte01` como colaborador no repositorio GitHub.

## Estrutura principal

```text
pom.xml
src/main/java/com/simulador
src/main/resources
src/main/resources/db/migration
src/main/resources/static
src/test/java/com/simulador
```

## Backend implementado

### World

Arquivos principais:

```text
domain/world/World.java
domain/world/WorldStatus.java
application/world/WorldService.java
api/world/WorldController.java
```

Endpoints:

```text
POST /worlds
GET /worlds
GET /worlds/{id}
POST /worlds/{id}/advance-time
```

Funcao:

- criar mundos;
- listar mundos;
- consultar mundo;
- avancar o tempo do mundo.

### City

Arquivos principais:

```text
domain/city/City.java
domain/city/CityStatus.java
application/city/CityService.java
api/city/CityController.java
```

Endpoints:

```text
POST /worlds/{worldId}/cities
GET /worlds/{worldId}/cities
GET /cities/{id}
```

### Profession

Arquivos principais:

```text
domain/profession/Profession.java
application/profession/ProfessionService.java
api/profession/ProfessionController.java
```

Endpoints:

```text
POST /professions
GET /professions
GET /professions/{id}
```

Migration inicial:

```text
V3__create_professions.sql
```

Contem profissoes iniciais. O usuario perguntou se seria possivel adicionar outras profissoes futuramente; a resposta foi sim, via API e/ou banco, pois profissoes sao entidade propria.

### Character

Arquivos principais:

```text
domain/character/CharacterEntity.java
domain/character/CharacterSex.java
domain/character/LifeStatus.java
domain/character/Personality.java
application/character/CharacterService.java
api/character/CharacterController.java
```

Observacao: foi usado `CharacterEntity` para evitar conflito com `java.lang.Character`.

Endpoints:

```text
POST /worlds/{worldId}/characters
GET /worlds/{worldId}/characters
GET /characters/{id}
PATCH /characters/{id}/family-links
```

Personagens possuem:

- mundo;
- cidade;
- profissao opcional;
- familia opcional;
- pai;
- mae;
- conjuge;
- personalidade;
- status de vida;
- ano de nascimento.

### Family

Arquivos principais:

```text
domain/family/Family.java
domain/family/FamilyStatus.java
application/family/FamilyService.java
api/family/FamilyController.java
```

Endpoints:

```text
POST /worlds/{worldId}/families
GET /worlds/{worldId}/families
GET /families/{id}
```

### Historical Events

Arquivos principais:

```text
domain/event/HistoricalEvent.java
domain/event/EventType.java
domain/event/EventVisibility.java
application/event/EventRecorder.java
application/event/EventService.java
api/event/EventController.java
```

Endpoints:

```text
GET /worlds/{worldId}/events
GET /characters/{characterId}/events
GET /cities/{cityId}/events
GET /families/{familyId}/events
```

Eventos sao registrados automaticamente em acoes importantes, como:

- criacao de mundo;
- criacao de cidade;
- criacao de personagem;
- criacao de familia;
- atualizacao de vinculos familiares;
- passagem de tempo;
- nascimento;
- morte natural.

### Simulation

Arquivos principais:

```text
simulation/birth/BirthProcessor.java
simulation/death/NaturalDeathProcessor.java
```

O `WorldService.advanceTime` processa ano a ano:

1. avanca o ano;
2. processa mortes naturais;
3. processa nascimentos;
4. registra evento de passagem de tempo.

## Banco de dados e migrations

Migrations existentes:

```text
V1__create_worlds.sql
V2__create_cities.sql
V3__create_professions.sql
V4__create_characters.sql
V5__create_families.sql
V6__add_character_family_links.sql
V7__create_historical_events.sql
```

O banco esperado e PostgreSQL. Verificar `application.properties` antes de rodar em outra maquina.

## Frontend atual

Pasta:

```text
src/main/resources/static
```

Arquivos:

```text
index.html
styles.css
planet.js
assets/dewelight-map.jfif
vendor/three/three.module.js
vendor/three/addons/controls/OrbitControls.js
```

### Historico da tela

1. Foi criada uma primeira tela com canvas 2D e um planeta interativo.
2. A imagem original do mapa foi usada como referencia.
3. O usuario pediu para o mapa nao cobrir o planeta inteiro, mas ocupar uma area semelhante ao tamanho da Asia.
4. Foi tentado extrair contorno da imagem.
5. Foi tentada uma silhueta vetorial fechada, mas o usuario achou ruim.
6. Foi restaurado o contorno baseado na imagem, sem pontos e textos.
7. A tela foi migrada para Three.js para melhorar fluidez e qualidade 3D.

### Estado visual atual

A tela tem:

- planeta 3D;
- oceano azul;
- continente aplicado como textura/máscara derivada da imagem;
- fundo com estrelas;
- atmosfera leve;
- menu lateral com botao de tres tracos;
- sem textos HUD antigos;
- sem marcadores visiveis de cidades por enquanto.

### Observacao importante sobre o continente

A imagem atual `dewelight-map.jfif` e ilustrada e contem nomes, cidades, textura, rosa dos ventos etc. Isso dificulta gerar uma mascara limpa de terra/agua.

O usuario pretende enviar outra imagem contendo somente o contorno. Isso sera melhor.

Formato recomendado para a nova imagem:

```text
PNG com fundo transparente
```

ou:

```text
PNG preto e branco
branco = terra
preto/transparente = agua
```

Quando essa imagem for recebida, adaptar `planet.js` para usar a mascara diretamente, sem heuristica de cor.

## Three.js

Foi usado Three.js local, salvo em:

```text
src/main/resources/static/vendor/three/three.module.js
src/main/resources/static/vendor/three/addons/controls/OrbitControls.js
```

O `index.html` possui `importmap` apontando para esses arquivos locais.

O `planet.js` importa:

```js
import * as THREE from "three";
import { OrbitControls } from "three/addons/controls/OrbitControls.js";
```

## Validacoes realizadas

Frontend:

```powershell
node --check src\main\resources\static\planet.js
```

Passou.

Foi feita validacao visual usando Chrome/Playwright no ambiente Codex:

- canvas WebGL renderizou;
- sem erros de console;
- screenshot mostrou o planeta 3D.

Backend:

Antes da migracao visual, o usuario informou que rodou Maven e os testes passaram:

```text
Tests run: 22, failures 0, errors 0, skipped 0, BUILD SUCCESS
```

No ambiente Codex houve instabilidade/sandbox com compilacao de testes em algumas tentativas, mas a compilacao principal chegou a passar anteriormente com:

```powershell
& "C:\Users\tharc\Desktop\Nova pasta\apache-maven-3.9.16\bin\mvn.cmd" -q -DskipTests compile
```

Recomenda-se rodar novamente na maquina principal:

```powershell
& "C:\Users\tharc\Desktop\Nova pasta\apache-maven-3.9.16\bin\mvn.cmd" test
```

## Proximos passos recomendados

1. Resolver autenticacao do GitHub e fazer push inicial.
2. Enviar/substituir imagem por uma mascara limpa do continente.
3. Alterar `planet.js` para ler diretamente a mascara nova.
4. Criar configuracoes editaveis de mapa:
   - escala do continente;
   - posicao no globo;
   - cor da terra;
   - cor do contorno;
   - visibilidade de cidades/regioes.
5. Reintroduzir marcadores de cidades como objetos 3D clicaveis, sem texto fixo na tela.
6. Ligar os marcadores aos dados reais da API.
7. Criar endpoint de regioes/continentes no backend.
8. Evoluir a simulacao:
   - populacao;
   - casamentos;
   - migracao;
   - economia;
   - conflitos;
   - eventos historicos dinamicos.

## Preferencias do usuario

- O usuario esta aprendendo e prefere explicacoes passo a passo.
- Evitar pular direto para solucoes muito grandes sem explicar.
- O usuario aceita ajustes visuais experimentais, mas quer ir comparando.
- Quando pedir "relatorio do que foi feito", gerar um resumo para outro Codex continuar em outra maquina.
- Este primeiro relatorio deve ser mais completo; os proximos podem ser incrementais, dizendo o que mudou desde o ultimo relatorio.

## Prompt sugerido para o Codex da outra maquina

```text
Estou continuando o projeto "Simulador de Mundo Vivo para RPG de Fantasia".
Leia este relatorio e use-o como contexto do estado atual do projeto.
O projeto esta em Java/Spring Boot no backend e Three.js no frontend estatico.
Antes de alterar qualquer coisa, confira a estrutura atual dos arquivos e o status do Git.
Mantenha explicacoes passo a passo, pois estou aprendendo.
```
