package Session15;

import java.util.LinkedList;
import java.util.Queue;

class Patient {
    private String id;
    private String name;
    private int age;

    public Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + age + " tuổi)";
    }
}

class PatientQueue {
    private Queue<Patient> queue = new LinkedList<>();

    // Enqueue
    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println("Đã thêm vào hàng đợi: " + p);
    }

    // Dequeue
    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không còn bệnh nhân nào để gọi.");
            return null;
        }
        Patient next = queue.poll(); // lấy và xóa đầu queue
        System.out.println("Gọi khám: " + next);
        return next;
    }

    // Peek
    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi đang trống.");
            return null;
        }
        Patient next = queue.peek(); // xem đầu queue, không xóa
        System.out.println("Bệnh nhân tiếp theo: " + next);
        return next;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        System.out.println("=== Danh sách bệnh nhân còn chờ (đầu -> cuối) ===");
        if (queue.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (Patient p : queue) {
            System.out.println("- " + p);
        }
    }
}

public class Bai2 {
    public static void main(String[] args) {
        PatientQueue hangDoi = new PatientQueue();

        hangDoi.addPatient(new Patient("P01", "Lan", 25));
        hangDoi.addPatient(new Patient("P02", "Hùng", 30));
        hangDoi.addPatient(new Patient("P03", "Mai", 22));

        hangDoi.displayQueue();
        hangDoi.peekNextPatient();

        hangDoi.callNextPatient();
        hangDoi.displayQueue();

        hangDoi.callNextPatient();
        hangDoi.callNextPatient();
        hangDoi.callNextPatient();
    }
}