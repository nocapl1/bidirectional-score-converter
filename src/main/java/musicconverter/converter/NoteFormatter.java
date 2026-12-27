package musicconverter.converter;

public class NoteFormatter {

    public String formatNote(int scaleDegree,
                             int octaveDifference,
                             String rhythmType) {

        StringBuilder result = new StringBuilder();

        result.append(scaleDegree);

        //Octave markers
        if (octaveDifference > 0) {
            for (int i = 0; i < octaveDifference; i++) {
                result.append("\u0307");
            }
        } else if (octaveDifference < 0) {
            for (int i = 0; i > octaveDifference; i--) {
                result.append("\u0323");
            }
        }

        //Rhythm markers
        switch (rhythmType) {

            case "whole":
                result.append("---");
                break;

            case "half":
                result.append("-");
                break;

            case "quarter":
                break;

            case "eighth":
                result.append("\u0332");
                break;

            case "sixteenth":
                result.append("\u0332\u0332");
                break;

            case "dotted-whole":
                result.append("-----");
                break;

            case "dotted-half":
                result.append("--");
                break;

            case "dotted-quarter":
                result.append("-");
                break;

            case "dotted-eighth":
                result.append("\u0332.");
                break;

            case "dotted-sixteenth":
                result.append("\u0332\u0332.");
                break;

            default:
                throw new IllegalArgumentException(
                    "Unsupported rhythm type: " + rhythmType
                );
        }

        return result.toString();
    }

    //Format rests
    public String formatRest(String rhythmType) {

        return formatNote(0, 0, rhythmType);
    }

    public String formatGraceNote(int scaleDegree, int octaveDifference) {

        String note = formatNote(scaleDegree, octaveDifference, "quarter");

        return "(" + note + ")";
    }
}