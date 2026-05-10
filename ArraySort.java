package i211.iusb;

/**
 *Sara Sunny
 *Lab 01 - Problem 1
 *
 * @author slbru
 */
import java.util.Random;
import java.util.Arrays;
public class Sunny_Lab01_Prob1 {
    public static void main(String args[]) {
    Random rand = new Random();
  
    int array [] = new int [20];
    System.out.println("Before sort");
    for (int count = 0; count < array.length; count++) { //array populated with 20 random integers between 1-100
        array[count] = 1+rand.nextInt(100);
        System.out.printf(" %d", array[count]); //displays original array
    }
    selectionSortAscending(array); //call - ascending selection sort
    selectionSortDescending(array); //call - descending selection sort
}
public static void selectionSortAscending (int[]ary){
        for (int count = 0; count < ary.length - 1; count++){
            int smallest = count; //assigns value to smallest variable as the first element for comparison
            for (int i = count+1; i<ary.length; i++) {
                if (ary[i] < ary[smallest]){ //if element i (count+1) is smaller than smallest variable
                    smallest = i; //smallest becomes i
                }
            }
            int sNum = ary[smallest]; //temp variable sNum to help with swapping element values without coruption
            ary[smallest] = ary[count];
            ary[count] = sNum;
        }
        System.out.println("\nAscending sort");
        for (int count = 0; count < ary.length; count++){ //displays sorted array
            System.out.printf(" %d", ary[count]);
        }
    }
public static void selectionSortDescending (int[]ary){ //same concept except finding the larger integer instead
        for (int count = 0; count < ary.length - 1; count++){
            int largest = count;
            for (int i = count+1; i<ary.length; i++) {
                if (ary[i] > ary[largest]){
                    largest = i;
                }
            }
            int sNum = ary[largest];
            ary[largest] = ary[count];
            ary[count] = sNum;
        }
        System.out.println("\nDescending sort");
        for (int count = 0; count < ary.length; count++){
            System.out.printf(" %d", ary[count]);
        }
    }
}

