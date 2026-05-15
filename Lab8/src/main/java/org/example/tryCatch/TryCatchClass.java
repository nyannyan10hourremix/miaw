package org.example.tryCatch;

public class TryCatchClass {
    static void main() {
        divide1(5,3);
        divide1(5,0);

    }
    public static void divide1(int a, int b){
        try{
            int result = a/b;
            System.out.println(result);
        } catch(Throwable e){
            System.err.println(e);
        } finally {
            System.out.println("finally");
        }
    }
}
