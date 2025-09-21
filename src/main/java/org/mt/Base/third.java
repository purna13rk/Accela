package org.mt.Base;

import java.lang.reflect.Constructor;

public class third {
    public void sum(int a, int b){

        System.out.println(a+b);

    }
    public void sum(int a, int b, int c){
        hello h= new hello();
        System.out.println(a+b+c);
        h.rename();
    }
    public static void sum(int a,int b,int c, int d){
        System.out.println(a+b+c+d);

    }

    public static void main(String[] args) {
        third t= new third();
        t.sum(1,2);
        t.sum(3,4,5);
        hello.rename1();

        sum(1,2,4,6);
    }
}
