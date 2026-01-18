package dev.toolkin.vinculo.dto;

/**
 * Progreso de una herramienta por bioma
 */
public record ToolBiomeStat(
        String biomeId,
        double percent
) {}
