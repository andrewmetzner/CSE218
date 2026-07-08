package wb2_objectSort;

import java.util.Comparator;

public class BasicSorting {
    private Card[] a;
    private int nElems;

    public BasicSorting(int maxSize) {
        a = new Card[maxSize];
        nElems = 0;
    }

    public void insert(Card value) {
        a[nElems++] = value;
    }
    
    public void bubbleSort(Comparator<Card> comp) {
        int out;
        int in;
        
        // out > 0 ensures we compare the last remaining pair (index 0 and 1)
        for (out = nElems - 1; out > 0; out--) { 
            for (in = 0; in < out; in++) {
            	// Use the Comparator's rules here
                if (comp.compare(a[in], a[in + 1]) > 0) {
                    // MUST swap neighbors to be a true Bubble Sort
                    swap(in, in + 1); // Swapping NEIGHBORS
                }
            }
        }
    }
    
    public void selectionSort(Comparator<Card> comp) {
        int out, in, min;

        for (out = 0; out < nElems - 1; out++) {
            min = out;
            for (in = out + 1; in < nElems; in++) {
                // Use comparator to find the "minimum" based on current rules
                if (comp.compare(a[in], a[min]) < 0) {
                    min = in;
                }
            }
            swap(out, min); // Only one swap per outer loop
        }
    }

    public void insertionSort(Comparator<Card> comp) {
        int in, out;

        for (out = 1; out < nElems; out++) {
            Card temp = a[out];
            in = out;
            
            // Shift elements until we find the correct insertion point
            // comp.compare(a[in - 1], temp) > 0 means a[in-1] is "larger" than temp
            while (in > 0 && comp.compare(a[in - 1], temp) > 0) {
                a[in] = a[in - 1];
                in--;
            }
            a[in] = temp;
        }
    }

    private void swap(int one, int two) {
        Card temp = a[one];
        a[one] = a[two];
        a[two] = temp;
    }

    public void display() {
        for(int i = 0; i < nElems; i++) {
            System.out.print("[" + a[i] + "] ");
        }
        System.out.println();
    }
    
}