package org.mt.Base;

import java.util.HashMap;

public class programm extends parent{
    public static void main(String[] args) {
programm p= new programm();
p.sample();
p.sum(10,20,30);

        String s = "my name is purna";
        String s1= s.replaceAll("\\s","");
        HashMap<Character,Integer> ch= new HashMap<>();
            for(char c: s1.toCharArray()){
                ch.put(c,ch.getOrDefault(c,0)+1);
            }

        System.out.println(ch);
            


        }
      @Override
      public void sum(int a, int b, int c){
          c=a+b;
          System.out.println("Print" +c);
        }}

