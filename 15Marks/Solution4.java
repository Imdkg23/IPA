//Remove duplicates from a string



import java.util.*;

public class Solution4{
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);

        String str=sc.nextLine();
        String temp="";

        for(int i=0; i<str.length();i++){
            if(temp.indexOf(str.charAt(i))==-1){// indexOf(i)--> returns the index of certain letter -1 means letter is not present
                temp=temp+str.charAt(i);
            }
        }

        System.out.println(temp);
    }
}