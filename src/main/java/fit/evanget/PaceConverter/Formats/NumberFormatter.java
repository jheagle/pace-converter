package fit.evanget.PaceConverter.Formats;

import java.math.RoundingMode;
import java.text.DecimalFormat;

public class NumberFormatter {
    public double doubleFormat(double number) {
        DecimalFormat df = new DecimalFormat("#.###");
        df.setRoundingMode(RoundingMode.CEILING);
        return Double.parseDouble(df.format(number));
    }
}
