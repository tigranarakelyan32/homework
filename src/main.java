public class Task292 {
    public static void main(String[] args) {
        int[] array = {35, 49, 86, 91, 7};

        for (int number : array) {
            if (number % 7 == 0) {
                System.out.println(number);
            }
        }
    }
}

public class Task293 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        if (a < b) {
            for (int i = a + 1; i < b; i++) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("a < b");
        }
    }
}

public class Task294 {
    public static void main(String[] args) {
        int[] array = {12, 45, 44, 77, 85, 9, 7, 6, 4};

        for (int i = 0; i < array.length; i++) {
            if (i % 2 != 0) {
                System.out.println(array[i]);
            }
        }
    }
}

public class Task295 {
    public static void main(String[] args) {
        int[] array = {25, 55, 87, 88, 66, 32, 12, 24, 11};

        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) {
                System.out.println(array[i]);
            }
        }
    }
}

public class Task296 {
    public static void main(String[] args) {
        int[] array = {5, 8, 11, 14, 17, 20, 23, 26};
        int k = 2;

        for (int number : array) {
            if (number % k == 2) {
                System.out.println(number);
            }
        }
    }
}
public class Task297 {
    public static void main(String[] args) {
        int[] array = {5, -12, 8, -20, 3, 0, 15};
        int k = 10;

        for (int i = 0; i < array.length; i++) {
            if (array[i]) > k) {
                System.out.println(array[i]);
            }
        }
    }
}
public class Task298 {
    public static void main(String[] args) {
        int[] array = {5, -12, 8, -21, 4, 0, 15, 22};
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                System.out.println(array[i]);
            }
        }
    }
}
public class Task299 {
    public static void main(String[] args) {
        int[] array = {5, -12, 8, -21, 4, 0, 15, 22};
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 != 0) {
                System.out.println(array[i]);
            }
        }
    }
}
public class Task300 {
    public static void main(String[] args) {
        int[] array = {2, 5, -3, 10, -7, 1, 4};
        int k = 30;
        for (int i = 0; i < array.length; i++) {
            if (array[i] * array[i] < k) {
                System.out.println(array[i]);
            }
        }
    }
}
public class Task301 {
    public static void main(String[] args) {
        int k = 5;
        for (int i = 10; i <= 99; i++) {
            if (i % k == 0) {
                System.out.println(i);
            }
        }
    }
}
public class Task302 {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {
            if (i % 5 == 2) {
                System.out.println(i);
            }
        }
    }
}
public class Task303 {
    public static void main(String[] args) {
        int[] array = {12, 52, 65, 84, 79, 65, 23, 32, 22};
        int n = 5;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % n == 0)
                System.out.println(array[i]);
        }
    }
}
public class Task304 {
    public static void main(String[] args) {
        int[] array = {3, 5, 7, 8, 10, 12, 15};
        int n = 10;
        for (int i = 0; i < array.length; i++) {
            if (n % array[i] == 2) {
                System.out.println(array[i]);
            }
        }
    }
}
public class Task305 {
    public static void main(String[] args) {
        for (int i = 1000; i <= 9999; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i);
            }
        }
    }
}
public class Task306{
    public static void main(String[] args) {
        for (int i = 10; i <= 99; i++) {
            int tens = i / 10;
            int ones = i % 10;
            int sum = tens + ones;
            if (sum > 5) {
                System.out.println(i);
            }
        }
    }
}
public class Task307 {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {
            int hundreds = i / 100;
            int tens = (i / 10) % 10;
            int ones = i % 10;
            int sum = hundreds + tens + ones;
            if (sum == 9) {
                System.out.println(i);
            }
        }
    }
}
public class Task308 {
    public static void main(String[] args) {
        int k = 7;
        for (int i = 10; i <= 99; i++) {
            if (i % k == 0) {
                System.out.println(i);
            }
        }
        for (int i = 100; i <= 999; i++) {
            if (i % k == 0) {
                System.out.println(i);
            }
        }
    }
}
public class Task309 {
    public static void main(String[] args) {
        for (int i = 10; i <= 99; i++) {
            if (i % 2 != 0 && i % 3 != 0) {
                System.out.println(i);
            }
        }
    }
}
public class Task310 {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {
            int tens = (i / 10) % 10;
            int ones = i % 10;
            if (tens == ones) {
                System.out.println(i);
            }
        }
    }
}







