package ex_selectionSort;

public class SelectionSortTracers {
    private int[] a;
    private int nElems;

    public SelectionSortTracers(int[] array) {
        this.a = array;
        this.nElems = array.length;
    }
    
    public void display(int partition) {
        System.out.print("[");
        for (int i = 0; i < nElems; i++) {
            System.out.print(a[i]);
            
            if (i == partition && i < nElems - 1) {
                System.out.print(" | ");
            } else if (i < nElems - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public void selectionSortWithTrace() {
        int comparisons = 0;

        for (int out = 0; out < nElems - 1; out++) {
            int min = out;
            
            System.out.println("Iteration " + (out + 1) + ":");
            
            // Inner loop to find the minimum
            for (int in = out + 1; in < nElems; in++) {
                comparisons++;
                if (a[in] < a[min]) {
                    min = in;
                }
            }

            // Perform the swap
            if (min != out) {
                System.out.println("  Action: Found min " + a[min] + ". Swap with " + a[out]);
                swap(out, min);
            } else {
                System.out.println("  Action: " + a[out] + " is already min. No swap.");
            }

            // Display current state with the | separator
            displayWithPipe(out);
            System.out.println();
        }
        System.out.println("Total comparisons made: " + comparisons);
    }

    private void swap(int one, int two) {
        int temp = a[one];
        a[one] = a[two];
        a[two] = temp;
    }

    // Helper to visualize the sorted | unsorted boundary
    private void displayWithPipe(int sortedIdx) {
        System.out.print("  Current State: [");
        for (int i = 0; i < nElems; i++) {
            System.out.print(a[i]);
            // Place the pipe after the element we just "fixed"
            if (i == sortedIdx && i < nElems - 1) {
                System.out.print(" | ");
            } else if (i < nElems - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}