package com.example.myextension;

import dev.mccextensions.api.ExtensionContext;
import dev.mccextensions.api.rule.RuleCategoryTag;
import dev.mccextensions.api.rule.RuleDefinition;
import dev.mccextensions.api.rule.RuleHandle;
import dev.mccextensions.api.rule.ValidationResult;

/**
 * Registers real /carpet rules before world/carpet.conf is applied.
 */
public final class MyExtensionRules {
    public final RuleHandle<Boolean> welcomeEnabled;
    public final RuleHandle<Integer> cooldownSeconds;
    public final RuleHandle<String> commandMyExt;

    public MyExtensionRules(ExtensionContext ctx) {
        this.welcomeEnabled = ctx.rules().register(
                RuleDefinition.bool("myExtWelcomeEnabled", false)
                        .desc("Sends a welcome notice when players join the server")
                        .extra("Registered by MyExtension; saved automatically in world/carpet.conf")
                        .categories(RuleCategoryTag.FEATURE)
                        .tags("myextension")
                        .creativeDefault("true")
                        .build()
        );

        this.cooldownSeconds = ctx.rules().register(
                RuleDefinition.integer("myExtCooldownSeconds", 10)
                        .desc("Minimum seconds between /myext announcements")
                        .categories(RuleCategoryTag.FEATURE)
                        .tags("myextension")
                        .options(0, 5, 10, 30, 60)
                        .validator((changeCtx, value) -> value >= 0 && value <= 3600
                                ? ValidationResult.accept()
                                : ValidationResult.reject("Cooldown must be between 0 and 3600"))
                        .build()
        );

        this.commandMyExt = ctx.rules().register(
                RuleDefinition.commandPermission("commandMyExt", "ops")
                        .desc("Controls who can run /myext")
                        .tags("myextension")
                        .build()
        );
    }
}
