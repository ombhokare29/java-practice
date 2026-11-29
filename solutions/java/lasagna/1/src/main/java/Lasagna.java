public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method

    // TODO: define the 'remainingMinutesInOven()' method

    // TODO: define the 'preparationTimeInMinutes()' method

    // TODO: define the 'totalTimeInMinutes()' method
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
