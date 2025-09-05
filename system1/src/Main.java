import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();

        System.out.println(multiplyByAdding(a, b));
        System.out.println(multiplyByDividing(a, b));
        System.out.println(multiplyRecursive(a, b));
        System.out.println(multiplyWithLogs(a, b));

        if (Math.log10(b)/Math.log10(2)%1==0){
            System.out.println(multiplyByShifting(a, b));
        }
    }

    static int multiplyByAdding(int a, int b){
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }

    static int multiplyByDividing(int a, int b){
        return (int)(a / (1 / (double) b));
    }

    private static int multiplyRecursive(double a, double b) {
        if (a == 0 || b == 0) {
            return 0;
        } else if (b > 0) {
            return (int) (a + multiplyRecursive(a, b - 1));
        }
        return -multiplyRecursive(a, -b);
    }

    public static int multiplyWithLogs(int a, int b) {
        return (int) Math.pow(10, (Math.log10(a) + Math.log10(b)));
    }

    public static int multiplyByShifting(int a, int b){
        double power = Math.log10(b)/Math.log10(2);
        return (a << (int)power);
    }
}