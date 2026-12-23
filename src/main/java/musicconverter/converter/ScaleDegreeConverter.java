package musicconverter.converter;

public class ScaleDegreeConverter {

    public int getScaleDegree(int noteMidi, int tonicMidi) {

        int difference = (noteMidi - tonicMidi) % 12;

        if (difference < 0) {
            difference += 12;
        }

        switch (difference) {
            case 0:
                return 1;
            case 2:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 7:
                return 5;
            case 9:
                return 6;
            case 11:
                return 7;
            default:
                return -1;
        }
    }
}