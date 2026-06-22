 
FROM maven:latest AS build
WORKDIR /app

# copia os arquivos para o container
COPY pom.xml .
COPY src ./src

# builda o projeto
RUN mvn clean package -DskipTests

# instala o ambiente de execução
FROM eclipse-temurin:25-jre
WORKDIR /app

# copia o jar gerado na build
COPY --from=build /app/target/*.jar app.jar

# expoe a porta para uso
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]