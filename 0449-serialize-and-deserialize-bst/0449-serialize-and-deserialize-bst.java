public class Codec {

    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString();
    }

    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        sb.append(node.val).append(",");
        preorder(node.left, sb);
        preorder(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        if (data.isEmpty()) {
            return null;
        }
        Queue<String> queue = new ArrayDeque<>(Arrays.asList(data.split(",")));
        return build(queue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private TreeNode build(Queue<String> queue, int min, int max) {
        if (queue.isEmpty()) {
            return null;
        }

        int val = Integer.parseInt(queue.peek());
        if (val < min || val > max) {
            return null;
        }

        queue.poll();
        TreeNode root = new TreeNode(val);
        root.left = build(queue, min, val);
        root.right = build(queue, val, max);
        return root;
    }
}