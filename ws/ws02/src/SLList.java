public class SLList {
    private class IntNode {
        public int item;
        public IntNode next;
        public IntNode(int item, IntNode next) {
            this.item = item;
            this.next = next;
        }
    }

    private IntNode sentinel;
    public int size;

    public void addFirst(int x) {
        sentinel.next = new IntNode(x, sentinel.next);
        size += 1;
    }

    public void insert(int x, int position) {
        IntNode p = sentinel;
        for (; position > 0; position--) {
            p = p.next;
        }
        p.next = new IntNode(x, p.next);
        size += 1;
    }
}
