public class Numbers {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        for (int i = Math.min(a, b) + 1; i < Math.max(a, b); i++) {
            System.out.print(i + " ");
        }
    }
}
