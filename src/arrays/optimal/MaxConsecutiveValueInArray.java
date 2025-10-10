package arrays.optimal;

public class MaxConsecutiveValueInArray {


              public static void main (String [] args)
              {

                    int [] array =  {1,1,0,1,1,1,0,1,1};

                    int consecutiveValue = 1;

                       System.out.print(findMaxConsecutiveValue(array, consecutiveValue));

              }

    private static int findMaxConsecutiveValue(int[] array, int consecutiveValue) {

                    int maxConsecutiveValue = 0;
                    int  counter = 0;

                    for(int i=0; i < array.length; i++)
                    {
                          if(array[i] == consecutiveValue)
                          {
                                counter++;
                                maxConsecutiveValue = Math.max(maxConsecutiveValue, counter);
                          }

                          else
                          {
                                 counter = 0;
                          }
                    }

                    return maxConsecutiveValue;
    }


}
