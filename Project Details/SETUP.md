# Project Setup

[Game Overview](../README.md) · [Game Development Details](DEV.md) · [Project Documentation](DOCS.md) · [Testing](TESTING.md)

## Prerequisites

- **JDK 25**. The Java toolchain in [build.gradle.kts](../build.gradle.kts) targets Java 25.
- **Git** and access to the Amy Ascendra repository.
- Internet access for the first build. The included Gradle Wrapper downloads the configured Gradle distribution and resolves JavaFX through the build.
- A desktop session that can open a JavaFX window.

## Clone and Run

1. Check that the terminal is picking up JDK 25.

   ```sh
   java -version
   ```

2. Clone the repository and open its root folder.

   ```sh
   git clone https://github.com/Aphoxia/Amy-Ascendra.git
   cd Amy-Ascendra
   ```

3. Run the application with the Wrapper. On macOS or Linux, invoke it through `sh` because the script is stored without the executable bit.

   ```sh
   sh ./gradlew run
   ```

   On Windows PowerShell:

   ```powershell
   .\gradlew.bat run
   ```

4. When the JavaFX title screen opens, press **Z** to start.

![Amy Ascendra title screen after launch](UI/title-screen.png)

## Run the game JAR

Download [Amy-Ascendra.jar](https://github.com/Aphoxia/Amy-Ascendra/releases/download/build-a5f8458/Amy-Ascendra.jar), built from source revision `a5f8458`. Install JDK 25 and obtain the [JavaFX 27.0.1.1 SDK](https://gluonhq.com/products/javafx/) for your operating system and CPU. From the folder containing the JAR, use the path to the SDK's `lib` directory in this command.

```sh
java --module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.media -jar Amy-Ascendra.jar
```

The command also works in Windows PowerShell with a Windows path to the JavaFX `lib` directory. Use the Gradle Wrapper to build your own copy with `sh ./gradlew jar` or `.\gradlew.bat jar`. The build writes the JAR under `build/libs`.

## Open the Project in IntelliJ IDEA

1. Choose **Open**, select the project root containing `build.gradle.kts`, and import it as a Gradle project.
2. Select **JDK 25** as the project SDK and the Gradle JVM. Use the project's Gradle Wrapper as the distribution.
3. Wait for Gradle sync. Run the application task from the Gradle tool window, or use the terminal commands above. The configured entry point is [`main.Main`](../src/main/java/main/Main.java).

The Gradle JavaFX plugin declares the JavaFX dependencies. Image, font, and sound files live under [`src/main/resources`](../src/main/resources) and are loaded from the application classpath. Keep filenames and capitalization consistent with their source references when adding assets.

## Work With Git

Start a change from an up-to-date local `main`.

```sh
git switch main
git pull --ff-only origin main
git switch -c feature/describe-your-change
```

Review the change and stage only the files you intend to include. For a README update:

```sh
git status
git diff
git add README.md
git diff --cached
git commit -m "Update game overview"
git push -u origin HEAD
```

Open a pull request against `main` when the branch is ready for team review.

## Troubleshooting

| Symptom | Check |
| --- | --- |
| Gradle reports no matching Java toolchain | Check that JDK 25 is installed and that `JAVA_HOME` or the IDE's Gradle JVM points to it. |
| Permission denied when running `./gradlew` | Use `sh ./gradlew run` on macOS or Linux. |
| Gradle or JavaFX cannot download | Check the network connection and retry the Wrapper from the project root. |
| The application reports a missing resource | Check that the file exists in `src/main/resources` with the exact path and filename case used in Java. |

## Run the automated tests

From the repository root, run `sh ./gradlew test` on macOS or Linux or `.\gradlew.bat test` in Windows PowerShell. Use JDK 25 in a desktop session so JavaFX can initialize. Open `build/reports/tests/test/index.html` for the results. See [Testing](TESTING.md) for the coverage and verification scope.
