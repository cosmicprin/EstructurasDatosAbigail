import java.util.ArrayList;

public class MinHeap {
    private ArrayList<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    /*metodos*/
    public void insert(int value) {
        heap.add(value);
        upHeapify(heap.size() - 1);
    }

    public int peek() {
        if (heap.isEmpty()) return -1;
        return heap.get(0);
    }

    public int eliminarMin() {
        if (heap.isEmpty()) return -1;

        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            downHeapify(0);
        }
        return min;
    }

    public void heapify(ArrayList<Integer> arr) {
        heap = arr;
        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void upHeapify(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index) < heap.get(parent)) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void downHeapify(int index) {
        int size = heap.size();

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && heap.get(left) < heap.get(smallest))
                smallest = left;

            if (right < size && heap.get(right) < heap.get(smallest))
                smallest = right;

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void mostrarHeap() {
        System.out.println(heap);
    }
}