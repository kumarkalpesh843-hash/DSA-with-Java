public class Question_04 {
        public static void main(String[] args) {
        int a = 5;
        System.out.println("Start: a = " + a);

        a++;
        System.out.println("After a++: a = " + a);   // 6

        ++a;
        System.out.println("After ++a: a = " + a);   // 7

        System.out.println("Final a = " + a);

        // Pre aur post ka farak
        int x = 5;
        int y = x++;   // pehle y ko value di, phir x badha
        System.out.println("x++ : x = " + x + ", y = " + y);   // x = 6, y = 5

        int p = 5;
        int q = ++p;   // pehle p badha, phir q ko value di
        System.out.println("++p : p = " + p + ", q = " + q);   // p = 6, q = 6

        // Decrement
        int b = 5;
        System.out.println("b-- returns " + (b--) + ", ab b = " + b);   // 5, b = 4
        System.out.println("--b returns " + (--b) + ", ab b = " + b);   // 3, b = 3
    }

}
