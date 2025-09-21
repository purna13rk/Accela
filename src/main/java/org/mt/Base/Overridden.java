package org.mt.Base;

public class Overridden extends hello{

     public Overridden(){
         System.out.println("Hello Programme");
     }

        @Override
        public void rename(){
            int a=102,b=200,c;
            c=a;
            a=b;
            b=c;

            System.out.println(b);
            System.out.println(a);

        }

    public static void main(String[] args) {
     Overridden overridden = new Overridden();
    }

    }

