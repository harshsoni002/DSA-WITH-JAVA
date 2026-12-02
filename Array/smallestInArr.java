import java.util.*;

public class smallestInArr {

    public static int getSmallest(int numbers[]){
        int smallest=Integer.MAX_VALUE;

        for(int i=0; i<numbers.length;i++){
            if(smallest>numbers[i]){
                smallest=numbers[i];
            }

        }
return smallest;
    }

    public static void  main(String args[]){
        int numbers[]={1,2,3,4,5,6};
        System.out.println("smallest number is "+getSmallest(numbers));
        

    }
    
}