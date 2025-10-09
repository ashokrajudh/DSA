package arrays.optimal;

public class FIndMissingNumber {


    public static void main(String[] args) {

        int[] array = {1, 2, 4, 5};
        int n = 5;
        System.out.print(findMissingNumber(array, n));
    }

    private static int findMissingNumber(int[] array, int  n) {


            int totalSum = n*(n+1)/2;

            int currentSum = 0;

             for(int i=0; i<array.length; i++)
             {
                 currentSum += array[i];
             }

            return totalSum - currentSum;


    }


}