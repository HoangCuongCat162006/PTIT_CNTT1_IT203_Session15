package Session15;

import java.util.LinkedList;
import java.util.Queue;

class EmergencyPatient2 {
    private String id;
    private String name;
    private int priority;

    public EmergencyPatient2(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    @Override
    public String toString() {
        String loai = (priority == 1) ? "Cấp cứu" : "Thường";
        return id + " - " + name + " (" + loai + ")";
    }
}

class EmergencyQueue2 {
    private Queue<EmergencyPatient2> capCuuQueue = new LinkedList<>();
    private Queue<EmergencyPatient2> thuongQueue = new LinkedList<>();

    public void addPatient(EmergencyPatient2 p) {
        if (p.getPriority() == 1) {
            capCuuQueue.add(p);
            System.out.println("Thêm (Cấp cứu): " + p);
        } else {
            thuongQueue.add(p);
            System.out.println("Thêm (Thường): " + p);
        }
    }

    public EmergencyPatient2 callNextPatient() {
        EmergencyPatient2 next;

        if (!capCuuQueue.isEmpty()) {
            next = capCuuQueue.poll();
        } else if (!thuongQueue.isEmpty()) {
            next = thuongQueue.poll();
        } else {
            System.out.println("Không còn bệnh nhân nào.");
            return null;
        }

        System.out.println("Gọi khám: " + next);
        return next;
    }

    public void displayQueue() {
        System.out.println(" Danh sách chờ khám theo ưu tiên");

        System.out.println("Hàng Cấp cứu (priority = 1):");
        if (capCuuQueue.isEmpty()) System.out.println("(Trống)");
        for (EmergencyPatient2 p : capCuuQueue) {
            System.out.println("- " + p);
        }

        System.out.println("Hàng Thường (priority = 2):");
        if (thuongQueue.isEmpty()) System.out.println("(Trống)");
        for (EmergencyPatient2 p : thuongQueue) {
            System.out.println("- " + p);
        }
    }
}

public class Bai4 {
    public static void main(String[] args) {
        EmergencyQueue2 hangDoi = new EmergencyQueue2();

        hangDoi.addPatient(new EmergencyPatient2("E01", "Lan", 2));
        hangDoi.addPatient(new EmergencyPatient2("E02", "Hùng", 1));
        hangDoi.addPatient(new EmergencyPatient2("E03", "Mai", 1));
        hangDoi.addPatient(new EmergencyPatient2("E04", "Nam", 2));

        hangDoi.displayQueue();

        System.out.println("\n=== Thứ tự được khám ===");
        hangDoi.callNextPatient();
        hangDoi.callNextPatient();
        hangDoi.callNextPatient();
        hangDoi.callNextPatient();
        hangDoi.callNextPatient();
    }
}
