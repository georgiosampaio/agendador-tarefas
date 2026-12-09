FROM gradle:9.9.3-jdk21-noble AS build

WORKDIR /app

COPY . .

RUN gradle build --no-daemon

FROM azul-zulu:21-jdk-debian13

WORKDIR /app

COPY --from=build /app/build/libs/*.jar /app/agendador-tarefas.jar

EXPOSE 8081

CMD ["java", "-jar", "/app/agendador-tarefas.jar"]


