package com.garden.util;

public class PlotAllocationConflictException extends Exception {

    public PlotAllocationConflictException() {
        super("Plot allocation conflict detected. Overlapping allocation exists.");
    }

    public PlotAllocationConflictException(String message) {
        super(message);
    }
}
