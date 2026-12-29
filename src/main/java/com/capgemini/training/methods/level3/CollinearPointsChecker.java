package com.capgemini.training.methods.level3;

/**
 * Checks whether three points are collinear using both slope and triangle area formulas.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class CollinearPointsChecker {
    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeBC = (y3 - y2) / (x3 - x2);
        double slopeAC = (y3 - y1) / (x3 - x1);
        return Math.abs(slopeAB - slopeBC) < 1e-9 && Math.abs(slopeBC - slopeAC) < 1e-9;
    }

    public static boolean areCollinearByArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return Math.abs(area) < 1e-9;
    }

    public static void main(String[] args) {
        // Sample points A(2,4), B(4,6), C(6,8)
        double x1 = 2, y1 = 4, x2 = 4, y2 = 6, x3 = 6, y3 = 8;

        System.out.println("Collinear by slope: " + areCollinearBySlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Collinear by area: " + areCollinearByArea(x1, y1, x2, y2, x3, y3));
    }
}
