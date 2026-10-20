package fit.evanget.PaceConverter.Converters;

import fit.evanget.PaceConverter.Formats.NumberFormatter;

public class UnitConverter {
    private final NumberFormatter numberFormatter;

    public UnitConverter() {
        this.numberFormatter = new NumberFormatter();
    }

    public int kmToMeters(double km) {
        return (int) (km * 1000.0);
    }

    public double metersToKm(int meters) {
        return this.numberFormatter.doubleFormat(meters / 1000.0);
    }

    public int milesToMeters(double miles) {
        return (int) (miles * 1609.344);
    }

    public double milesToKm(double miles) {
        return this.numberFormatter.doubleFormat(miles * 1.60934);
    }

    public double metersToMiles(double meters) {
        return this.numberFormatter.doubleFormat(meters * 0.000621371);
    }

    public double kmToMiles(double meters) {
        return this.numberFormatter.doubleFormat(meters * 0.621371);
    }
}
