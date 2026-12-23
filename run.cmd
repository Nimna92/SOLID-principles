@echo off
setlocal
pushd "%~dp0" || exit /b 1

rem Prefer an explicitly configured JDK, then search PATH for a full JDK.
set "LIBRARY_JDK_BIN="
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" if exist "%JAVA_HOME%\bin\java.exe" (
    set "LIBRARY_JDK_BIN=%JAVA_HOME%\bin\"
    goto :build
)
for /f "delims=" %%I in ('"%SystemRoot%\System32\where.exe" javac.exe 2^>nul') do (
    if exist "%%~dpIjava.exe" (
        set "LIBRARY_JDK_BIN=%%~dpI"
        goto :build
    )
)

rem This workstation has a full JDK bundled with Android Studio.
set "ANDROID_JDK_BIN=%ProgramFiles%\Android\Android Studio\jbr\bin"
if exist "%ANDROID_JDK_BIN%\javac.exe" if exist "%ANDROID_JDK_BIN%\java.exe" (
    set "LIBRARY_JDK_BIN=%ANDROID_JDK_BIN%\"
    goto :build
)

rem VS Code's Red Hat Java extension can also bundle both tools.
for /d %%E in ("%USERPROFILE%\.vscode\extensions\redhat.java-*") do (
    for /d %%J in ("%%~fE\jre\*") do (
        if exist "%%~fJ\bin\javac.exe" if exist "%%~fJ\bin\java.exe" (
            set "LIBRARY_JDK_BIN=%%~fJ\bin\"
            goto :build
        )
    )
)

>&2 echo No JDK found. Set JAVA_HOME to a JDK folder that contains bin\java.exe and bin\javac.exe.
>&2 echo See README.md for the manual PowerShell commands.
popd
exit /b 1

:build
set "LIBRARY_BUILD_DIR=build"
if not exist "%LIBRARY_BUILD_DIR%\" mkdir "%LIBRARY_BUILD_DIR%"
if not exist "%LIBRARY_BUILD_DIR%\" (
    >&2 echo Could not create the build directory.
    popd
    exit /b 1
)

echo Using JDK tools from "%LIBRARY_JDK_BIN:~0,-1%"
"%LIBRARY_JDK_BIN%javac.exe" -encoding UTF-8 -d "%LIBRARY_BUILD_DIR%" Book.java EmailNotificationSender.java GuestMember.java LibraryManager.java LibraryOperations.java Loan.java Main.java Member.java Notification.java
set "LIBRARY_STATUS=%errorlevel%"
if not "%LIBRARY_STATUS%"=="0" goto :done

"%LIBRARY_JDK_BIN%java.exe" -cp "%LIBRARY_BUILD_DIR%" Main
set "LIBRARY_STATUS=%errorlevel%"

:done
popd
exit /b %LIBRARY_STATUS%
