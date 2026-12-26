class Solution {

    class Pair {
        TreeNode node;
        int max;

        Pair(TreeNode node, int max) {
            this.node = node;
            this.max = max;
        }
    }

    public int goodNodes(TreeNode root) {

        if(root == null) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, root.val));

        int count = 0;

        while(!q.isEmpty()) {

            Pair current = q.poll();

            if(current.node.val >= current.max) {
                count++;
            }

            int newMax = Math.max(current.max, current.node.val);

            if(current.node.left != null) {
                q.add(new Pair(current.node.left, newMax));
            }

            if(current.node.right != null) {
                q.add(new Pair(current.node.right, newMax));
            }
        }

        return count;
    }
}