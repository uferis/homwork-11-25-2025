public class HW3 {

    public static boolean monkeyTrouble(boolean aSmile, boolean bSmile){

        // XOR gate :D
        return aSmile == bSmile; //(aSmile && bSmile) || (!aSmile && !bSmile);
    }

    public static void main(String[] args) {
        System.out.println(monkeyTrouble(true, true));
        System.out.println(monkeyTrouble(false, false));
        System.out.println(monkeyTrouble(true, false));
    }
}
