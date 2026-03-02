package Session15;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Patient {
    private String id;
    private String name;
    private int age;
    private String gender;

    public Patient(String id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + age + ", " + gender + ")";
    }
}

class PatientWaitingQueue {
    private Queue<Patient> waitingQueue = new LinkedList<>();
    private int totalPatients = 0;

    public void addPatient(Patient bn) {
        waitingQueue.add(bn);
        totalPatients++;
        System.out.println("Đã thêm vào chờ khám: " + bn);
    }

    public Patient callNext() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Không còn bệnh nhân chờ.");
            return null;
        }
        totalPatients--;
        Patient next = waitingQueue.poll();
        System.out.println("Gọi khám: " + next);
        return next;
    }

    public Patient peekNext() {
        if (waitingQueue.isEmpty()) return null;
        return waitingQueue.peek();
    }

    public int getTotalPatients() {
        return totalPatients;
    }

    public void display() {
        System.out.println("=== Danh sách chờ khám (FIFO) ===");
        if (waitingQueue.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (Patient bn : waitingQueue) System.out.println("- " + bn);
    }
}

class EditAction {
    private String description;
    private String editedBy;
    private String editTime;

    public EditAction(String description, String editedBy, String editTime) {
        this.description = description;
        this.editedBy = editedBy;
        this.editTime = editTime;
    }

    public String getDescription() { return description; }
    public String getEditedBy() { return editedBy; }
    public String getEditTime() { return editTime; }

    @Override
    public String toString() {
        return editTime + " - " + editedBy + " - " + description;
    }
}

class MedicalRecordHistory {
    private Stack<EditAction> editStack = new Stack<>();
    private String recordId;

    public MedicalRecordHistory(String recordId) {
        this.recordId = recordId;
    }

    public void addEdit(EditAction action) {
        editStack.push(action);
        System.out.println("[" + recordId + "] Thêm chỉnh sửa: " + action);
    }

    public EditAction undoEdit() {
        if (editStack.isEmpty()) {
            System.out.println("[" + recordId + "] Không có chỉnh sửa để undo.");
            return null;
        }
        EditAction undone = editStack.pop();
        System.out.println("[" + recordId + "] Undo: " + undone);
        return undone;
    }

    public EditAction latestEdit() {
        if (editStack.isEmpty()) return null;
        return editStack.peek();
    }

    public void displayHistory() {
        System.out.println("=== Lịch sử chỉnh sửa (mới nhất -> cũ nhất) [" + recordId + "] ===");
        if (editStack.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (int i = editStack.size() - 1; i >= 0; i--) {
            System.out.println("- " + editStack.get(i));
        }
    }
}

class Ticket {
    private int ticketNumber;
    private String issuedTime;

    public Ticket(int ticketNumber, String issuedTime) {
        this.ticketNumber = ticketNumber;
        this.issuedTime = issuedTime;
    }

    public int getTicketNumber() { return ticketNumber; }
    public String getIssuedTime() { return issuedTime; }

    @Override
    public String toString() {
        return "Số " + ticketNumber + " (" + issuedTime + ")";
    }
}

class TicketSystem {
    private Queue<Ticket> ticketQueue = new LinkedList<>();
    private int currentNumber = 0;

    public Ticket issueTicket(String time) {
        currentNumber++;
        Ticket t = new Ticket(currentNumber, time);
        ticketQueue.add(t);
        System.out.println("Phát số: " + t);
        return t;
    }

    public Ticket callNextTicket() {
        if (ticketQueue.isEmpty()) {
            System.out.println("Không còn số để gọi.");
            return null;
        }
        Ticket next = ticketQueue.poll();
        System.out.println("Gọi số: " + next);
        return next;
    }

    public void displayQueue() {
        System.out.println("=== Hàng đợi số khám (FIFO) ===");
        if (ticketQueue.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (Ticket t : ticketQueue) System.out.println("- " + t);
    }
}

class InputAction {
    private String fieldName;
    private String oldValue;
    private String newValue;
    private String actionTime;

    public InputAction(String fieldName, String oldValue, String newValue, String actionTime) {
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.actionTime = actionTime;
    }

    public String getFieldName() { return fieldName; }
    public String getOldValue() { return oldValue; }
    public String getNewValue() { return newValue; }
    public String getActionTime() { return actionTime; }

    @Override
    public String toString() {
        return actionTime + " - " + fieldName + ": \"" + oldValue + "\" -> \"" + newValue + "\"";
    }
}

class UndoManager {
    private Stack<InputAction> undoStack = new Stack<>();
    private int maxUndoSteps;

    public UndoManager(int maxUndoSteps) {
        this.maxUndoSteps = maxUndoSteps;
    }

    public void addAction(InputAction a) {
        if (undoStack.size() >= maxUndoSteps) {
            undoStack.remove(0);
        }
        undoStack.push(a);
        System.out.println("Ghi thao tác: " + a);
    }

    public InputAction undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Không có thao tác để undo.");
            return null;
        }
        InputAction undone = undoStack.pop();
        System.out.println("Undo thao tác: " + undone);
        return undone;
    }

    public void display() {
        System.out.println(" Undo Stack ");
        if (undoStack.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (int i = undoStack.size() - 1; i >= 0; i--) {
            System.out.println("- " + undoStack.get(i));
        }
    }
}

public class Bai6 {
    public static void main(String[] args) {
        PatientWaitingQueue wq = new PatientWaitingQueue();
        wq.addPatient(new Patient("BN01", "Lan", 25, "Nữ"));
        wq.addPatient(new Patient("BN02", "Hùng", 30, "Nam"));
        wq.display();
        wq.callNext();

        MedicalRecordHistory mr = new MedicalRecordHistory("HS001");
        mr.addEdit(new EditAction("Sửa chẩn đoán", "BS A", "09:00"));
        mr.addEdit(new EditAction("Thêm thuốc", "BS A", "09:05"));
        mr.displayHistory();
        mr.undoEdit();

        TicketSystem ts = new TicketSystem();
        ts.issueTicket("10:00");
        ts.issueTicket("10:01");
        ts.displayQueue();
        ts.callNextTicket();

        UndoManager um = new UndoManager(3);
        um.addAction(new InputAction("phone", "0123", "0999", "11:00"));
        um.addAction(new InputAction("address", "HN", "HCM", "11:02"));
        um.display();
        um.undo();
    }
}
