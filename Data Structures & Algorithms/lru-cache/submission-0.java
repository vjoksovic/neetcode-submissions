  public static class ListNode {
      int key;
      int val;
      ListNode next;
      ListNode prev;
      ListNode() {}
      ListNode(int key, int val) { this.key = key; this.val = val; }
      ListNode(int key, int val, ListNode prev, ListNode next) {this.key = key; this.val = val; this.prev = prev; this.next = next; }
  }

class LRUCache {

    int cap;
        ListNode right;
        ListNode left;
        HashMap<Integer, ListNode> cache;

        public LRUCache(int capacity) {
            cap = capacity;
            cache = new HashMap<>();
            this.left = new ListNode();
            this.right = new ListNode();
            this.left.next = this.right;
            this.right.prev = this.left;
        }

        private void remove(ListNode node) {
            ListNode prev = node.prev;
            ListNode next = node.next;
            prev.next = next;
            next.prev = prev;
        }

        private void insert(ListNode node) {
            ListNode least = this.right.prev;
            least.next = node;
            node.prev = least;
            node.next = this.right;
            this.right.prev = node;
        }

        public int get(int key) {
            if (!cache.containsKey(key)) {
                return -1;
            }
            ListNode node = cache.get(key);
            remove(node);
            insert(node);
            return node.val;
        }

        public void put(int key, int value) {
            if (cache.containsKey(key)) {
                ListNode node = cache.get(key);
                remove(node);
            }
            ListNode node = new ListNode(key, value, null, null);
            cache.put(key, node);
            insert(node);

            if (cache.size() > cap) {
                ListNode lru = this.left.next;
                cache.remove(lru.key);
                remove(lru);
            }
        }
}
