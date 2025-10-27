@echo off
if not exist out mkdir out
for /r src %%f in (*.java) do (
  javac -encoding UTF-8 -d out -source 1.8 -target 1.8 "%%f"
)
echo Compilacion OK -> .\out
