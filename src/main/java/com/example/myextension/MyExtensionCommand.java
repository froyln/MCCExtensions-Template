package com.example.myextension;

import dev.mccextensions.api.command.CommandCompletions;
import dev.mccextensions.api.command.CommandSpec;
import dev.mccextensions.api.command.TextBuilder;
import dev.mccextensions.api.command.TextComponent;

import java.util.Collections;

public final class MyExtensionCommand {
    private MyExtensionCommand() {}

    public static CommandSpec create(MyExtensionRules rules, MyExtensionConfig config) {
        return CommandSpec.builder("myext")
                .usage("/myext <status|reload>")
                .permissionRule("commandMyExt")
                .completer(ctx -> {
                    if (ctx.args().length <= 1) {
                        String prefix = ctx.args().length == 0 ? "" : ctx.args()[0];
                        return CommandCompletions.matchingPrefix(prefix, "status", "reload");
                    }
                    return Collections.emptyList();
                })
                .executor(ctx -> {
                    String sub = ctx.args().length == 0 ? "status" : ctx.args()[0];
                    if ("reload".equalsIgnoreCase(sub)) {
                        config.reload();
                        ctx.sender().sendMessage(TextBuilder.create()
                                .append("[MyExtension] ", TextComponent.Color.AQUA)
                                .append("Reloaded configuration.", TextComponent.Color.GREEN)
                                .build());
                        return;
                    }
                    ctx.sender().sendMessage(TextBuilder.create()
                            .append("[MyExtension] ", TextComponent.Color.AQUA)
                            .append("welcome=" + rules.welcomeEnabled.get()
                                    + ", cooldown=" + rules.cooldownSeconds.get() + "s"
                                    + ", greeting=\"" + config.greeting() + "\"", TextComponent.Color.WHITE)
                            .build());
                })
                .build();
    }
}
