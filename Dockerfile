FROM openjdk:17-jdk-slim

WORKDIR /app

# Копируем jar файл
COPY build/libs/*.jar app.jar

# Копируем скрипт инициализации БД
COPY init-db.sql /init-db.sql

# Создаем директорию для загрузок
RUN mkdir -p /app/uploads

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]