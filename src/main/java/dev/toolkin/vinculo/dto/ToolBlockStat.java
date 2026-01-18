package dev.toolkin.vinculo.dto;

/**
 * Progreso de una herramienta por bloque
 */
public record ToolBlockStat(
        String blockId,
        int count,
        double percent
) {}
