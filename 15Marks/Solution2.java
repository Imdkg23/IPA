// Example :
// String input : deep
// Character input : d
// Output : 0


import java.util.*;

public class Solution2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String name=sc.nextLine();

        char c=sc.next().charAt(0);

        //char arr[]=name.toCharArray();

        for(int i=0; i <name.length();i++){
            if(name.charAt(i)==c){
                System.out.println(i);
            }
        }
    }
}
