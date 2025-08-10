package recursion;

public class OneToTen {
    static void printNum(int num, int i) {
        if (i <= num) {
            System.out.println(i);
            printNum(num, i + 1);
        }
    }

    public static void main(String[] args) {
        int num = 10;
        printNum(num, 0);
    }
}
