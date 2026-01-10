import java.util.*;
public class Leetcode_853 {
    public static void main(String[] args) {
        int target = 12;
        int[] position = {10, 8, 0, 5, 3};
        int[] speeds = {2, 4, 1, 1, 3};
        int n = position.length;
        double[][] cars = new double[n][2];

        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speeds[i];
        }
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));
        int fleets = 0;
        double lastTime = 0.0;
        
        for(double[] car:cars){
            if(car[1]>lastTime){
                fleets++;
                lastTime=car[1];
            }
        }


    }
