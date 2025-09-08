# Ant Commands for BookShelfLMS

## Prerequisites
- Java JDK 8
- Apache Ant
- MySQL

## Build Commands
```cmd
ant compile
ant jar
ant fat-jar
ant run
```

## Run Commands
```cmd
java -jar build\jar\BookShelfLMS-fat.jar
java -Xmx512m -jar build\jar\BookShelfLMS-fat.jar
```

## Deployment

### Launch4j
1. `ant fat-jar`
2. Open Launch4j
3. Load: `deployment/config/launch4j.xml`
4. Build → `build/jar/BookShelfLMS.exe`

### Inno Setup
1. `ant fat-jar`
2. Create executable (Launch4j)
3. Open Inno Setup Compiler
4. Load: `deployment/config/inno setup.iss`
5. Compile → `mysetup.exe`

## Clean
```cmd
ant clean
rmdir /S /Q build
```
