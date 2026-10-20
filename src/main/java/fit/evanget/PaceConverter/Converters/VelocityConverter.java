package fit.evanget.PaceConverter.Converters;

import org.jetbrains.annotations.NotNull;

public class VelocityConverter {
    private final PaceConverter paceConverter;

    public VelocityConverter() {
        this.paceConverter = new PaceConverter();
    }

    public double paceKmToVelocityKm(int @NotNull [] pace) {
        return this.paceConverter.distanceKmPaceOverTime(pace, new int[] {1, 0, 0});
    }

    public double paceMilesToVelocityMiles(int @NotNull [] pace) {
        return this.paceConverter.distanceMilesPaceOverTime(pace, new int[] {1, 0, 0});
    }
}
