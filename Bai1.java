package Session15;

import java.util.Stack;

class EditAction {
    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    @Override
    public String toString() {
        return time + " - " + description;
    }
}

class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã thêm: " + action);
    }

    public EditAction undoEdit() {
        if (history.isEmpty()) {
            System.out.println("Không có gì để Undo.");
            return null;
        }
        EditAction undone = history.pop();
        System.out.println("Đã Undo: " + undone);
        return undone;
    }

    public EditAction getLatestEdit() {
        if (history.isEmpty()) {
            System.out.println("Chưa có chỉnh sửa nào.");
            return null;
        }
        EditAction latest = history.peek();
        System.out.println("Chỉnh sửa gần nhất: " + latest);
        return latest;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        System.out.println(" Lịch sử chỉnh sửa :");
        if (history.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println("- " + history.get(i));
        }
    }
}

class Main {
    public static void main(String[] args) {
        MedicalRecordHistory hs = new MedicalRecordHistory();

        hs.addEdit(new EditAction("Sửa chẩn đoán: Cúm A", "08:00"));
        hs.addEdit(new EditAction("Thêm thuốc: Paracetamol", "08:10"));
        hs.addEdit(new EditAction("Cập nhật liều lượng: 2 viên/ngày", "08:20"));

        hs.displayHistory();
        hs.getLatestEdit();

        hs.undoEdit();
        hs.displayHistory();
    }
}