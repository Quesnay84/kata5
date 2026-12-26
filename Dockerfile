FROM eclipse-temurin:25.0.5.1_2-jre-noble
WORKDIR /app
COPY target/dependency/ lib/
COPY target/classes/ classes/
CMD ["java", "-cp", "classes:lib/*", "software.ulpgc.katas.Main"]
