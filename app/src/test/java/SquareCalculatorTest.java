
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import atestforexam10.Point;
import atestforexam10.SquareCalculator;

@DisplayName("Square Geometry Tests")
class SquareCalculatorTest {

    SquareCalculator calculator = new SquareCalculator();

    @Test
    @Tag("Geometry")
    @DisplayName("Calculate Perimeter with Standard Coordinates")
    void testStandardSquare() {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(0, 5);

        double perimeter = calculator.calculatePerimeter(p1, p2);

        assertEquals(20.0, perimeter, "Perimeter of 5x5 square should be 20");
    }

    @Test
    @Tag("NegativeTest")
    @DisplayName("Should Throw Exception for Same Points")
    void testInvalidPoints() {
        Point p1 = new Point(1, 1);
        Point p2 = new Point(1, 1);

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculatePerimeter(p1, p2);
        });
    }

    @Test
    @DisplayName("Check Perimeter with Diagonal-like Points")
    void testDiagonalPoints() {
        Point p1 = new Point(1, 1);
        Point p2 = new Point(4, 5);

        double result = calculator.calculatePerimeter(p1, p2);

        assertAll("Geometry Checks",
            () -> assertEquals(20.0, result),
            () -> assertTrue(result > 0)
        );
    }
}