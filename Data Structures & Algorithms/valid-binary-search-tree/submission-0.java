class Solution {

public boolean isValidBST(TreeNode root) { return valid(root, null, null); }

boolean valid(TreeNode n, Integer lo, Integer hi) { // null = no limit
  if (n == null) return true;                        // empty subtree is fine
  if (lo != null && n.val <= lo) return false;       // too small for this spot
  if (hi != null && n.val >= hi) return false;       // too big for this spot
  return valid(n.left, lo, n.val)                   // left: new upper limit
      && valid(n.right, n.val, hi);                 // right: new lower limit
}

}