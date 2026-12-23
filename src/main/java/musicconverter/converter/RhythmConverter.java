package musicconverter.converter;

public class RhythmConverter {

    public String getRhythmType(int duration, int divisions) {

        if (divisions <= 0 || duration <= 0) {
            throw new IllegalArgumentException(
                "Duration and divisions must be positive."
            );
        }

        double quarterNotes = (double) duration / divisions;

        if (quarterNotes == 6.0) {
            return "dotted-whole";
        } else if (quarterNotes == 3.0) {
            return "dotted-half";
        } else if (quarterNotes == 1.5) {
            return "dotted-quarter";
        } else if (quarterNotes == 0.75) {
            return "dotted-eighth";
        } else if (quarterNotes == 0.375) {
            return "dotted-sixteenth";
        } else if (quarterNotes == 4.0) {
            return "whole";
        } else if (quarterNotes == 2.0) {
            return "half";
        } else if (quarterNotes == 1.0) {
            return "quarter";
        } else if (quarterNotes == 0.5) {
            return "eighth";
        } else if (quarterNotes == 0.25) {
            return "sixteenth";
        } else {
            return "unknown";
        }
    }

    public String getRestRhythmType(int duration, int divisions) {

        return getRhythmType(duration, divisions);
    }
}