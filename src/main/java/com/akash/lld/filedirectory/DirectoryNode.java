package com.akash.lld.filedirectory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DirectoryNode extends AbstractNode {
    private Map<String, AbstractNode> children;

    public DirectoryNode(String name) {
        super(name);
        this.children = new HashMap<>();
    }

    public void addNode(AbstractNode node) {
        children.put(node.getName(), node);
    }

    public List<AbstractNode> getChildren() {
        return children.values().stream().toList();
    }

    public AbstractNode getNode(String name) {
        return children.get(name);
    }
}
