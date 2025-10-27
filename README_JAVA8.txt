# Tienda 3D - Java 8 compatible
Este paquete contiene el **código fuente** compatible con **Java 8** (sin `var`, sin streams avanzados).
Incluye scripts para compilar y ejecutar en Windows.

## Windows
1) Abrí CMD en esta carpeta y ejecutá:
```
build-java8.bat
run.bat
```
- `build-java8.bat` compila recursivamente a `out\` con `-source 1.8 -target 1.8`
- `run.bat` ejecuta `com.trg.tienda3d.Main` desde `out\`

Si `javac` no existe, instalá **JDK 8** o **JDK 17** (Temurin/Adoptium).

## Linux/macOS
```
bash build.sh
bash run.sh
```

## Crear JAR en tu PC (opcional)
```
jar cfe Tienda3D.jar com.trg.tienda3d.Main -C out .
java -jar Tienda3D.jar
```
