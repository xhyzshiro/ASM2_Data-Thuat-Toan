import java.util.ArrayList;
import java.util.List;

public class StudentPriorityQueue {
    // Sử dụng ArrayList để lưu trữ các phần tử của Max-Heap
    private List<Student> heap;

    public StudentPriorityQueue() {
        this.heap = new ArrayList<>();
    }

    // Kiểm tra xem Heap có rỗng không (Dùng cho Error Handling - P5)
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // Thêm sinh viên vào hàng đợi (Heap)
    public void insert(Student student) {
        heap.add(student); // Thêm vào cuối
        int currentIndex = heap.size() - 1;
        // Heapify Up: đưa phần tử mới lên vị trí đúng (theo Max-Heap property)
        heapifyUp(currentIndex);
    }

    // Lấy và xóa sinh viên có điểm số cao nhất (Extract Max)
    // Đây là sinh viên được xếp hạng cao nhất
    public Student extractMax() {
        // Xử lý lỗi (Error Handling - P5): Nếu Heap rỗng
        if (isEmpty()) {
            throw new IllegalStateException("Priority Queue is empty. Cannot extract max.");
        }

        if (heap.size() == 1) {
            return heap.remove(0);
        }

        // Đổi chỗ phần tử gốc (max) với phần tử cuối
        Student maxStudent = heap.get(0);
        heap.set(0, heap.remove(heap.size() - 1));

        // Heapify Down: đưa phần tử mới xuống vị trí đúng
        heapifyDown(0);
        return maxStudent;
    }

    // --- Phương thức hỗ trợ Heap ---

    // Đưa phần tử lên (khi thêm vào)
    private void heapifyUp(int index) {
        int parentIndex = (index - 1) / 2;

        // So sánh theo 'score'. (score càng cao, ưu tiên càng lớn)
        while (index > 0 && heap.get(index).getScore() > heap.get(parentIndex).getScore()) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    // Đưa phần tử xuống (khi xóa gốc)
    private void heapifyDown(int index) {
        int largest = index;
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        // So sánh với con trái
        if (leftChild < heap.size() && heap.get(leftChild).getScore() > heap.get(largest).getScore()) {
            largest = leftChild;
        }

        // So sánh với con phải
        if (rightChild < heap.size() && heap.get(rightChild).getScore() > heap.get(largest).getScore()) {
            largest = rightChild;
        }

        // Nếu phần tử lớn nhất không phải là index hiện tại, đổi chỗ và tiếp tục
        if (largest != index) {
            swap(index, largest);
            heapifyDown(largest);
        }
    }

    private void swap(int i, int j) {
        Student temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}