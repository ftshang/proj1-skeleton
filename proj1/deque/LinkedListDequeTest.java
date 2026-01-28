package deque;

import org.junit.Test;
import static org.junit.Assert.*;


/** Performs some basic linked list tests. */
public class LinkedListDequeTest {

    @Test
    /** Adds a few things to the list, checking isEmpty() and size() are correct,
     * finally printing the results.
     *
     * && is the "and" operation. */
    public void addIsEmptySizeTest() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<String> lld1 = new LinkedListDeque<String>();
//
//		assertTrue("A newly initialized LLDeque should be empty", lld1.isEmpty());
//		lld1.addFirst("front");
//
//		// The && operator is the same as "and" in Python.
//		// It's a binary operator that returns true if both arguments true, and false otherwise.
//        assertEquals(1, lld1.size());
//        assertFalse("lld1 should now contain 1 item", lld1.isEmpty());
//		lld1.addLast("middle");
//		assertEquals(2, lld1.size());
//
//		lld1.addLast("back");
//		assertEquals(3, lld1.size());
//
//		System.out.println("Printing out deque: ");
//		lld1.printDeque();
    }

    @Test
    /** Adds an item, then removes an item, and ensures that dll is empty afterwards. */
    public void addRemoveTest() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> lld1 = new LinkedListDeque<Integer>();
//		// should be empty
//		assertTrue("lld1 should be empty upon initialization", lld1.isEmpty());
//
//		lld1.addFirst(10);
//		// should not be empty
//		assertFalse("lld1 should contain 1 item", lld1.isEmpty());
//
//		lld1.removeFirst();
//		// should be empty
//		assertTrue("lld1 should be empty after removal", lld1.isEmpty());
    }

    @Test
    /** Tests removing from an empty deque */
    public void removeEmptyTest() {

        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> lld1 = new LinkedListDeque<>();
//        lld1.addFirst(3);
//
//        lld1.removeLast();
//        lld1.removeFirst();
//        lld1.removeLast();
//        lld1.removeFirst();
//
//        int size = lld1.size();
//        String errorMsg = "  Bad size returned when removing from empty deque.\n";
//        errorMsg += "  student size() returned " + size + "\n";
//        errorMsg += "  actual size() returned 0\n";
//
//        assertEquals(errorMsg, 0, size);
    }

    @Test
    /* Check if you can create LinkedListDeques with different parameterized types*/
    public void multipleParamTest() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<String>  lld1 = new LinkedListDeque<String>();
//        LinkedListDeque<Double>  lld2 = new LinkedListDeque<Double>();
//        LinkedListDeque<Boolean> lld3 = new LinkedListDeque<Boolean>();
//
//        lld1.addFirst("string");
//        lld2.addFirst(3.14159);
//        lld3.addFirst(true);
//
//        assertFalse(lld1.equals(lld2));
//        assertFalse(lld2.equals(lld1));
//        assertFalse(lld3.equals(lld2));
//        assertFalse(lld3.equals(lld1));
//
//        String s = lld1.removeFirst();
//        double d = lld2.removeFirst();
//        boolean b = lld3.removeFirst();
//
//        assertTrue(lld1.equals(lld2));
//        assertTrue(lld1.equals(lld3));
//        assertTrue(lld3.equals(lld2));
//        assertTrue(lld2.equals(lld3));
    }

    @Test
    /* check if null is return when removing from an empty LinkedListDeque. */
    public void emptyNullReturnTest() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> lld1 = new LinkedListDeque<Integer>();
//
//        boolean passed1 = false;
//        boolean passed2 = false;
//        assertEquals("Should return null when removeFirst is called on an empty Deque,", null, lld1.removeFirst());
//        assertEquals("Should return null when removeLast is called on an empty Deque,", null, lld1.removeLast());
    }

    @Test
    /* Add large number of elements to deque; check if order is correct. */
    public void bigLLDequeTest() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> lld1 = new LinkedListDeque<Integer>();
//        for (int i = 0; i < 1000000; i++) {
//            lld1.addLast(i);
//        }
//
//        for (double i = 0; i < 500000; i++) {
//            assertEquals("Should have the same value", i, (double) lld1.removeFirst(), 0.0);
//        }
//
//        for (double i = 999999; i > 500000; i--) {
//            assertEquals("Should have the same value", i, (double) lld1.removeLast(), 0.0);
//        }
    }

    @Test
    public void testAddFirstMethod() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> ll = new LinkedListDeque<>();
//        ll.addFirst(35);
//        int result = ll.get(0);
//        assertEquals("Value at the front should be 35 but got " + result,35, result);
//        ll.addFirst(25);
//        result = ll.get(0);
//        assertEquals("Value at front should be 25 but got " + result, 25, result);
    }

    @Test
    public void testEqualsMethod() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<String> hello1 = new LinkedListDeque<>();
//        hello1.addFirst("hello");
//        LinkedListDeque<String> hello2 = new LinkedListDeque<>();
//        hello2.addFirst("hello");
//
//        assertEquals(hello1, hello2);
//
//        LinkedListDeque<String> ll = new LinkedListDeque<>();
//        LinkedListDeque<String> ll2 = new LinkedListDeque<>();
//        boolean test = ll.equals(ll2);
//        assertTrue(test);
//
//        ll.addFirst("swag");
//        ll2.addFirst("swag");
//        test = ll.equals(ll2);
//        assertTrue(test);
//
//        ll.addFirst("whats up");
//        ll2.addFirst("whatsup");
//        test = ll.equals(ll2);
//        assertFalse(test);
//        test = ll2.equals(ll);
//        assertFalse(test);
    }

    @Test
    public void testAddLastMethod() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> ll = new LinkedListDeque<>();
//        for (int i = 0; i < 100; i += 1) {
//            ll.addLast(i);
//            int result = ll.get(ll.size() - 1);
//            assertEquals(i, result);
//        }
    }

    @Test
    public void testPrintDequeAndAddLastMethods() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> ll = new LinkedListDeque<>();
//        LinkedListDeque<String> ll2 = new LinkedListDeque<>();
//
//        String hello = "";
//
//        for (int i = 0; i < 10; i += 1) {
//            ll.addLast(i);
//            hello += "hello";
//            ll2.addLast(hello);
//        }
//
//        ll.printDeque();
//        ll2.printDeque();
    }

    @Test
    public void testGetRecursiveMethod() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> ll = new LinkedListDeque<>();
//        ll.addFirst(35);
//        ll.addLast(123);
//        ll.addFirst(993);
//        int result = ll.getRecursive(0);
//        assertEquals(993, result);
//        result = ll.getRecursive(1);
//        assertEquals(35, result);
//        result = ll.getRecursive(2);
//        assertEquals(123, result);
//        assertNull(ll.getRecursive(3));
    }

    @Test
    public void testEqualsForDifferentLists() {
        System.out.println("Make sure to uncomment the lines below (and delete this print statement).");
//        LinkedListDeque<Integer> ll = new LinkedListDeque<>();
//        ArrayDeque<Integer> ll2 = new ArrayDeque<>();
//
//        for (int i = 0; i < 1000; i += 1) {
//            ll.addFirst(i);
//            ll2.addFirst(i);
//        }
//
//        assertEquals(ll, ll2);
//
//        ll.addFirst(325);
//        assertNotEquals(ll, ll2);
//
//        assertNotEquals(ll,  null);
//        assertNotEquals(ll2, null);
    }
}
