FROM maven:3.9-eclipse-temurin-17-noble
WORKDIR /app

COPY pom.xml .
RUN mvn -B -q dependency:resolve

RUN mvn -B exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install --with-deps"

COPY . .
CMD ["mvn", "-B", "clean", "test"]
