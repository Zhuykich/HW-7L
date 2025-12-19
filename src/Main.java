import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] x = new int[]{1, 2, 3};
        float[] y = {1.57f, 7.654f, 9.986f};
        char[] z = {'x', 'y', 'z'};

        // 2 задание

        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i]);
            if (i == x.length - 1){
                break;
            }
            System.out.print(", ");
        }
        System.out.println();
        for (int i = 0; i < y.length; i++) {
            System.out.print(y[i]);
            if (i == y.length - 1) {
                break;
            }
            System.out.print(", ");
        }
        System.out.println();
        for (int i = 0; i < z.length; i++) {
            System.out.print(z[i]);
            if (i == z.length - 1) {
                break;
            }
            System.out.print(", ");
        }
        System.out.println();
        System.out.println();

        // 3 задание

        for (int i = x.length - 1; i >= 0; i--) {
            System.out.print(x[i]);
            if (i == 0){
                break;
            }
            System.out.print(", ");
        }
        System.out.println();
        for (int i = y.length - 1; i >= 0; i--) {
            System.out.print(y[i]);
            if (i == 0){
                break;
            }
            System.out.print(", ");
        }
        System.out.println();
        for (int i = z.length - 1; i >= 0; i--) {
            System.out.print(z[i]);
            if (i == 0){
                break;
            }
            System.out.print(", ");
        }
        System.out.println();
        System.out.println();

        // 4 задание

        for (int i = 0; i < x.length; i++){
            if (x[i] % 2 != 0){
                x[i]++;
            }
        }
        System.out.println(Arrays.toString(x));
    }
}