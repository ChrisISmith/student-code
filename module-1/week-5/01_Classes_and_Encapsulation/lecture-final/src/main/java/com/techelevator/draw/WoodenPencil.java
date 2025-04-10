package com.techelevator.draw;

import java.awt.*;

public class WoodenPencil {
    // fields
    public static final double DEFAULT_LENGTH = 8.0;
    public static final double DEFAULT_SHARPNESS = 1.0;
    public static final String DEFAULT_HARDNESS = "HB";
    public static final Color DEFAULT_COLOR = Color.YELLOW;

    private static double minSharpness = 0.3; // pencil needs to be sharpened if it falls below this
    private static double minLength = 0.5; // inches

    private double length; // in inches
    private double sharpness; // scale from 0.0 to 1.0 (percentage of sharpness)
    private final String hardness; // "B" "HB" "F" "H" "2H"
    private final Color color; // color of the outside of the pencil, not the lead

    // constructor
    public WoodenPencil() {
        this.length = DEFAULT_LENGTH;
        this.sharpness = DEFAULT_SHARPNESS;
        this.hardness = DEFAULT_HARDNESS;
        this.color = DEFAULT_COLOR;
    }

    public WoodenPencil(double length, double sharpness, String hardness, Color color) {
        this.length = length;
        this.sharpness = sharpness;

        if (hardness == null) {
            this.hardness = DEFAULT_HARDNESS;
        } else {
            this.hardness = hardness;
        }

        this.color = color;
    }

    // getters / setters
    public double getLength() {
        return length;
    }

    public double getSharpness() {
        return sharpness;
    }

    public String getHardness() {
        return hardness;
    }

    public Color getColor() {
        return color;
    }

    public static double getMinSharpness() {
        return minSharpness;
    }
    public static void setMinSharpness(double minSharpness) {
        WoodenPencil.minSharpness = minSharpness;
    }

    // derived properties
    public boolean isSharp() {
        return sharpness >= minSharpness;
    }

    public boolean isStub() {
        if (length < minLength && sharpness < minSharpness) {
            return true;
        }

        return false;
    }

    // methods
    public boolean write() {
        double defaultDullnessCaused = 0.25;
        return write(defaultDullnessCaused);
    }

    public boolean write(double dullnessCaused) {
        double newSharpness = sharpness - dullnessCaused;

        if (newSharpness >= minSharpness) {
            sharpness = newSharpness;
            return true; // writing did occur
        }

        return false; // writing did not occur
    }

    public boolean sharpen() {
        if (length >= minLength) {
            sharpness = 1.0;
            length -= 0.25;
            return true;
        }

        return false;
    }

}
