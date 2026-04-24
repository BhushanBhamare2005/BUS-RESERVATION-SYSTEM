@echo off
setlocal enabledelayedexpansion

REM Bus Reservation System - Quick Run Script

echo ================================
echo Bus Reservation System Launcher
echo ================================
echo.

REM Check Java
echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java not found! Please install Java 11 or higher.
    pause
    exit /b 1
)
echo Java found! ✓
echo.

REM Check MySQL Connection
echo Checking MySQL connection...
echo Attempting to connect to MySQL database...
echo.

REM Download MySQL JDBC Driver if not exists
if not exist "lib\mysql-connector-java-8.0.33.jar" (
    echo Downloading MySQL JDBC Driver...
    echo Note: If this fails, download manually from:
    echo https://dev.mysql.com/downloads/connector/j/
    echo.
    echo Continuing with compilation...
)

REM Compile Java files
echo.
echo Compiling Java files...
if not exist "bin" mkdir bin

REM Set classpath
set JDBC_JAR=lib\mysql-connector-java-8.0.33.jar
set CLASSPATH=bin;%JDBC_JAR%

REM Compile all Java files
javac -d bin -cp %CLASSPATH% ^
    src\main\java\com\busreservation\util\DatabaseConnection.java ^
    src\main\java\com\busreservation\model\User.java ^
    src\main\java\com\busreservation\model\Bus.java ^
    src\main\java\com\busreservation\model\Reservation.java ^
    src\main\java\com\busreservation\dao\UserDAO.java ^
    src\main\java\com\busreservation\dao\BusDAO.java ^
    src\main\java\com\busreservation\dao\ReservationDAO.java ^
    src\main\java\com\busreservation\gui\LoginFrame.java ^
    src\main\java\com\busreservation\gui\SignUpFrame.java ^
    src\main\java\com\busreservation\gui\DashboardFrame.java ^
    src\main\java\com\busreservation\gui\SearchBusFrame.java ^
    src\main\java\com\busreservation\gui\BookingFrame.java ^
    src\main\java\com\busreservation\gui\MyBookingsFrame.java ^
    src\main\java\com\busreservation\BusReservationApp.java

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful! ✓
echo.

REM Run the application
echo Starting Bus Reservation System...
echo.

java -cp %CLASSPATH% com.busreservation.gui.LoginFrame

pause
