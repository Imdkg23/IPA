/*Example :
input string : my name is Deep12
output : yes (print the last letter of each word ignore digits) */

import java.util.*;

public class Solution6 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        String res="";

        String arr[]=str.split(" ");

        for(int i=0; i<arr.length; i++){

            
            if(Character.isLetter(arr[i].charAt(arr[i].length()-1))){
                res=res+arr[i].charAt(arr[i].length()-1);
            }
        }
        System.out.println(res);
    }
}
