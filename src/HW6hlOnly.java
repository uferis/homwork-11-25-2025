public class HW6hlOnly {

    public static int fixTeen(int n){ // Separate method shows decomposition
        if ((n >= 13 && n <= 19) && (n != 15 && n != 16)){
            /// can't put (n != 15 || n != 16) because either n != 15 or n != 16 would become true
            /// and the statement would be true. Therefore, we need a stricter operator (&&).
            return 0;
        }
        return n;
    }

    public static int noTeenSum(int a, int b, int c){
        a = fixTeen(a);
        b = fixTeen(b);
        c = fixTeen(c);

        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(noTeenSum(1, 2, 3)); // 6
        System.out.println(noTeenSum(2, 13, 1)); // 3
        System.out.println(noTeenSum(2, 1, 14)); // 3
        System.out.println(noTeenSum(15, 13, 20)); // 35
    }
}
