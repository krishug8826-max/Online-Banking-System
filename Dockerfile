# Build the WAR inside Docker so Render does not depend on a local target/ folder.
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -B -DskipTests clean package

# Run the generated WAR on Tomcat 10.1 (Jakarta Servlet 6).
FROM tomcat:10.1-jdk17-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/online-banking.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD ["sh", "-c", "PORT=${PORT:-8080}; sed -i \\"s/port=\\\"8080\\\"/port=\\\"${PORT}\\\"/\\" /usr/local/tomcat/conf/server.xml; exec catalina.sh run"]
