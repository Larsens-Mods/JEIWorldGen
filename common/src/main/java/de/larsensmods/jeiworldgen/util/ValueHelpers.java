package de.larsensmods.jeiworldgen.util;

import net.minecraft.world.level.levelgen.VerticalAnchor;

public class ValueHelpers {

    public static int vertAnchorToInt(VerticalAnchor anchor, boolean applyOverworldContext){
        switch (anchor.type()) {
            case VerticalAnchor.Type.ABSOLUTE -> {
                return anchor.offset();
            }
            case VerticalAnchor.Type.ABOVE_BOTTOM -> {
                if (applyOverworldContext) {
                    return -64 + anchor.offset();
                } else {
                    return anchor.offset();
                }
            }
            case VerticalAnchor.Type.BELOW_TOP -> {
                if (applyOverworldContext) {
                    return 320 - anchor.offset();
                } else {
                    return 256 - anchor.offset();
                }
            }
            default -> {
                try {
                    return Integer.parseInt(anchor.toString().split(" ")[0]);
                } catch (NumberFormatException ignored) {
                    return 0;
                }
            }
        }
    }

}
