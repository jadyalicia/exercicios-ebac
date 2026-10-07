public class ClimbStairs {

    public static int climbStairs(int n) {

        // Casos base
        if (n == 1) {
            return 1;
        }

        if (n == 2) {
            return 2;
        }

        // Chamada recursiva
        return climbStairs(n - 1) + climbStairs(n - 2);
    }

    public static void main(String[] args) {


        System.out.println("n = 2: " + climbStairs(2));
        System.out.println("n = 3: " + climbStairs(3));
        System.out.println("n = 4: " + climbStairs(4));


        System.out.println("n = 5: " + climbStairs(5));
        System.out.println("n = 6: " + climbStairs(6));
    }

}
