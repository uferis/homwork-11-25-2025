public class HW4 {

    public static int max1020(int num1, int num2){
        int value;
        if((num1 >= 10 && num1 <= 20) && (num2 >= 10 && num2 <= 20)){
            if (num1 > num2){
                return num1;
            }else {
                return num2;
            }
        } else if (num1 >= 10 || num1 <= 20) {
            return num1;
        } else if (num2 >= 10 || num2 <= 20) {
            return num2;
        }
        return 0;
    }

    public static void main(String[] args) {

        System.out.println(max1020(11, 19));
        System.out.println(max1020(19, 11));
        System.out.println(max1020(11, 9));
    }
}
