public class Lasagna {
    
    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int a) {
        return expectedMinutesInOven() - a;
    }

    public int preparationTimeInMinutes(int b) {
        return 2 * b;
    }

    public int totalTimeInMinutes(int c, int d) {

        return preparationTimeInMinutes(c) + d;
    }
    
}
