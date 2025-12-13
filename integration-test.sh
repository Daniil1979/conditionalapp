#!/bin/bash
set -e

echo "Очистка старых контейнеров..."
docker rm -f dev-test prod-test 2>/dev/null || true

echo "Запуск dev-контейнера..."
docker run -d --name dev-test -p 8080:8080 devapp
sleep 3

echo "Тестирование dev-профиля..."
if curl -s http://localhost:8080/profile | grep -q "Current profile is dev"; then
  echo "dev-тест пройден"
else
  echo "dev-тест провален"
  exit 1
fi

echo "Запуск prod-контейнера..."
docker run -d --name prod-test -p 8081:8081 prodapp
sleep 3

echo "Тестирование prod-профиля..."
if curl -s http://localhost:8081/profile | grep -q "Current profile is production"; then
  echo "prod-тест пройден"
else
  echo "prod-тест провален"
  exit 1
fi

echo "Очистка..."
docker rm -f dev-test prod-test

echo "Все тесты пройдены!"