/*Example : 
Input : I am Deep Kumar Ghosh i live in asia
Output : Iaiia (print the 1st letter of each word if it is a vowel)

 */

import java.util.*;

public class Solution8 {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        String arr[]=str.split(" ");

        String nstr="";

        for(int i=0; i<arr.length; i++){
            char letter=arr[i].charAt(0);
            if(letter=='a' || letter=='e'|| letter=='i'|| letter=='u' || letter=='o' ||
                letter=='A' || letter=='E'|| letter=='I'|| letter=='O' || letter=='U'
            ){
                nstr=nstr+letter;
            }
        }
        System.out.println(nstr);

    }
}
