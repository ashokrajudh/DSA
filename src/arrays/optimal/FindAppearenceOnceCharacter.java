package arrays.optimal;

import java.util.HashMap;
import java.util.Map;

public class FindAppearenceOnceCharacter {


            public static void main(String [] args)
            {
                 int [] array = {1,2,2,1,3,4,4,5,5,3,6};
                System.out.print(findAppearenceOnceCharacter(array));
            }

    private static int findAppearenceOnceCharacter(int[] array) {

              HashMap<Integer, Integer> map = new HashMap<>();

              for(int i=0;i < array.length; i++)
              {
                    map.put(array[i], map.getOrDefault(array[i], 0)+1);
              }


              for(Map.Entry<Integer, Integer> element : map.entrySet())
              {
                    if(element.getValue() ==1)
                    {
                         return element.getKey();
                    }
              }

              return -1;
    }
}
