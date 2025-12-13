# ConditionalApp

Проект демонстрирует условную загрузку компонентов Spring Boot в зависимости от настроек профиля с использованием `@ConditionalOnProperty`.

## Цель

Разработать Spring Boot-приложение, которое:
- Возвращает `"Current profile is dev"` при `netology.profile.dev=true`
- Возвращает `"Current profile is production"` при `netology.profile.dev=false`
- Позволяет собирать два разных Docker-образа (`devapp`, `prodapp`)
- Поддерживает автоматизированную проверку через интеграционный тест

## Технологии

- Java 17
- Spring Boot 3.4.0
- Maven
- Docker
- Testcontainers (частично)
- WSL2 (Windows)

## Сборка

### Сборка JAR
```powershell
./mvnw.cmd clean package -DskipTests
```
### Сборка Docker-образов

1. Для dev (netology.profile.dev=true, server.port=8080):
```powershell
docker build -t devapp .
```

2. Для prod (netology.profile.dev=false, server.port=8081):
```powershell
docker build -t prodapp .
```

Обрати внимание: Dockerfile должен соответствовать порту в application.properties.

## Интеграционный тест
Из-за особенностей Docker Desktop 4.54+ и WSL2, стандартный тест с Testcontainers не работает из-за изменения архитектуры сокетов (docker-cli.sock вместо docker.sock).

### Решение

Написан bash-скрипт integration-test.sh, который:

- Запускает оба контейнера на случайных портах
- Проверяет ответ /profile через curl
- Очищает контейнеры после завершения

### Запуск:

```powershell
./integration-test.sh
```

Тест проходит успешно и подтверждает корректность обоих образов.

## Трудности и решения

- openjdk:17-slim не найден в Docker Hub  (заменён на eclipse-temurin:17-jre-alpine)
- Testcontainers не видит Docker в WSL2  (использован bash-скрипт вместо Testcontainers)
- Проблемы с npipe и docker-cli.sock  (отказ от Testcontainers в пользу прямого вызова docker + curl)


## Запуск

1. Собери образы
2. Выполни
```powershell
./integration-test.sh
```

![img.png](img.png)
3. Готово!