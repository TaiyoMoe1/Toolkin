package dev.toolkin.vinculo.dto;

import java.util.List;

/**
 * Estadísticas de combate del arma
 */
public record WeaponStats(
        List<WeaponMobStat> topMobs
) {}
