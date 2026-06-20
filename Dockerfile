FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY app.java .
COPY lib/mysql-connector-j-9.5.0.jar ./lib/

RUN javac -cp lib/mysql-connector-j-9.5.0.jar app.java

CMD ["java", "-cp", ".:lib/mysql-connector-j-9.5.0.jar", "app"]

# docker build -t java-mysql-app .
# docker run java-mysql-app
# docker compose up --build
# docker compose down
# docker compose up -d mysql
# docker compose run --rm app
# docker exec -it resume -mysql mysql -u root -p
