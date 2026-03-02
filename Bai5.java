package Session15;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

// ===== 1) Bệnh nhân (đổi tên Patient -> EmergencyPatient) =====
class EmergencyPatient {
    private String id;
    private String name;
    private int age;

    public EmergencyPatient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + age + " tuổi)";
    }
}

class TreatmentStep {
    private String description;
    private String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    public String getDescription() { return description; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return time + " - " + description;
    }
}

class EmergencyCase {
    private EmergencyPatient bn; // đổi kiểu Patient -> EmergencyPatient
    private Stack<TreatmentStep> steps = new Stack<>();

    public EmergencyCase(EmergencyPatient bn) {
        this.bn = bn;
    }

    public EmergencyPatient getPatient() {
        return bn;
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
        System.out.println("Thêm bước cho " + bn.getName() + ": " + step);
    }

    public TreatmentStep undoStep() {
        if (steps.isEmpty()) {
            System.out.println("Không có bước nào để Undo cho " + bn.getName());
            return null;
        }
        TreatmentStep undone = steps.pop();
        System.out.println("Undo bước gần nhất của " + bn.getName() + ": " + undone);
        return undone;
    }

    public void displaySteps() {
        System.out.println("=== Các bước xử lý của " + bn.getName() + " (mới nhất -> cũ nhất) ===");
        if (steps.isEmpty()) {
            System.out.println("(Chưa có bước nào)");
            return;
        }
        for (int i = steps.size() - 1; i >= 0; i--) {
            System.out.println("- " + steps.get(i));
        }
    }
}

class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases = new LinkedList<>();

    public void addCase(EmergencyCase c) {
        cases.add(c);
        System.out.println("Đã thêm ca cấp cứu vào hàng đợi: " + c.getPatient());
    }

    public EmergencyCase getNextCase() {
        if (cases.isEmpty()) {
            System.out.println("Không còn ca cấp cứu nào trong hàng đợi.");
            return null;
        }
        EmergencyCase next = cases.poll();
        System.out.println("Lấy ca tiếp theo để xử lý: " + next.getPatient());
        return next;
    }
}

public class Bai5 {
    public static void main(String[] args) {
        EmergencyCaseQueue hangDoi = new EmergencyCaseQueue();

        EmergencyCase ca1 = new EmergencyCase(new EmergencyPatient("P01", "Lan", 25));
        EmergencyCase ca2 = new EmergencyCase(new EmergencyPatient("P02", "Hùng", 30));

        hangDoi.addCase(ca1);
        hangDoi.addCase(ca2);

        EmergencyCase dangXuLy = hangDoi.getNextCase();
        if (dangXuLy != null) {
            dangXuLy.addStep(new TreatmentStep("Tiếp nhận", "08:00"));
            dangXuLy.addStep(new TreatmentStep("Chẩn đoán", "08:05"));
            dangXuLy.addStep(new TreatmentStep("Điều trị", "08:10"));

            dangXuLy.displaySteps();

            dangXuLy.undoStep();
            dangXuLy.displaySteps();
        }

        EmergencyCase dangXuLy2 = hangDoi.getNextCase();
        if (dangXuLy2 != null) {
            dangXuLy2.addStep(new TreatmentStep("Tiếp nhận", "08:20"));
            dangXuLy2.addStep(new TreatmentStep("Chẩn đoán", "08:25"));
            dangXuLy2.displaySteps();
        }

        hangDoi.getNextCase();
    }
}
