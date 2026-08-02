# data-scrapper

Aplicação Spring Boot para coleta/raspagem de dados.

**Repositório**
https://github.com/alvin4712/data-scrapper

**Resumo**
Projeto Java (Spring Boot) empacotado como JAR executável. Usa Maven (com `mvnw` wrapper incluído).

**Requisitos**
- Java 21 (JDK 21)
- Maven (opcional se usar `./mvnw`)

**Como clonar**

```bash
git clone https://github.com/alvin4712/data-scrapper.git
cd data-scrapper
```

**Build**

Usando o wrapper (recomendado):

```bash
./mvnw clean package
```

Ou com Maven instalado:

```bash
mvn clean package
```

O artefato gerado estará em `target/` com nome `datascrapper-0.0.1-SNAPSHOT.jar` (conforme `pom.xml`).

**Execução**

Executar diretamente com o plugin Spring Boot:

```bash
./mvnw spring-boot:run
```

Ou executar o JAR gerado:

```bash
java -jar target/datascrapper-0.0.1-SNAPSHOT.jar
```

**Testes**

```bash
./mvnw test
```

**Detalhes do projeto**
- Pacote principal: `br.com.arcs.datascrapper`
- Classe `main`: `br.com.arcs.datascrapper.DatascrapperApplication`
- Versão Java definida em `pom.xml`: 21
- Empacotamento: JAR executável via `spring-boot-maven-plugin`
- Dependências notáveis: `spring-boot-starter`, `lombok` (opcional), `spring-boot-devtools` (runtime)

**Desenvolvimento e VS Code**
- O repositório inclui configuração de devcontainer em `.devcontainer/`.
- Extensões recomendadas:
	- `vscjava.vscode-java-pack`
	- `vscjava.vscode-maven`
	- `redhat.java`
	- `eamodio.gitlens`
	- `vmware.vscode-spring-boot`

**Licença**
Este repositório contém um arquivo `LICENSE` com direitos reservados. Consulte `LICENSE` para detalhes.

**Contribuição**
- Abra issues para bugs ou pedidos de funcionalidades.
- Envie pull requests com descrição clara e testes quando aplicável.

---

Se quiser, eu atualizo o `pom.xml` (campos `url`, `scm`, `developers`) e adiciono instruções de deploy ou um script Dockerfile.

