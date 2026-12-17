/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null){
            return"";
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        StringBuilder result = new StringBuilder();
        while(!q.isEmpty()){
            TreeNode temp = q.poll();
            if(temp == null){
                result.append("# ");
                continue;
            } 
            result.append(temp.val).append(" ");
            q.add(temp.left);
            q.add(temp.right);


        }
        return result.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == null || data.isEmpty()){
            return null;
        }
         String[] arr = data.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(arr[0])); 
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int i=1;
        while(!q.isEmpty()){
            TreeNode current = q.poll();
            if(arr[i].equals("#")){
                current.left = null;
            } else {
                current.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(current.left);
            }
            i++;
             if(arr[i].equals("#")){
                current.right = null;
            } else {
                current.right = new TreeNode(Integer.parseInt(arr[i]));
                q.add(current.right);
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