package arrays.optimal;

import java.util.HashMap;
import java.util.Map;

public class FindAppearenceOnceCharacter_XOR {


            public static void main(String [] args)
            {
                 int [] array = {1,2,2,1,3,4,4,5,5,3,6};
                System.out.print(findAppearenceOnceCharacter(array));
            }

    private static int findAppearenceOnceCharacter(int[] array) {

             int xorr = 0;

             for(int i=0; i < array.length; i++)
             {
                 xorr = xorr ^ array[i];
             }

             return xorr;
    }
}
