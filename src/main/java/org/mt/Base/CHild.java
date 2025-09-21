package org.mt.Base;

public class CHild{
    int a;
    int b;
    String Name;
    String City;
    static String Company;

    public static void m(Double args) {
        hello.parent();
        System.out.println("Method Overloading");
        CHild c=new CHild();
        c.a=10;
        c.b=20;
        c.Name="Hello";
        c.City="Hyderabad";
        int d=c.a+c.b;
        System.out.println(d);
        Company ="India Pvt Ltd";
        System.out.println(Company);
        int f= c.sum();
        String HH= c.name();
        System.out.println(f);
        System.out.println(HH);
        int hf=sum1();
        String ha= name1();
        System.out.println(hf +" "+ ha);

    }

public static void Car(int args){
    System.out.println("Method Overloading");
}

public static void Vehicle(int a,int b,int c){
    System.out.println("Vehicle Name");
    c=a+b;
    System.out.println(c);
}
    public static void main(String[] args) {

        Car(1);
       m(1.5);
       Vehicle(1,2,3);
     Overridden o=new Overridden();
     hello h=new hello();
       o.rename();
       hello.rename1();

    }
public int sum(){
        return 13;
}
public String name() {
    return "Automation";
}
public static int sum1(){
        return 45;
}
public static String name1(){
        return "Selenium";
}

static {
        String S="Hello World";
        int ah=10;
    System.out.println(ah + S);
}
    }

