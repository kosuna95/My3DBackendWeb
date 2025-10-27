@echo off
setlocal ENABLEDELAYEDEXPANSION

REM === Ir al directorio donde está este .bat ===
cd /d "%~dp0"

REM === Carpeta del proyecto (si este .bat está dentro de tienda3d-java, no hace falta cambiar) ===
REM Detectamos si existe src\
if not exist "src" (
  echo Este script debe estar en la carpeta que contiene "src".
  echo Muevelo a la carpeta tienda3d-java y ejecuta nuevamente.
  pause
  exit /b 1
)

REM === Verificar javac ===
where javac >nul 2>&1
if errorlevel 1 (
  echo No se encontro "javac". Instalá JDK 8 o superior y agregalo al PATH.
  pause
  exit /b 1
)

REM === Compilar a out\ (Java 8) ===
if not exist "out" mkdir "out"
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -source 1.8 -target 1.8 -d out @sources.txt
if errorlevel 1 (
  echo Error en la compilacion.
  pause
  exit /b 1
)

echo.
echo Compilacion OK -> .\out
echo Ejecutando aplicacion...
echo.

java -cp "out" com.trg.tienda3d.Main
echo.
pause
