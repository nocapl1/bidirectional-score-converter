package musicconverter.converter;

public class KeySignatureConverter {

    public int getTonicMidi(int fifths) {

        switch (fifths) {
            case -7:
                return 59; //C-flat major
            case -6:
                return 66; //G-flat major
            case -5:
                return 61; //D-flat major
            case -4:
                return 68; //A-flat major
            case -3:
                return 63; //E-flat major
            case -2:
                return 70; //B-flat major
            case -1:
                return 65; //F major
            case 0:
                return 60; //C major
            case 1:
                return 67; //G major
            case 2:
                return 62; //D major
            case 3:
                return 69; //A major
            case 4:
                return 64; //E major
            case 5:
                return 71; //B major
            case 6:
                return 66; //F-sharp major
            case 7:
                return 61; //C-sharp major
            default:
                throw new IllegalArgumentException(
                    "Invalid key signature: " + fifths
                );
        }
    }
}