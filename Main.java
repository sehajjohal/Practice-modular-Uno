import java.util.Scanner;

class Grades {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double g1 = getGrade(in, 1);
        double g2 = getGrade(in, 2);
        double g3 = getGrade(in, 3);
        double g4 = getGrade(in, 4);
        double g5 = getGrade(in, 5);

        double average = (g1 + g2 + g3 + g4 + g5) / 5;
        double highest = getHighest(g1, g2, g3, g4, g5);
        double lowest = getLowest(g1, g2, g3, g4, g5);

        printSummary(average, highest, lowest);
    }

    public static double getGrade(Scanner in, int num) {
        System.out.print("Enter grade " + num + ": ");
        return in.nextDouble();
    }

    public static double getHighest(double a, double b, double c, double d, double e) {
        double max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        if (d > max) max = d;
        if (e > max) max = e;
        return max;
    }

    public static double getLowest(double a, double b, double c, double d, double e) {
        double min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        if (d < min) min = d;
        if (e < min) min = e;
        return min;
    }

    public static void printSummary(double avg, double high, double low) {
        System.out.println("\nAverage: " + avg);
        System.out.println("Highest: " + high);
        System.out.println("Lowest: " + low);
    }
}
