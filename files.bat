@echo off
setlocal enabledelayedexpansion

REM Base folder
set "SOURCE=D:\projects\Business\skyglide\skyglide"

REM Destination folder
set "DEST=%SOURCE%\files"

REM Create destination folder if it does not exist
if not exist "%DEST%" (
    mkdir "%DEST%"
)

REM Recursively process files
for /r "%SOURCE%" %%F in (*.java *.xml *.properties) do (

    REM Skip files already inside the files folder
    echo "%%~dpF" | find /i "%DEST%\" >nul
    if errorlevel 1 (
        copy "%%F" "%DEST%" >nul
    )
)

echo Done! Files copied to:
echo %DEST%

pause