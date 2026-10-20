package fit.evanget.PaceConverter.Formats;

import fit.evanget.PaceConverter.Formats.NumberFormatter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberFormatterTest {

    @Test
    void doubleFormat() {
        NumberFormatter formatter = new NumberFormatter();
        assertEquals(20.282, formatter.doubleFormat(20.28123456789123456789 ));
    }
}