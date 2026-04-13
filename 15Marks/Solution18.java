//remove certain letter from a string

import java.util.*;

public class Solution18{
    public static void main(String [] deep){
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();
        char key=sc.next().charAt(0);
        String nstr="";

        for(int i=0; i<str.length();i++){
            if(str.charAt(i)!=key){
                nstr=nstr+str.charAt(i);
            }
        }
        System.out.println(nstr);
    }
}