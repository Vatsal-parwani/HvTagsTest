package org.firstinspires.ftc.teamcode;

/**
 * The game-piece colours the ball detector looks for.
 *
 * <p>Only a label and a display colour live here; the pixel thresholds for each colour belong to
 * the pipeline that thresholds them, because they depend on the field's lighting.
 */
public enum BallColor {

    YELLOW(0xFFFFEB3B),
    RED(0xFFF44336),
    BLUE(0xFF2196F3);

    /** ARGB for the Driver Station preview box and label. */
    public final int argb;

    BallColor(int argb) {
        this.argb = argb;
    }
}
