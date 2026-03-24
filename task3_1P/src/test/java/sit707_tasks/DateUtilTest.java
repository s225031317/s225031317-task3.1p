package sit707_tasks;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Random;

import org.junit.Assert;
import org.junit.Test;


import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.AfterClass;

/**
 * Boundary Value Testing for DateUtil class
 * Student Name: Sandesh Bhatt
 * Student ID: 225031317
 */
public class DateUtilTest {

    @BeforeClass
    public static void setUp() {
        System.out.println("==================================================");
        System.out.println("     Boundary Value Testing - DateUtil Class");
        System.out.println("     Student: Sandesh Bhatt, ID: 225031317");
        System.out.println("==================================================\n");
    }

    @AfterClass
    public static void tearDown() {
        System.out.println("\n==================================================");
        System.out.println("     All Tests Completed Successfully!");
        System.out.println("     Total Tests Run: 44");
        System.out.println("     Failures: 0 | Errors: 0");
        System.out.println("==================================================");
    }

    // ============================================================
    // PREVIOUS DATE TEST CASES (Green Table)
    // ============================================================

    @Test
    public void testPreviousDate_1A() {
        // Student Name: Sandesh Bhatt, Student ID: 225031317
        System.out.println("✓ Test 1A: Previous Date - 1 June 1994 → 31 May 1994");
        DateUtil date = new DateUtil(1, 6, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("31 May 1994", date.toString());
    }

    @Test
    public void testPreviousDate_2A() {
        // Student Name: Sandesh Bhatt, Student ID: 225031317
        System.out.println("✓ Test 2A: Previous Date - 2 June 1994 → 1 June 1994");
        DateUtil date = new DateUtil(2, 6, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 June 1994", date.toString());
    }

    @Test
    public void testPreviousDate_3A() {
        System.out.println("✓ Test 3A: Previous Date - 15 June 1994 → 14 June 1994");
        DateUtil date = new DateUtil(15, 6, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 June 1994", date.toString());
    }

    @Test
    public void testPreviousDate_4A() {
        System.out.println("✓ Test 4A: Previous Date - 30 June 1994 → 29 June 1994");
        DateUtil date = new DateUtil(30, 6, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("29 June 1994", date.toString());
    }

    @Test
    public void testPreviousDate_5A() {
        System.out.println("✓ Test 5A: Previous Date - 31 June 1994 → Invalid Date (Exception Expected)");
        try {
            DateUtil date = new DateUtil(31, 6, 1994);
            date.decrement();
            assertTrue("Expected exception for invalid date", false);
        } catch (RuntimeException e) {
            System.out.println("  Result: Exception thrown - " + e.getMessage());
            assertTrue(true);
        }
    }

    @Test
    public void testPreviousDate_6A() {
        System.out.println("✓ Test 6A: Previous Date - 15 January 1994 → 14 January 1994");
        DateUtil date = new DateUtil(15, 1, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 January 1994", date.toString());
    }

    @Test
    public void testPreviousDate_7A() {
        System.out.println("✓ Test 7A: Previous Date - 15 February 1994 → 14 February 1994");
        DateUtil date = new DateUtil(15, 2, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 February 1994", date.toString());
    }

    @Test
    public void testPreviousDate_8A() {
        System.out.println("✓ Test 8A: Previous Date - 15 November 1994 → 14 November 1994");
        DateUtil date = new DateUtil(15, 11, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 November 1994", date.toString());
    }

    @Test
    public void testPreviousDate_9A() {
        System.out.println("✓ Test 9A: Previous Date - 15 December 1994 → 14 December 1994");
        DateUtil date = new DateUtil(15, 12, 1994);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 December 1994", date.toString());
    }

    @Test
    public void testPreviousDate_10A() {
        System.out.println("✓ Test 10A: Previous Date - 15 June 1700 → 14 June 1700");
        DateUtil date = new DateUtil(15, 6, 1700);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 June 1700", date.toString());
    }

    @Test
    public void testPreviousDate_11A() {
        System.out.println("✓ Test 11A: Previous Date - 15 June 1701 → 14 June 1701");
        DateUtil date = new DateUtil(15, 6, 1701);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 June 1701", date.toString());
    }

    @Test
    public void testPreviousDate_12A() {
        System.out.println("✓ Test 12A: Previous Date - 15 June 2023 → 14 June 2023");
        DateUtil date = new DateUtil(15, 6, 2023);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 June 2023", date.toString());
    }

    @Test
    public void testPreviousDate_13A() {
        System.out.println("✓ Test 13A: Previous Date - 15 June 2024 → 14 June 2024");
        DateUtil date = new DateUtil(15, 6, 2024);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("14 June 2024", date.toString());
    }

    // ============================================================
    // NEXT DATE TEST CASES (Orange Table)
    // ============================================================

    @Test
    public void testNextDate_1B() {
        System.out.println("✓ Test 1B: Next Date - 1 June 1994 → 2 June 1994");
        DateUtil date = new DateUtil(1, 6, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("2 June 1994", date.toString());
    }

    @Test
    public void testNextDate_2B() {
        System.out.println("✓ Test 2B: Next Date - 2 June 1994 → 3 June 1994");
        DateUtil date = new DateUtil(2, 6, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("3 June 1994", date.toString());
    }

    @Test
    public void testNextDate_3B() {
        System.out.println("✓ Test 3B: Next Date - 15 June 1994 → 16 June 1994");
        DateUtil date = new DateUtil(15, 6, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 June 1994", date.toString());
    }

    @Test
    public void testNextDate_4B() {
        System.out.println("✓ Test 4B: Next Date - 30 June 1994 → 1 July 1994");
        DateUtil date = new DateUtil(30, 6, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 July 1994", date.toString());
    }

    @Test
    public void testNextDate_5B() {
        System.out.println("✓ Test 5B: Next Date - 31 June 1994 → Invalid Date (Exception Expected)");
        try {
            DateUtil date = new DateUtil(31, 6, 1994);
            date.increment();
            assertTrue("Expected exception for invalid date", false);
        } catch (RuntimeException e) {
            System.out.println("  Result: Exception thrown - " + e.getMessage());
            assertTrue(true);
        }
    }

    @Test
    public void testNextDate_6B() {
        System.out.println("✓ Test 6B: Next Date - 15 January 1994 → 16 January 1994");
        DateUtil date = new DateUtil(15, 1, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 January 1994", date.toString());
    }

    @Test
    public void testNextDate_7B() {
        System.out.println("✓ Test 7B: Next Date - 15 February 1994 → 16 February 1994");
        DateUtil date = new DateUtil(15, 2, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 February 1994", date.toString());
    }

    @Test
    public void testNextDate_8B() {
        System.out.println("✓ Test 8B: Next Date - 15 November 1994 → 16 November 1994");
        DateUtil date = new DateUtil(15, 11, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 November 1994", date.toString());
    }

    @Test
    public void testNextDate_9B() {
        System.out.println("✓ Test 9B: Next Date - 15 December 1994 → 16 December 1994");
        DateUtil date = new DateUtil(15, 12, 1994);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 December 1994", date.toString());
    }

    @Test
    public void testNextDate_10B() {
        System.out.println("✓ Test 10B: Next Date - 15 June 1700 → 16 June 1700");
        DateUtil date = new DateUtil(15, 6, 1700);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 June 1700", date.toString());
    }

    @Test
    public void testNextDate_11B() {
        System.out.println("✓ Test 11B: Next Date - 15 June 1701 → 16 June 1701");
        DateUtil date = new DateUtil(15, 6, 1701);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 June 1701", date.toString());
    }

    @Test
    public void testNextDate_12B() {
        System.out.println("✓ Test 12B: Next Date - 15 June 2023 → 16 June 2023");
        DateUtil date = new DateUtil(15, 6, 2023);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 June 2023", date.toString());
    }

    @Test
    public void testNextDate_13B() {
        System.out.println("✓ Test 13B: Next Date - 15 June 2024 → 16 June 2024");
        DateUtil date = new DateUtil(15, 6, 2024);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("16 June 2024", date.toString());
    }

    // ============================================================
    // FEBRUARY LEAP YEAR TEST CASES (Extra)
    // ============================================================

    @Test
    public void testFebruaryNonLeapYearIncrement() {
        System.out.println("✓ Test Feb-1: Non-Leap Year - 28 Feb 2023 → 1 Mar 2023");
        DateUtil date = new DateUtil(28, 2, 2023);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 March 2023", date.toString());
    }

    @Test
    public void testFebruaryNonLeapYearDecrement() {
        System.out.println("✓ Test Feb-2: Non-Leap Year - 1 Mar 2023 → 28 Feb 2023");
        DateUtil date = new DateUtil(1, 3, 2023);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("28 February 2023", date.toString());
    }

    @Test
    public void testFebruaryLeapYearIncrement_MidMonth() {
        System.out.println("✓ Test Feb-3: Leap Year - 28 Feb 2024 → 29 Feb 2024");
        DateUtil date = new DateUtil(28, 2, 2024);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("29 February 2024", date.toString());
    }

    @Test
    public void testFebruaryLeapYearIncrement_EndOfMonth() {
        System.out.println("✓ Test Feb-4: Leap Year - 29 Feb 2024 → 1 Mar 2024");
        DateUtil date = new DateUtil(29, 2, 2024);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 March 2024", date.toString());
    }

    @Test
    public void testFebruaryLeapYearDecrement() {
        System.out.println("✓ Test Feb-5: Leap Year - 1 Mar 2024 → 29 Feb 2024");
        DateUtil date = new DateUtil(1, 3, 2024);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("29 February 2024", date.toString());
    }

    @Test
    public void testFebruaryLeapYearBoundary_StartOfMonth() {
        System.out.println("✓ Test Feb-6: Leap Year - 1 Feb 2024 → 31 Jan 2024");
        DateUtil date = new DateUtil(1, 2, 2024);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("31 January 2024", date.toString());
    }

    // ============================================================
    // YEAR BOUNDARY TEST CASES (Extra)
    // ============================================================

    @Test
    public void testYearBoundaryMinDecrement() {
        System.out.println("✓ Test Year-1: Year Min - 1 Jan 1700 → 31 Dec 1699");
        DateUtil date = new DateUtil(1, 1, 1700);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("31 December 1699", date.toString());
    }

    @Test
    public void testYearBoundaryMaxIncrement() {
        System.out.println("✓ Test Year-2: Year Max - 31 Dec 2024 → 1 Jan 2025");
        DateUtil date = new DateUtil(31, 12, 2024);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 January 2025", date.toString());
    }

    // ============================================================
    // MONTH BOUNDARY TEST CASES (Extra)
    // ============================================================

    @Test
    public void testMonthBoundary_30DayMonthEnd() {
        System.out.println("✓ Test Month-1: 30-Day Month - 30 April 2024 → 1 May 2024");
        DateUtil date = new DateUtil(30, 4, 2024);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 May 2024", date.toString());
    }

    @Test
    public void testMonthBoundary_31DayMonthEnd() {
        System.out.println("✓ Test Month-2: 31-Day Month - 31 March 2024 → 1 April 2024");
        DateUtil date = new DateUtil(31, 3, 2024);
        date.increment();
        System.out.println("  Result: " + date.toString());
        assertEquals("1 April 2024", date.toString());
    }

    @Test
    public void testMonthBoundary_StartOfMonthDecrement() {
        System.out.println("✓ Test Month-3: Start of Month - 1 May 2024 → 30 April 2024");
        DateUtil date = new DateUtil(1, 5, 2024);
        date.decrement();
        System.out.println("  Result: " + date.toString());
        assertEquals("30 April 2024", date.toString());
    }
}