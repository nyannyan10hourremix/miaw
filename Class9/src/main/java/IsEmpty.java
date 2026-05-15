public class IsEmpty {
    static void main() {
        String str1 = "";
        String str2 = "snow";
        if (str1.equals("")){
            System.out.println("empty");
        } else {
            System.out.println("not empty");
        }
        //or
        System.out.println(str2.isEmpty());
        //or
        if(str1.length()==0){
            System.out.println("empty");
        }else{
            System.out.println("not empty");
        }
    }
}
