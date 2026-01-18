package dev.toolkin.vinculo.dto;

/**
 * Estadística de un mob aprendido por un arma
 */
public record WeaponMobStat(
        String mobId,
        int kills,
        double percent
) {}
