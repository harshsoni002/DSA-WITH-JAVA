public class largestInArr {
    public static int getLargest(int numbers[]){
        int largest=Integer.MIN_VALUE; // -INFINITY
        

        for(int i=0;i<numbers.length;i++){
            if(largest<numbers[i]){
                largest=numbers[i];
            }

        }
        return largest;
    }

    public static void main(String args[]){
        int numbers[]={1,2,3,6,4,5};
        System.out.println("Largest number in array"+getLargest(numbers));

    }
    
}
