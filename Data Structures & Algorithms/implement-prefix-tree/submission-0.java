class PrefixTree {
    TrieNode root;
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfPrefix = false;
    }

    public PrefixTree() {
        this.root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;

        for (char c: word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                node.children[i] = new TrieNode();
            }
            node = node.children[i];
        }
        node.isEndOfPrefix = true;
    }

    public boolean search(String word) {
        TrieNode node = root;

        for (char c: word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                return false;
            }
            node = node.children[i];
        }
        return node.isEndOfPrefix;
    }

    public boolean startsWith(String prefix) {
        TrieNode node = root;

        for (char c: prefix.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                return false;
            }
            node = node.children[i];
        }

        return node.children != null || node.isEndOfPrefix;
    }
}
