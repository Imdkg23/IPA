//Count number of characters and spaces

import java.util.*;

public class Solution5 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        String str=sc.nextLine();

        int s_count=0,c_count=0;

        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)==' '){
                s_count++;
            }
            if(str.charAt(i)>='a' || str.charAt(i)<='z' || str.charAt(i)>='A' || str.charAt(i)<='Z'){
                c_count++;
            }
        }

        System.out.print(s_count + " "+c_count);
    }
}
