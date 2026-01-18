package dev.toolkin.vinculo.dto;

import java.util.List;

/**
 * Estadísticas de aprendizaje de herramientas
 */
public record ToolStats(
        double learnedHeight,
        List<ToolBiomeStat> biomes,
        List<ToolBlockStat> blocks
) {}
