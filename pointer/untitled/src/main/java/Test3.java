public class Test3 {
    public static void main(String[] args) {
        /**
         * if (条件1) {
         *
         * }
         */

        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }

        int i = 0;
        while (i<10) {
            System.out.println(i++);
        }

        int j = 0;
        while (true) {
            System.out.println(j++);
            if (j==10) break;
        }

        boolean flag = true;
        while (flag) {
            System.out.println(j++);
            if (j==10) flag = false;
        }

    }
}
