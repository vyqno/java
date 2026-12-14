@echo off
setlocal
cd /d "%~dp0"
set "JAVAC=javac"
set "JAVA=java"
where javac >nul 2>&1
if errorlevel 1 (
  echo Java JDK not found. Install a JDK 8 or newer and add its bin folder to PATH.
  exit /b 1
)
if "%~1"=="" (
  echo Usage: run_windows.cmd NUMBER
  echo NUMBER is 1 through 12. Example: run_windows.cmd 4
  exit /b 1
)
set "CLASS="
if "%~1"=="1" set "CLASS=Q01VehicleHierarchy"
if "%~1"=="2" set "CLASS=Q02Complex"
if "%~1"=="3" set "CLASS=Q03Employees"
if "%~1"=="4" set "CLASS=Q04AnimalDog"
if "%~1"=="5" set "CLASS=Q05Student"
if "%~1"=="6" set "CLASS=Q06Overloading"
if "%~1"=="7" set "CLASS=Q07Constructors"
if "%~1"=="8" set "CLASS=Q08Exceptions"
if "%~1"=="9" set "CLASS=Q09SharedCounter"
if "%~1"=="10" set "CLASS=Q10ThreadControl"
if "%~1"=="11" set "CLASS=Q11ProducerConsumer"
if "%~1"=="12" set "CLASS=Q12TrafficLight"
if not defined CLASS (
  echo Choose a number from 1 through 12.
  exit /b 1
)
if not exist "build" mkdir "build"
"%JAVAC%" -d "build" Q*.java
if errorlevel 1 exit /b 1
"%JAVA%" -cp "build" %CLASS%
exit /b %errorlevel%
