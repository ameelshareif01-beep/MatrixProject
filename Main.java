public class Main {
    public static void main(String[] args) {
        // Create two matrices with random values
        Matrix m1 = new Matrix(2, 3);
        Matrix m2 = new Matrix(2, 3);
        m1.populateRandom();
        m2.populateRandom();

        System.out.println("Matrix 1:");
        System.out.println(m1);

        System.out.println("Matrix 2:");
        System.out.println(m2);

        // Demonstrate addition
        try {
            Matrix sum = m1.add(m2);
            System.out.println("Sum of Matrix 1 and Matrix 2:");
            System.out.println(sum);
        } catch (IllegalArgumentException e) {
            System.out.println("Addition Error: " + e.getMessage());
        }

        // Demonstrate multiplication
        Matrix m3 = new Matrix(3, 2);
        m3.populateRandom();
        System.out.println("Matrix 3:");
        System.out.println(m3);

        try {
            Matrix product = m1.multiply(m3);
            System.out.println("Product of Matrix 1 and Matrix 3:");
            System.out.println(product);
        } catch (IllegalArgumentException e) {
            System.out.println("Multiplication Error: " + e.getMessage());
        }

        // Trigger error handling
        try {
            m1.add(m3); // invalid dimensions
        } catch (IllegalArgumentException e) {
            System.out.println("Intentional Error (Add m1 + m3): " + e.getMessage());
        }
    }
}
