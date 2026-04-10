package Arrays;

/**
 * This class passes an array to a method
 *
 * @author Zubear Nassimi
 */
public class Array8 
{
    public static void main(String[]args)
    {
        int[] myArray      = {0, 1, 2, 3};
        
        doubleMyArray(myArray);
        
        for (int i : myArray)
        {
            System.out.println(i + " ");
        }
    }
    
    //this methode modifies our array
    public static void doubleMyArray(int[] someArray)
    {
        // double each element
        for(int i = 0; i < someArray.length; i++)
        {
           someArray[i] = someArray[i] * 2;
        }
    }
}
