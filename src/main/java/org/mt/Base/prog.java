package org.mt.Base;

public class prog {
    public static void main(String[] args) {
        String input= "P u r n a Ch a n d r a";
        String i = input.replaceAll("\\s+", "");
        System.out.println(i);
      String A=  i.replace("Chandra"," Chandra");
        System.out.println(A);
        int[] arr= {1,3,2,8,4,6,9};
        int max=arr[0];
        int min = arr[0];

        for(int num : arr){
            if(num>max){
                max=num;
            }

        }
        System.out.println(max);

        for(int num: arr){
            if(num<min){
                min=num;
            }
        }
        System.out.println(min);
    }
}
