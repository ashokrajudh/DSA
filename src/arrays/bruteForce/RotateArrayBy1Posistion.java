package arrays.bruteForce;

import java.util.Arrays;

public class RotateArrayBy1Posistion {




                     public static void main(String [] args)
                     {


                              int [] array = {1,3,5,7,8};
                              int rotate = 1;

                              rotateArraY(array, rotate);
                             System.out.print(Arrays.toString(array));



                     }

    private static void rotateArraY(int[] array, int rotate) {

                         int temp = array[0];

                         for(int i=1; i< array.length; i++)
                         {
                               array[i-1] = array[i];
                         }

                         array[array.length-1] = temp;


    }
}
