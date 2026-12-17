public class Lasagna {
    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int minutesInTheOven) {
        return this.expectedMinutesInOven() - minutesInTheOven;
    }

    public int preparationTimeInMinutes(int lasagnaLayers) {
        int timeToPrepareALayer = 2;
        return lasagnaLayers * timeToPrepareALayer;
    }

    public int totalTimeInMinutes(int totalLayers, int minutesInTheOven) {
        return this.preparationTimeInMinutes(totalLayers) + minutesInTheOven;
    }
}
