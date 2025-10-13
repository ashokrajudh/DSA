package arrays.better;

import java.util.Arrays;

public class FindAppearenceOnceCharacter {


            public static void main(String [] args)
            {
                 int [] array = {1,2,2,1,3,4,4,5,5,3,6};
                System.out.print(findAppearenceOnceCharacter(array));
            }

    private static int findAppearenceOnceCharacter(int[] array) {

              int maximumNumber = 0;

                for(int i=0; i< array.length;i++)
                {
                       if(array[i] > maximumNumber)
                       {
                           maximumNumber = array[i];
                       }
                }

                int [] hashArray = new int[maximumNumber+ 1];

                for(int i=0; i < array.length; i++)
                {
                      hashArray[array[i]]++;
                }




                for(int j = 0; j < hashArray.length; j++)
                {
                      if(hashArray[j] ==1)
                      {
                          return j;
                      }
                }

                return -1;


    }
}
