package com.example.myextension;

import dev.mccextensions.api.ExtensionMetadata;
import dev.mccextensions.api.event.PlayerJoinEvent;
import dev.mccextensions.testkit.MockServerHarness;
import dev.mccextensions.testkit.TestCommandSender;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.util.UUID;

import static org.junit.Assert.*;

public class MyExtensionTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    @Test
    public void registersRulesCommandAndRespondsToJoinEvent() throws Exception {
        MockServerHarness harness = new MockServerHarness(tmp.newFolder().toPath());
        harness.putSavedCarpetConf("myExtWelcomeEnabled", "true");

        ExtensionMetadata meta = ExtensionMetadata.parse("{"
                + "\"schemaVersion\":1,\"id\":\"my_extension\",\"name\":\"MyExtension\",\"version\":\"1.0.0\","
                + "\"javaVersion\":8,\"entrypoint\":\"com.example.myextension.MyExtension\",\"apiVersion\":\"^1.0.0\""
                + "}");

        MyExtension ext = new MyExtension();
        harness.loadExtension(ext, meta);

        assertEquals("true", harness.getRule("myExtWelcomeEnabled"));
        assertFalse(harness.setRule("myExtCooldownSeconds", "-5"));
        assertTrue(harness.setRule("myExtCooldownSeconds", "30"));

        TestCommandSender op = TestCommandSender.player("Steve", 2);
        harness.executeCommand(op, "/myext status");
        assertTrue(op.plainMessages().get(0).contains("cooldown=30s"));

        harness.fireEvent(new PlayerJoinEvent("Alex", UUID.randomUUID()));
        assertEquals(1, harness.broadcasts().size());
        assertTrue(harness.broadcasts().get(0).contains("Alex"));

        harness.shutdownExtension(ext);
    }
}
