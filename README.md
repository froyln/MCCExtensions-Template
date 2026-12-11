<div align="center">

# MCCExtensions-Template

**Official Java 8 Gradle starter repository for building Kisde-Carpet 1.12.2 extensions with MCCExtensions.**

</div>

---

## What is it?

A ready-to-use GitHub Template Repository that wires up Java 8 compilation, `mccextensions-api`, offline unit testing with `mccextensions-testkit`, automated JAR verification (`verifyExtensionJar`), one-command live Kisde-Carpet testing (`runDevServer`), and GitHub Release workflows.

## Documentation

- [MCCExtensions Developer Quickstart](https://github.com/froyln/MCCExtensions/blob/main/docs/developer/quickstart.md)
- [Real `/carpet` Rules Guide](https://github.com/froyln/MCCExtensions/blob/main/docs/developer/carpet-rules-guide.md)
- [Template Docs](docs/README.md)

## Quickstart

1. Click **Use this template** on GitHub (or clone this repo).
2. Edit `gradle.properties` (`extensionId`, `extensionName`, `extensionVersion`, `extensionGroup`, `extensionAuthor`) and rename the package under `src/main/java/`.
3. Update `entrypoint` in `src/main/resources/mccextension.json`.
4. Build, run offline unit tests, and verify Java 8 JAR compliance:
   ```bash
   ./gradlew check verifyExtensionJar
   ```
5. Test live on a local Kisde-Carpet 1.12.2 server:
   ```bash
   ./gradlew runDevServer \
     -PmccextensionsLauncherJar=/path/to/mccextensions.jar \
     -PkisdeJar=/path/to/Kisde-Carpet-1.12.2.jar
   ```

## License

[MIT License](LICENSE)
