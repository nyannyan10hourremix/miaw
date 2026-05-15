package org.example.tryCatch.task;

public class Return {
    static void main() {
        int result = parse("ghjkjh");
        System.out.println(result);
    }
    static int parse(String s){
        try{
            return Integer.parseInt(s);
        } catch (Throwable e){
            System.err.println("Error! Cannot be parsed from text to integer. "+e.getMessage());
            return 0;
        } finally {
            System.out.println("Finished!");
        }
    }
}
