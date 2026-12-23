package musicconverter.converter;

import musicconverter.model.Measure;
import java.util.List;

public class MeasureFormatter {

    public String formatMeasureNumbers(List<Measure> measures) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < measures.size(); i++) {

            result.append(measures.get(i).getNumber());

            if (i < measures.size() - 1) {
                result.append(" | ");
            }
        }

        return result.toString();
    }

    public String formatMeasureNotes(List<String> notes) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < notes.size(); i++) {

            result.append(notes.get(i));

            if (i < notes.size() - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public String formatAllMeasures(List<List<String>> allMeasures) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < allMeasures.size(); i++) {

            result.append(formatMeasureNotes(allMeasures.get(i)));

            if (i < allMeasures.size() - 1) {
                result.append(" | ");
            }
        }

        return result.toString();
    }
}