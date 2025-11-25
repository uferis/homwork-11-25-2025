import org.w3c.dom.Text;

public class Ex5 {
    public static boolean xyzMiddle(String text){
        int firstIndex;
        int lastIndex;
        int value1, value2;
        int result;

        if (text.contains("xyz")){
            firstIndex = text.indexOf('x');
            lastIndex = text.indexOf('z');

            value1 = text.substring(0, firstIndex).length();
            value2 = text.substring(lastIndex+1, text.length()).length();

             if(Math.abs(value1-value2) == 0 || Math.abs(value1-value2) == 1){
                 return true;
             }else{
                 return false;
             }
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(xyzMiddle("AAAxyzB"));
    }

}
