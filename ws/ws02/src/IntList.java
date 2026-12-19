public class IntList {
    public int item;
    public IntList next;

    public IntList(int i, IntList n) {
        item = i;
        next = n;
    }

    public IntList stairify() {
        if (next != null) {
            int difference = next.item - item;
            if (difference > 1) {
                next = new IntList(item + 1, next);
            } else if (difference < 1) {
                next = new IntList(item - 1, next);
            }
            next.stairify();
        }
        return this;
    }

    /** Replaces all instances of a with b in L.
     *  Modifies the passed list. Non-recursive.
     */
    public static void replace(IntList L, int a, int b) {
//        for (IntList p = L; p != null; p = p.rest) {
//            if (p.first == a) {
//                p.first = b;
//            }
//        }
        IntList p = L;
        while (p != null) {
            if (p.item == a) {
                p.item = b;
            }
            p = p.next;
        }
    }

    /** Returns a copy of the provided list but with all occurrences
     * of a replaced by b. Does not modify the current list. Recursive.
     */
    public static IntList replaceRecursive(IntList L, int a, int b) {
        if (L == null) {
            return null;
        }
        if (L.item == a) {
            return new IntList(b, replaceRecursive(L.next, a, b));
        } else {
            return new IntList(L.item, replaceRecursive(L.next, a, b));
        }
    }

    /** Replaces all occurrences of a with b.
     * Modifies the current list. Recursive.
     */
    public static void replaceRecursiveDestructive(IntList L, int a, int b) {
        if (L == null) {
            return;
        }
        if (L.item == a) {
            L.item = b;
        }
        replaceRecursiveDestructive(L.next, a, b);
    }
}
