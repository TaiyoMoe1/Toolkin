package dev.toolkin.data;

/**
 * Constantes del sistema de decaimiento de Toolkin.
 */
public final class ToolkinDecay {

    // 6 horas de juego (20 ticks * 60 * 60 * 6)
    public static final long DECAY_INTERVAL_TICKS = 20L * 60 * 60 * 6;

    // Porcentaje que decae cada intervalo
    public static final double DECAY_STEP = 1.0;

    // Mínimo base al que puede bajar el progreso
    public static final double MIN_PROGRESS = 30.0;

    // Máximo decaimiento acumulable por semana
    public static final double MAX_WEEKLY_DECAY = 5.0;

    private ToolkinDecay() {}
}
