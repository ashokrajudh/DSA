package arrays.bruteForce;

public class FIndMissingNumber {


        public static void main (String [] args)
        {

                int [] array = {1,2,4,5};
                System.out.print(findMissingNumber(array));
        }

    private static int findMissingNumber(int[] array) {

              for(int i=1; i <= array.length+1; i++)
              {
                     boolean missingElement= true;
                   for(int j=0; j < array.length; j++)
                   {
                         if(array[j] == i)
                         {

                              missingElement = false;
                              break;
                         }
                   }

                   if(missingElement == true)
                   {
                       return i;
                   }
              }

              return -1;
    }
}
