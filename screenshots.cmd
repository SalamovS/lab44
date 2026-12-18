@echo off
setlocal
cd /d "%~dp0"
set "ADB=%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe"
if defined ANDROID_HOME set "ADB=%ANDROID_HOME%\platform-tools\adb.exe"
if not exist "%ADB%" set "ADB=adb.exe"
"%ADB%" -e get-state || goto fail
if not exist screenshots mkdir screenshots
echo Open the app with the default layout.
call :capture 01-profile || goto fail
echo Tap Center and then tap the 09:00 alignment control.
call :capture 02-center-top || goto fail
echo Tap Column to switch to SpaceBetween.
call :capture 03-space-between || goto fail
echo Done. Files are in screenshots.
pause
exit /b 0

:capture
pause
"%ADB%" -e exec-out screencap -p > "screenshots\%1.png" || exit /b 1
for %%F in ("screenshots\%1.png") do if %%~zF LSS 100 exit /b 1
exit /b 0

:fail
echo Check Android SDK platform-tools and start exactly one emulator.
pause
exit /b 1
