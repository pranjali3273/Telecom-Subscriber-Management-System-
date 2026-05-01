package util;

import model.Address;

public class DistanceUtil {

    public static double calculate(Address a, double[] t) {
        return Math.sqrt(Math.pow(a.getX() - t[0], 2) +
                         Math.pow(a.getY() - t[1], 2));
    }
}