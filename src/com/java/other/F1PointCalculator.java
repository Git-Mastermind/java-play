package com.java.other;
import java.util.ArrayList;
import java.util.List;

public class F1PointCalculator {
    List<Integer> points = new ArrayList<>(List.of(25,18,15,12,10,8,6,4,2,1));
    public Integer pointCalculator(int position){
        if (position < 1 || position > 10) {
            return 0;
        }
        return points.get(position - 1);
    }
        

}