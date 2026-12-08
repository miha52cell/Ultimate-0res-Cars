@echo off
setlocal
where java >nul 2>nul || (echo Java not found. Install JDK 25 first.& pause & exit /b 1)
where gradle >nul 2>nul || (echo Gradle not found. Install Gradle 9.2.1 or newer.& pause & exit /b 1)
java -version
 echo Building Ultimate Ores ^& Cars...
gradle --no-daemon clean build
if errorlevel 1 (echo Build failed. See the error above.& pause & exit /b 1)
echo.
echo Build complete. JAR files are in build\libs\
explorer build\libs
pause
