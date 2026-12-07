package ua.edu.kibit;

public class ClimbingStairs {
    static void main() {
        ClimbingStairs climbingStairs = new ClimbingStairs();
        climbingStairs.climbStairs(0);
    }

    public int climbStairs(int inputNumber) {
        if (inputNumber < 1 || inputNumber > 45) {
            return -1;
        }
        int prev = 1, curr = 1;
        for (int i = 2; i <= inputNumber; i++) {
            int temp = curr;
            curr = prev + curr;
            prev = temp;
        }
        return curr;
    }
}
