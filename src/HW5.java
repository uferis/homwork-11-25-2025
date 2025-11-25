public class HW5 {

    public static boolean in3050(int num1, int num2) {
        //boolean isNum1Valid, isNum2Valid;

        if ((num1 >= 30 && num1 <= 40) && (num2 >= 30 && num2 <= 40)) {
            return true;
        }else if ((num1 >= 40 && num1 <= 50) && (num2 >= 40 && num2 <= 50)) {
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(in3050(30, 31));
        System.out.println(in3050(30, 41));
        System.out.println(in3050(40, 50));
    }
}
