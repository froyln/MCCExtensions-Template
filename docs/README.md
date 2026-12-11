# Extension Template Guide

## Files to Customize

1. `gradle.properties` — set your unique lowercase `extensionId`, display name, version, author, and Java package group.
2. `src/main/resources/mccextension.json` — set `entrypoint`, required/optional `capabilities`, `adapters`, and `dependencies`.
3. `MyExtensionRules.java` — declare real `/carpet` rules (boolean, int, double, String, Enum, or `RuleDefinition.commandPermission`).
4. `MyExtensionCommand.java` — register Carpet-rule-gated commands with tab completion and `TextBuilder` formatting.
5. `MyExtensionConfig.java` — store operator secrets or non-Carpet settings in `mccextensions/config/<id>.properties` (or YAML).
6. `MyExtensionTest.java` — add fast offline unit tests using `MockServerHarness` (`mccextensions-testkit`).

## Publishing to `MCCExtensions-Catalogue`

1. Tag a release (`git tag v1.0.0 && git push --tags`) to build and upload the verified JAR and `.sha256` file via GitHub Actions.
2. Submit a pull request adding `extensions/<your-id>/meta.json` to [`froyln/MCCExtensions-Catalogue`](https://github.com/froyln/MCCExtensions-Catalogue).
