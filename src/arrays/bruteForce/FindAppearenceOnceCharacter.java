package arrays.bruteForce;

public class FindAppearenceOnceCharacter {


            public static void main(String [] args)
            {
                 int [] array = {1,2,2,1,3,4,4,5,5,3,6};
                System.out.print(findAppearenceOnceCharacter(array));
            }

    private static int findAppearenceOnceCharacter(int[] array) {



                for(int i=0; i< array.length; i++)
                {
                          int counter = 0;

                          for(int j=0; j< array.length; j++)
                          {
                                 if(array[i] == array[j])
                                 {
                                       counter ++;
                                 }

                                 if(counter > 1)
                                 {
                                     break;
                                 }
                          }

                          if(counter ==1)
                          {
                              return array[i];
                          }
                }

                return -1;
    }
}
