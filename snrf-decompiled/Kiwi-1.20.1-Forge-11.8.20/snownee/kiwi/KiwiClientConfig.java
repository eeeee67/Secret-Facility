/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi;

import snownee.kiwi.KiwiModule;
import snownee.kiwi.config.ConfigUI;
import snownee.kiwi.config.KiwiConfig;

@KiwiConfig(type=KiwiConfig.ConfigType.CLIENT)
public final class KiwiClientConfig {
    @ConfigUI.Hide
    public static String contributorCosmetic = "";
    public static boolean globalTooltip;
    @KiwiConfig.GameRestart
    public static boolean noMicrosoftTelemetry;
    @KiwiConfig.Path(value="debug.tagsTooltip")
    public static boolean tagsTooltip;
    @KiwiConfig.Path(value="debug.tagsPerPage")
    @KiwiConfig.Range(min=0.0)
    public static int tagsTooltipTagsPerPage;
    @KiwiConfig.Path(value="debug.tagsTooltipAppendKeybindHint")
    public static boolean tagsTooltipAppendKeybindHint;
    @KiwiConfig.Path(value="debug.NBTTooltip")
    public static boolean nbtTooltip;
    @ConfigUI.Hide
    @KiwiConfig.Path(value="debug.debugTooltipMsg")
    public static boolean debugTooltipMsg;
    @KiwiConfig.Path(value="suppressExperimentalSettingsWarning")
    public static boolean suppressExperimentalWarning;
    @KiwiModule.Skip
    public static boolean exportBlocksMore;

    static {
        noMicrosoftTelemetry = true;
        tagsTooltip = true;
        tagsTooltipTagsPerPage = 6;
        tagsTooltipAppendKeybindHint = true;
        nbtTooltip = true;
        debugTooltipMsg = true;
    }
}

