//Reverse the sentence

import java.util.*;
public class Solution17 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        String nstr="";

        String arr[]=str.split(" ");

        for(int i=arr.length-1; i>=0; i--){
            nstr=nstr+arr[i] + " ";
        }

        System.out.println(nstr);
    }
}
