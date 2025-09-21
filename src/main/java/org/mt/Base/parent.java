package org.mt.Base;

public class parent {
    private int a = 10;

    public  void sample() {
        System.out.println(a);
    }
    public void sample(int a,int b, int c){
        System.out.println(a+b+c);
    }
    public void sample(String S){
        System.out.println(S);
    }

    public static void main(String[] args) {
        parent p = new parent();
        p.sample("Hello");
        p.sample(10,20,30);
    }

    public void sum(int a, int b, int c){
        c=a+b;
        System.out.println(c);
}}