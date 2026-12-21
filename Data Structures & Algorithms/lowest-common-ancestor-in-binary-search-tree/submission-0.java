class Solution {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        List<TreeNode> pathP = new ArrayList<>();
        List<TreeNode> pathQ = new ArrayList<>();

        findPath(root, p, pathP);
        findPath(root, q, pathQ);

        TreeNode lca = null;

        for (int i = 0; i < pathP.size() && i < pathQ.size(); i++) {
            if (pathP.get(i) == pathQ.get(i)) {
                lca = pathP.get(i);
            } else {
                break;
            }
        }

        return lca;
    }

    private boolean findPath(TreeNode node, TreeNode target, List<TreeNode> path) {

        if (node == null) return false;

        path.add(node);

        if (node == target) return true;

        if (target.val < node.val) {
            if (findPath(node.left, target, path)) return true;
        } else {
            if (findPath(node.right, target, path)) return true;
        }

        path.remove(path.size() - 1);

        return false;
    }
}