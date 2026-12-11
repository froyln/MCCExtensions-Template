package com.example.myextension;

import dev.mccextensions.api.Extension;
import dev.mccextensions.api.ExtensionContext;
import dev.mccextensions.api.RuleSnapshot;
import dev.mccextensions.api.ShutdownContext;
import dev.mccextensions.api.WorldContext;
import dev.mccextensions.api.command.TextComponent;
import dev.mccextensions.api.event.PlayerJoinEvent;

public final class MyExtension implements Extension {
    private MyExtensionRules rules;
    private MyExtensionConfig config;

    @Override
    public void onInitialize(ExtensionContext ctx) throws Exception {
        this.config = new MyExtensionConfig(ctx.configDirectory());
        this.config.loadOrCreate();

        this.rules = new MyExtensionRules(ctx);
        ctx.commands().register(MyExtensionCommand.create(rules, config));

        ctx.events().subscribe(PlayerJoinEvent.class, event -> {
            if (rules.welcomeEnabled.get()) {
                ctx.messages().broadcast(
                        TextComponent.plain("[MyExtension] " + config.greeting() + " (" + event.playerName() + ")"),
                        "my_extension"
                );
            }
        });
    }

    @Override
    public void onRulesApplied(RuleSnapshot snapshot) {
        // Saved values from world/carpet.conf are now available via rules.*.get()
    }

    @Override
    public void onWorldsLoaded(WorldContext context) {
        // Safe to inspect loaded world metadata or schedule tick tasks
    }

    @Override
    public void onShutdown(ShutdownContext context) {
        // Clean up any custom resources or sockets here
    }
}
