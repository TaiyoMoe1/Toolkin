package dev.toolkin.vinculo.dto;

import java.util.List;

public record VinculoItemData(
        ItemKind kind,
        long lastUsed,
        WeaponStats weaponStats,
        ToolStats toolStats
) {
    public enum ItemKind {
        WEAPON,
        TOOL,
        UNKNOWN
    }
}
