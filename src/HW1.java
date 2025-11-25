public class HW1 {
    public static String startOz(String text){
        int oIndex = -1;
        int zIndex = -1;
        String value;

        if(text.contains("oz")){
            return "oz";
        }

        if(text.contains("o") && text.contains("z")){

            if(text.indexOf('o') < text.indexOf('z')){
                return "o";
            } else {
                return "z";
            }

            //System.out.println(text.indexOf('o'));
            //System.out.println(text.indexOf('z'));
        } else if (text.contains("o")) {
            return "o";
        } else if (text.contains("z")) {
            return "z";
        }
        return "None";
    }

    public static void main(String[] args) {
        System.out.println(startOz("ozymandias"));
        System.out.println(startOz("bzoo"));
        System.out.println(startOz("oxx"));
    }
}
