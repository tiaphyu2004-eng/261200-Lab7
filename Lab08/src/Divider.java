public class Divider {
    public static int divideByThree(int input) {
        return input/3;
    }

    public static int divideByTwo(int input) {
        return input/2;
    }

    public static int divideByNine(int input) {
        return divideByThree(divideByThree(input));
    }

}
