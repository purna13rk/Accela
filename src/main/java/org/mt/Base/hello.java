package org.mt.Base;

public class hello {
    public static void parent(){
        System.out.println("Hello");
    }
 public void rename(){
        int a=10,b=20;
        a=a+b;
        b=a-b;
     System.out.println(b);
        a=a-b;
     System.out.println(a);

 }
 public static void rename1(){
     System.out.println("Hello");
 }


    static {
        String S="Hello World parent";
        int ah=101;
        System.out.println(ah + S);
    }
}
