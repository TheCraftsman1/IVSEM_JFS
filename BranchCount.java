import java.util.*;

public class BranchCount {
    // to count the number of students in each branch using hashmaps
    HashMap<String, Integer> branchCount = new HashMap<>();
    String[] branches = { "ECE", "CSE", "IT", "DS", "AIML" };
    int[] counts = new int[branches.length];

    BranchCount(String branch) {
        addBranch(branch);

    }

    void addBranch(String branch) {
        for (int i = 0; i < branches.length; i++) {
            if (branches[i].equals(branch)) {
                counts[i]++;
                break;
            }
        }
    }

    void show() {
        for (int i = 0; i < branches.length; i++) {
            System.out.println(branches[i] + "_COUNT= " + counts[i]);
        }
    }

    public static void main(String[] args) {
        int n = 3;
        Scanner sc = new Scanner(System.in);
        BranchCount arr[];
        arr = new BranchCount[n];

        // Using hardcoded values as per the latest request
        arr[0] = new BranchCount("CSE");
        arr[1] = new BranchCount("ECE");
        arr[2] = new BranchCount("IT");

        for (int i = 0; i < n; i++) {
            arr[i].show();
        }
    }

}
