public class HW2 {

    public static boolean lastDigit(int num1, int num2){
        int firstLastDigit, secondLastDigit;

        firstLastDigit = num1 % 10;
        secondLastDigit = num2 % 10;

        return firstLastDigit == secondLastDigit;

    }

    public static void main(String[] args) {

        System.out.println(lastDigit(7, 17));
        System.out.println(lastDigit(6, 17));
        System.out.println(lastDigit(3, 113));

    }
}
