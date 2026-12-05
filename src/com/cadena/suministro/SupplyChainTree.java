package com.cadena.suministro;

import java.util.*;

public class SupplyChainTree {
    private final TreeNode root;
    public SupplyChainTree(String rootName) { root = new TreeNode(rootName); }
    public TreeNode getRoot() { return root; }

    public boolean insert(String parentName, String childName) {
        TreeNode parent = find(parentName); if (parent == null || find(childName) != null) return false;
        parent.addChild(new TreeNode(childName)); return true;
    }
    public TreeNode find(String name) { return find(root, name); }
    private TreeNode find(TreeNode n, String name) {
        if (n.getName().equalsIgnoreCase(name)) return n;
        for (TreeNode c : n.getChildren()) { TreeNode r = find(c, name); if (r != null) return r; }
        return null;
    }
    public boolean rename(String oldName, String newName) { TreeNode n=find(oldName); if(n==null||find(newName)!=null)return false; n.setName(newName); return true; }
    public boolean deleteSubtree(String name) {
        TreeNode n=find(name); if (n==null || n==root || n.getParent()==null) return false;
        return n.getParent().removeChild(n);
    }
    public List<String> childrenOf(String name) { TreeNode n=find(name); return n==null ? List.of() : n.getChildren().stream().map(TreeNode::getName).toList(); }
    public String parentOf(String name) { TreeNode n=find(name); return n==null || n.getParent()==null ? "(sin padre)" : n.getParent().getName(); }
    public int levelOf(String name) { TreeNode n=find(name); int level=0; while(n!=null && n!=root){level++; n=n.getParent();} return find(name)==null ? -1 : level; }
    public int height() { return height(root); }
    private int height(TreeNode n) { int max=0; for(TreeNode c:n.getChildren()) max=Math.max(max,height(c)); return max + (n==root ? 0 : 1); }
    public List<String> depthFirst() { List<String> out=new ArrayList<>(); dfs(root,out); return out; }
    private void dfs(TreeNode n,List<String> out){out.add(n.getName()); for(TreeNode c:n.getChildren())dfs(c,out);}
    public List<String> levelOrder() { List<String> out=new ArrayList<>(); Queue<TreeNode> q=new ArrayDeque<>(); q.add(root); while(!q.isEmpty()){TreeNode n=q.remove();out.add(n.getName());q.addAll(n.getChildren());} return out; }
    public void print() { print(root,"",true); }
    private void print(TreeNode n,String prefix,boolean last){System.out.println(prefix+(n==root?"":(last?"└── ":"├── "))+n.getName()); for(int i=0;i<n.getChildren().size();i++) print(n.getChildren().get(i),prefix+(n==root?"":(last?"    ":"│   ")),i==n.getChildren().size()-1);}
}
