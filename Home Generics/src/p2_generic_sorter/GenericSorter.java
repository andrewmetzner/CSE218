package p2_generic_sorter;

public class GenericSorter {

    public static <T extends Comparable<T>> void insertionSort(T[] array) {
        int in;
        int out;

        // 'out' is the boundary between sorted and unsorted
        for (out = 1; out < array.length; out++) {
            T temp = array[out]; // Store the "key" element
            in = out;

            /* Shift elements of the sorted section to the right 
               if they are "greater" than our temp.
               
               For Descending (Highest GPA first), compareTo(temp) > 0 
               if your Student class's compareTo is written for High-to-Low.
            */
            while (in > 0 && array[in - 1].compareTo(temp) > 0) {
                array[in] = array[in - 1];
                in--;
            }
            
            // Re-insert the temp value into its correct position
            array[in] = temp;
        }
    }
}