package com.cadena.suministro;

import java.util.ArrayList;
import java.util.List;

public class TreeNode {
    private String name;
    private TreeNode parent;
    private final List<TreeNode> children = new ArrayList<>();

    public TreeNode(String name) { this.name = name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public TreeNode getParent() { return parent; }
    public List<TreeNode> getChildren() { return children; }
    public void addChild(TreeNode child) { child.parent = this; children.add(child); }
    public boolean removeChild(TreeNode child) { return children.remove(child); }
}
