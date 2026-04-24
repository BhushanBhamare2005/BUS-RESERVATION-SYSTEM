# Bus Reservation System - PowerShell Runner

Write-Host "================================" -ForegroundColor Cyan
Write-Host "Bus Reservation System Launcher" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan
Write-Host ""

# Check Java
Write-Host "Checking Java installation..." -ForegroundColor Yellow
$javaVersion = ""
try {
    $javaVersion = java -version 2>&1
    Write-Host "Java found! ✓" -ForegroundColor Green
    Write-Host "Version: $($javaVersion[0])" -ForegroundColor Green
} catch {
    Write-Host "ERROR: Java not found!" -ForegroundColor Red
    Write-Host "Please install Java 11 or higher." -ForegroundColor Red
    exit
}

Write-Host ""

# Create bin directory if not exists
if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
    Write-Host "Created bin directory" -ForegroundColor Green
}

# Set classpath
$JDBC_JAR = "lib\mysql-connector-java-8.0.33.jar"
$CLASSPATH = "bin;$($JDBC_JAR)"

Write-Host "Compiling Java files..." -ForegroundColor Yellow

# Compile all Java files
$javaFiles = @(
    "src\main\java\com\busreservation\util\DatabaseConnection.java",
    "src\main\java\com\busreservation\model\User.java",
    "src\main\java\com\busreservation\model\Bus.java",
    "src\main\java\com\busreservation\model\Reservation.java",
    "src\main\java\com\busreservation\dao\UserDAO.java",
    "src\main\java\com\busreservation\dao\BusDAO.java",
    "src\main\java\com\busreservation\dao\ReservationDAO.java",
    "src\main\java\com\busreservation\gui\LoginFrame.java",
    "src\main\java\com\busreservation\gui\SignUpFrame.java",
    "src\main\java\com\busreservation\gui\DashboardFrame.java",
    "src\main\java\com\busreservation\gui\SearchBusFrame.java",
    "src\main\java\com\busreservation\gui\BookingFrame.java",
    "src\main\java\com\busreservation\gui\MyBookingsFrame.java",
    "src\main\java\com\busreservation\BusReservationApp.java"
)

# Check if JDBC JAR exists
if (-not (Test-Path $JDBC_JAR)) {
    Write-Host ""
    Write-Host "WARNING: MySQL JDBC driver not found!" -ForegroundColor Red
    Write-Host "Please download mysql-connector-java-8.0.33.jar and place it in 'lib' folder" -ForegroundColor Yellow
    Write-Host "Download from: https://dev.mysql.com/downloads/connector/j/" -ForegroundColor Cyan
    Write-Host ""
    $response = Read-Host "Continue anyway? (y/n)"
    if ($response -ne "y") {
        exit
    }
}

# Compile
javac -d bin -cp $CLASSPATH $javaFiles 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful! ✓" -ForegroundColor Green
    Write-Host ""
    Write-Host "Starting Bus Reservation System..." -ForegroundColor Cyan
    Write-Host ""
    
    # Run the application
    java -cp $CLASSPATH com.busreservation.gui.LoginFrame
} else {
    Write-Host "ERROR: Compilation failed!" -ForegroundColor Red
    Write-Host "Make sure all source files are in place." -ForegroundColor Yellow
}
