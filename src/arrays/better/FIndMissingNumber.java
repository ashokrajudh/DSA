package arrays.better;

import java.util.Arrays;

public class FIndMissingNumber {


    public static void main(String[] args) {

        int[] array = {1, 2, 4, 5};
        System.out.print(findMissingNumber(array));
    }

    private static int findMissingNumber(int[] array) {

        int[] hashArray = new int[array.length + 2];

             for(int i=0; i<array.length; i++)
             {
                 hashArray[array[i]]++;
             }

             for(int j = 1; j< array.length; j++)
             {
                   if(hashArray[j] == 0)
                   {
                       return j;
                   }
             }

             return -1;
    }


}