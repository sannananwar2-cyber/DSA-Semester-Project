public class ERPriorityQueue {
    private Patient[] heap;
    private int       count;
    private static final int DEFAULT_CAPACITY = 50;
    public ERPriorityQueue() {
        heap  = new Patient[DEFAULT_CAPACITY];
        count = 0;
    }
    public void enqueue(Patient p) {
        if (count >= heap.length) {
            System.out.println("  [QUEUE] Priority queue is full!");
            return;
        }
        heap[count] = p;
        bubbleUp(count);
        count++;
        System.out.println("  [QUEUE] Enqueued: " + p);
    }
    public Patient dequeue() {
        if (isEmpty()) {
            System.out.println("  [QUEUE] Priority queue is empty.");
            return null;
        }
        Patient top = heap[0];
        count--;
        heap[0] = heap[count];
        heap[count] = null;
        if (!isEmpty()) bubbleDown(0);
        System.out.println("  [QUEUE] Admitting next patient: " + top);
        return top;
    }
    public Patient peek() {
        if (isEmpty()) return null;
        return heap[0];
    }
    public boolean isEmpty() { return count == 0; }
    public int     size()    { return count; }
    private void bubbleUp(int idx) {
        while (idx > 0) {
            int parent = (idx - 1) / 2;
            if (heap[parent].getSeverity() > heap[idx].getSeverity()) {
                swap(parent, idx);
                idx = parent;
            } else {
                break;
            }
        }
    }
    private void bubbleDown(int idx) {
        while (true) {
            int left     = 2 * idx + 1;
            int right    = 2 * idx + 2;
            int smallest = idx;
            if (left  < count && heap[left].getSeverity()  < heap[smallest].getSeverity()) smallest = left;
            if (right < count && heap[right].getSeverity() < heap[smallest].getSeverity()) smallest = right;
            if (smallest != idx) {
                swap(idx, smallest);
                idx = smallest;
            } else {
                break;
            }
        }
    }
    private void swap(int i, int j) {
        Patient tmp = heap[i];
        heap[i]     = heap[j];
        heap[j]     = tmp;
    }
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("  [QUEUE] Priority queue is empty.");
            return;
        }
        System.out.println("  ── Priority Queue (heap order) ──");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + heap[i]);
        }
    }
}