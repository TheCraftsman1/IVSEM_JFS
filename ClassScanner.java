import java.util.Scanner;

public class ClassScanner {
    String name;
    int roll_no;
    String Branch;
    static int ECE_COUNT;
    static int CSE_COUNT;
    static int IT_COUNT;
    static int DS_COUNT;
    static int AIML_COUNT;
    static int arr1[] = new int[arr.length()];
    static String arr[] = { "ECE", "CSE", "IT", "DS", "AIML" };

    ClassScanner(String n, int roll_no, String Branch) {
        this.name = n;
        this.roll_no = roll_no;
        this.Branch = Branch;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(Branch)) {
                arr1[i]++;
                break;
            }
        }

        show();
        // if (Branch.equals("ECE")) {
        // ECE_COUNT++;
        // } else if (Branch.equals("CSE")) {
        // CSE_COUNT++;
        // } else if (Branch.equals("IT")) {
        // IT_COUNT++;
        // } else if (Branch.equals("DS")) {
        // DS_COUNT++;
        // } else if (Branch.equals("AIML")) {
        // AIML_COUNT++;
        // }
    }

    void show() {
        System.out.println("ECE_COUNT= " + ECE_COUNT);
        System.out.println("CSE_COUNT= " + CSE_COUNT);
        System.out.println("IT_COUNT= " + IT_COUNT);
        System.out.println("DS_COUNT= " + DS_COUNT);
        System.out.println("AIML_COUNT= " + AIML_COUNT);
        
        }

    public static void main(String[] args) {
        int n = 3;
        Scanner sc = new Scanner(System.in);
        ClassScanner arr[];
        arr = new ClassScanner[n];
        arr[0] = new ClassScanner("Vishnu", 1, "CSE");
        arr[1] = new ClassScanner("Vishnu", 2, "ECE");
        arr[2] = new ClassScanner("Vishnu", 3, "IT");

        for (int i = 0; i < n; i++) {
            arr[i].show();
        }
    }
}