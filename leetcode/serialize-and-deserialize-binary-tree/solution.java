public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null) return "";
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            for(int i=0;i<n;i++){
                TreeNode node = q.poll();
                if(node == null){
                    sb.append('$');
                    sb.append(',');
                    continue;
                }
                int val = node.val;
                sb.append(String.valueOf(val));
                sb.append(',');
                if(node.left != null) q.offer(node.left);
                else if(node.left == null) q.offer(null);
                if(node.right != null) q.offer(node.right);
                else if(node.right == null) q.offer(null);
            }
        }
        sb.deleteCharAt(sb.length()-1);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String s) {
        int n = s.length();
        if(n == 0) return null;
        String[] arr = s.split(",");
        int i = 1;
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty() && i < n){
            TreeNode node = q.poll();
            if(!arr[i].equals("$")){
                node.left = new TreeNode(Integer.parseInt(arr[i]));
                q.offer(node.left);
            }
            i++;
            if(!arr[i].equals("$")){
                node.right = new TreeNode(Integer.parseInt(arr[i]));
                q.offer(node.right);
            }
            i++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));