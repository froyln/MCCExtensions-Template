package com.example.myextension;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Simple isolated per-extension config stored in mccextensions/config/my_extension.properties.
 */
public final class MyExtensionConfig {
    private final Path file;
    private volatile String greeting = "Welcome to the server!";

    public MyExtensionConfig(Path configDir) {
        this.file = configDir.resolve("my_extension.properties");
    }

    public void loadOrCreate() throws IOException {
        if (!Files.isRegularFile(file)) {
            Files.createDirectories(file.getParent());
            Properties defaults = new Properties();
            defaults.setProperty("greeting", greeting);
            try (OutputStreamWriter w = new OutputStreamWriter(Files.newOutputStream(file), StandardCharsets.UTF_8)) {
                defaults.store(w, "MyExtension configuration");
            }
            return;
        }
        reload();
    }

    public void reload() throws IOException {
        Properties props = new Properties();
        try (InputStreamReader r = new InputStreamReader(Files.newInputStream(file), StandardCharsets.UTF_8)) {
            props.load(r);
        }
        this.greeting = props.getProperty("greeting", "Welcome to the server!");
    }

    public String greeting() {
        return greeting;
    }
}
