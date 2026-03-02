package Session15;

import java.util.Stack;

class MedicationProcessChecker {
    private Stack<String> stack = new Stack<>();

    public boolean checkProcess(String[] actions) {
        for (int i = 0; i < actions.length; i++) {
            String act = actions[i];

            if (act.equals("PUSH")) {
                stack.push("MED");
            } else if (act.equals("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("Không hợp lệ: POP tại bước " + (i + 1) + " khi Stack đang rỗng.");
                    return false;
                }
                stack.pop();
            } else {
                System.out.println("Không hợp lệ: thao tác không đúng tại bước " + (i + 1) + ": " + act);
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Không hợp lệ: kết thúc ca trực nhưng còn " + stack.size()
                    + " lần phát thuốc chưa hoàn tất (Stack chưa rỗng).");
            return false;
        }

        System.out.println("Hợp lệ: quy trình đúng, không POP khi rỗng và kết thúc Stack rỗng.");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}

public class Bai3 {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] ca1 = {"PUSH", "PUSH", "POP", "POP"};
        checker.checkProcess(ca1);

        checker.reset();

        String[] ca2 = {"POP", "PUSH"};
        checker.checkProcess(ca2);

        checker.reset();

        String[] ca3 = {"PUSH", "PUSH", "POP"};
        checker.checkProcess(ca3);
    }
}