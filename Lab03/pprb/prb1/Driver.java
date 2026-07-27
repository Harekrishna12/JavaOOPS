public class Driver {
    public static void main(String[] args) {
        Point[] points = {
            new Point(1, 2),
            new Point(3, 6),
            new Point(1, 2),
            new Point(5, 6),
            new Point(3, 4)
        };

        int distinctCount = 0;
        Point[] distinctPoints = new Point[points.length];

        for (Point current : points) {
            boolean seenBefore = false;
            for (int i = 0; i < distinctCount; i++) {
                if (distinctPoints[i].equals(current)) {
                    seenBefore = true;
                    break;
                }
            }

            if (!seenBefore) {
                distinctPoints[distinctCount++] = current;
            }
        }

        System.out.println("Distinct: " + distinctCount);
    }
}
