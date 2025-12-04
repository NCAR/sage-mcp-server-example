FROM eclipse-temurin:17-jre

ARG APP_JAR="target/sage-mcp-server-example-1.0-SNAPSHOT.jar"

COPY $APP_JAR /opt/app/lib/app.jar

EXPOSE 8080

CMD ["java", "-jar", "/opt/app/lib/app.jar"]