class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

        Queue<TreeNode> q = new LinkedList<>();
        ArrayList<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;

        q.add(root);

        while(!q.isEmpty()) {

            int size = q.size();
            ArrayList<Integer> level = new ArrayList<>();

            for(int i = 0; i < size; i++) {

                TreeNode current = q.poll();

               level.add(current.val);

               if(current.left!=null){
                q.add(current.left);
               }

               if(current.right!=null){
                q.add(current.right);
               }

            }

            result.add(level);
        }

        return result;
    }
}