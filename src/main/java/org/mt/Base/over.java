package org.mt.Base;

public class over extends Overridden {
    public over(){
        System.out.println("over");
    }

    public static void main(String[] args) {
        over ove= new over();
String S="Hello Automation";
String Rev=new StringBuilder(S).reverse().toString();
        System.out.println(Rev);
        String Rev1="";
        //String Rev2="";
        for(int i=S.length()-1;i>=0;i--) {
            Rev1 += S.charAt(i);

        }
        System.out.println(Rev1);

            String[] Word= S.split("\\s");
            String Rev2="";
            for(String word: Word){
                String RWord="";
                for(int j=word.length()-1;j>=0;j--){
                  RWord+=word.charAt(j)  ;
                }
                Rev2= Rev2+RWord+" ";
            }
        System.out.println(Rev2);
            int arr[]={1,1,2,1,2,3,1,2,3,4};
            int max= arr[0];
            for(int num:arr){
                if(num>max) {
                    max = num;

                }
            }
                System.out.println(max);
        System.out.print("{");
            for (int k=1;k<=max;k++){
                System.out.print(k);
                if (k < max) {
                    System.out.print(", ");
            }}
        System.out.println("}");

    }
}



