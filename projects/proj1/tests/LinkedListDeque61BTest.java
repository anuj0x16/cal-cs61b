import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.google.common.truth.Truth.assertThat;

/**
 * Performs some basic linked list tests.
 */
public class LinkedListDeque61BTest {
    /**
     * Check that you can call {@code addFirst} on an empty deque.
     */
    @Test
    public void testAddFirstFromEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("first");
        assertThat(lld.toList()).containsExactly("first").inOrder();
    }

    /**
     * Check that you can call {@code addLast} on an empty deque.
     */
    @Test
    public void testAddLastFromEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("last");
        assertThat(lld.toList()).containsExactly("last").inOrder();
    }

    /**
     * Check that you can call {@code addFirst} on a non-empty deque.
     */
    @Test
    public void testAddFirstNonEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("second");
        lld.addFirst("first");
        assertThat(lld.toList()).containsExactly("first", "second").inOrder();
    }

    /**
     * Check you can call {@code addLast} on a non-empty deque.
     */
    @Test
    public void testAddLastNonEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        assertThat(lld.toList()).containsExactly("first", "second").inOrder();
    }

    /**
     * Check that {@code toList} still works with empty LinkedListDeque61B.
     */
    @Test
    public void testToListEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        List<String> actual = lld.toList();
        List<String> expected = new ArrayList<>();
        assertThat(actual).containsExactlyElementsIn(expected).inOrder();
    }

    /**
     * Check that {@code toList} works with non-empty LinkedListDeque61B.
     */
    @Test
    public void testToListNonEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("first");
        List<String> actual = lld.toList();
        List<String> expected = new ArrayList<>(List.of("first"));
        assertThat(actual).containsExactlyElementsIn(expected).inOrder();
    }

    /**
     * Add elements to a deque and remove them all, then check that {@code addFirst} still works.
     */
    @Test
    public void testAddFirstAfterRemoveToEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("third");
        lld.addFirst("second");
        lld.addFirst("first");
        // remove all elements from deque
        for (int i = 0; i < 3; i++) {
            lld.removeFirst();
        }
        lld.addFirst("first");
        assertThat(lld.toList()).containsExactly("first").inOrder();
    }

    /**
     * Add elements to a deque and remove them all, then check that {@code addLast} still works.
     */
    @Test
    public void testAddLastAfterRemoveToEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        lld.addLast("third");
        // remove all elements from deque
        for (int i = 0; i < 3; i++) {
            lld.removeLast();
        }
        lld.addLast("first");
        assertThat(lld.toList()).containsExactly("first").inOrder();
    }

    /**
     * Basic check that {@code removeFirst} works. Ensure your deque has at least three elements before removing.
     */
    @Test
    public void testRemoveFirst() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("third");
        lld.addFirst("second");
        lld.addFirst("first");
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly("second", "third").inOrder();
    }

    /**
     * Basic check that {@code removeLast} works. Ensure your deque has at least three elements before removing.
     */
    @Test
    public void testRemoveLast() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        lld.addLast("third");
        lld.removeLast();
        assertThat(lld.toList()).containsExactly("first", "second").inOrder();
    }

    /**
     * Add some elements to a deque and remove all of them except one. Check that {@code removeFirst} works.
     */
    @Test
    public void testRemoveFirstToEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("third");
        lld.addFirst("second");
        lld.addFirst("first");
        lld.removeFirst();
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly("third").inOrder();
    }

    /**
     * Add some elements to a deque and remove all of them except one. Check that {@code removeLast} works.
     */
    @Test
    public void testRemoveLastToEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        lld.addLast("third");
        lld.removeLast();
        lld.removeLast();
        assertThat(lld.toList()).containsExactly("first").inOrder();
    }

    /**
     * Add some elements to a deque and remove all of them except two. Check that {@code removeFirst} works.
     */
    @Test
    public void testRemoveFirstToOne() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("third");
        lld.addFirst("second");
        lld.addFirst("first");
        lld.removeFirst();
        assertThat(lld.toList()).containsExactly("second", "third").inOrder();
    }

    /**
     * Add some elements to a deque and remove all of them except two. Check that {@code removeLast} works.
     */
    @Test
    public void testRemoveLastToOne() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        lld.addLast("third");
        lld.removeLast();
        assertThat(lld.toList()).containsExactly("first", "second").inOrder();
    }

    /**
     * Check that {@code getFirst} works on an empty deque.
     */
    @Test
    public void testGetFirstEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.getFirst()).isNull();
    }

    /**
     * Check that {@code getLast} works on an empty deque.
     */
    @Test
    public void testGetLastEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.getLast()).isNull();
    }

    /**
     * Check that {@code getFirst} returns the first element on a non-empty deque.
     */
    @Test
    public void testGetFirstValid() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("second");
        lld.addFirst("first");
        String actual = lld.getFirst();
        String expected = "first";
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Check that {@code getLast} returns the last element on a non-empty deque.
     */
    @Test
    public void testGetLastValid() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.getLast();
        String expected = "second";
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Check that {@code get} works on a valid index.
     */
    @Test
    public void testGetValid() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.get(1);
        String expected = "second";
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Check for {@code get} intended behavior on a large, out of bounds index.
     */
    @Test
    public void testGetOobLarge() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.get(2);
        assertThat(actual).isNull();
    }

    /**
     * Check for {@code get} intended behavior on a negative index.
     */
    @Test
    public void testGetOobNeg() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.get(-1);
        assertThat(actual).isNull();
    }

    /**
     * Check that {@code getRecursive} works on a valid index.
     */
    @Test
    public void testGetRecursiveValid() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.getRecursive(1);
        String expected = "second";
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Check for {@code getRecursive} intended behavior on a large, out of bounds index.
     */
    @Test
    public void testGetRecursiveOobLarge() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.getRecursive(2);
        assertThat(actual).isNull();
    }

    /**
     * Check for {@code getRecursive} intended behavior on a negative index.
     */
    @Test
    public void testGetRecursiveOobNeg() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("first");
        lld.addLast("second");
        String actual = lld.getRecursive(-1);
        assertThat(actual).isNull();
    }

    /**
     * Check that {@code size} works.
     */
    @Test
    public void testSize() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("first");
        lld.addFirst("second");
        int expected = 2;
        int actual = lld.size();
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Add elements to a deque and remove them all, then check that size still works.
     */
    @Test
    public void testSizeAfterRemoveToEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("first");
        lld.addFirst("second");
        lld.removeFirst();
        lld.removeFirst();
        int expected = 0;
        int actual = lld.size();
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Remove from an empty deque, then check for size intended output.
     */
    @Test
    public void testSizeAfterRemoveFromEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.removeFirst();
        int expected = 0;
        int actual = lld.size();
        assertThat(actual).isEqualTo(expected);
    }

    /**
     * Check that {@code isEmpty} works on an empty deque.
     */
    @Test
    public void testIsEmptyTrue() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.isEmpty()).isTrue();
    }

    /**
     * Check that {@code isEmpty} works on a non-empty deque.
     */
    @Test
    public void testIsEmptyFalse() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("first");
        assertThat(lld.isEmpty()).isFalse();
    }
}
