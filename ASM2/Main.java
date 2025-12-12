public class Main {
    public static void main(String[] args) {
        // Khởi tạo hàng đợi ưu tiên
        StudentPriorityQueue rankingSystem = new StudentPriorityQueue();

        // 1. Thêm dữ liệu sinh viên (Insert)
        System.out.println("--- 1. Thêm sinh viên vào hệ thống xếp hạng ---");
        rankingSystem.insert(new Student("An", 85));
        rankingSystem.insert(new Student("Binh", 92));
        rankingSystem.insert(new Student("Chau", 78));
        rankingSystem.insert(new Student("Dung", 95));
        rankingSystem.insert(new Student("Em", 88));
        System.out.println("Đã thêm 5 sinh viên.");

        // 2. Minh họa chức năng xếp hạng (Extract Max)
        System.out.println("\n--- 2. Xếp hạng sinh viên theo điểm (Điểm cao nhất được lấy ra trước) ---");
        int rank = 1;
        while (!rankingSystem.isEmpty()) {
            Student topStudent = rankingSystem.extractMax();
            // In ra kết quả
            System.out.println("Hạng " + rank + ": " + topStudent);
            rank++;
        }

        // 3. Minh họa Xử lý Lỗi (Error Handling - P5)
        System.out.println("\n--- 3. Kiểm thử Xử lý Lỗi: Lấy sinh viên khi hàng đợi rỗng ---");
        try {
            rankingSystem.extractMax(); // Thao tác này sẽ thất bại vì hàng đợi đã rỗng
        } catch (IllegalStateException e) {
            System.err.println("Lỗi đã được xử lý: " + e.getMessage());
        }
    }
}