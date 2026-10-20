package fit.evanget.PaceConverter.Converters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UnitConverterTest {

    @Test
    void kmToMeters() {
        UnitConverter converter = new UnitConverter();
        assertEquals(7500, converter.kmToMeters(7.5));
    }

    @Test
    void metersToKm() {
        UnitConverter converter = new UnitConverter();
        assertEquals(7.5, converter.metersToKm(7500));
    }

    @Test
    void milesToMeters() {
        UnitConverter converter = new UnitConverter();
        assertEquals(5000, converter.milesToMeters(3.10686));
    }

    @Test
    void milesToKm() {
        UnitConverter converter = new UnitConverter();
        assertEquals(5, converter.milesToKm(3.10686));
    }

    @Test
    void metersToMiles() {
        UnitConverter converter = new UnitConverter();
        assertEquals(3.107, converter.metersToMiles(5000));
    }

    @Test
    void kmToMiles() {
        UnitConverter converter = new UnitConverter();
        assertEquals(3.107, converter.kmToMiles(5));
    }
}