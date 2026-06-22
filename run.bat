@echo off
echo ==========================================
echo [1/2] Начинаем сборку всех микросервисов
echo ==========================================

:: --- СЕРВИС 1: Рекомендации ---
echo Собираем RecomentationSystem...
cd RecomendationSystem
cmd /c gradlew.bat bootJar
cd ..
echo ------------------------------------------

:: --- СЕРВИС 2: Шлюз (Gateway) ---
echo Собираем RecommendGatAway...
cd RecommendGatAway
cmd /c gradlew.bat bootJar
cd ..
echo ------------------------------------------

:: --- СЕРВИС 3: Ранжирование (Ranking Engine) ---
echo Собираем RankingEngine...
cd RankingEngine
cmd /c gradlew.bat bootJar
cd ..
echo ------------------------------------------

echo ==========================================
echo [2/2] Все JAR собраны! Запускаем Docker...
echo ==========================================

docker-compose up -d --build

echo.
echo === ВСЁ ГОТОВО! КОНТЕЙНЕРЫ ОБНОВЛЕНЫ ===
pause