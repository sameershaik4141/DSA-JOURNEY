public class Dollar {
    public static void main(String[] args) {
        double rupees = 53;
        double dollars = inDollars(rupees);
        System.out.printf("%.2f USD\n", dollars);
    }

    public static double inDollars(double rupees) {
        return rupees / 84;
    }
}
