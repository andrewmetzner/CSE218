package p1;

import java.util.*;

class Heap {
    private ArrayList<Integer> heap;
    private boolean isMinHeap;

    public Heap(boolean isMinHeap) {
        this.heap = new ArrayList<>();
        this.isMinHeap = isMinHeap;
    }

    private boolean compare(int a, int b) {
        if (isMinHeap) return a < b;   // min heap
        else return a > b;             // max heap
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void insert(int value) {
        heap.add(value);
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (compare(heap.get(index), heap.get(parent))) {
                swap(index, parent);
                index = parent;
            } else break;
        }
    }

    public int extractRoot() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int root = heap.get(0);
        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return root;
    }
    
    public void displayTree() {
        if (heap.isEmpty()) {
            System.out.println("(empty)");
            return;
        }

        int n = heap.size();
        int height = (int) Math.ceil(Math.log(n + 1) / Math.log(2));

        int index = 0;

        for (int level = 0; level < height; level++) {
            int levelCount = (int) Math.pow(2, level);

            // spacing grows as tree gets deeper
            int spacing = (int) Math.pow(2, height - level);

            System.out.print(" ".repeat(spacing / 2));

            for (int i = 0; i < levelCount && index < n; i++) {
                System.out.printf("%3d", heap.get(index++));
                System.out.print(" ".repeat(spacing));
            }

            System.out.println();
        }
    }

    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int target = index;

            if (left < size && compare(heap.get(left), heap.get(target))) {
                target = left;
            }

            if (right < size && compare(heap.get(right), heap.get(target))) {
                target = right;
            }

            if (target != index) {
                swap(index, target);
                index = target;
            } else break;
        }
    }

    public void display() {
        System.out.println(heap);
    }
}