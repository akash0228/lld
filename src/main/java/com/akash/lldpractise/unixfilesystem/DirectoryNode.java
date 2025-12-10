package com.akash.lldpractise.unixfilesystem;

import java.util.HashMap;
import java.util.List;

public class DirectoryNode extends FileSystemNode {

    private final HashMap<String, FileSystemNode> children;

    public DirectoryNode(String name) {
        super(name);
        children = new HashMap<>();
    }

    public void addNode(FileSystemNode node) {
        children.put(node.name, node);
    }

    public List<FileSystemNode> getChildren() {
        return children.values().stream().toList();
    }

    public FileSystemNode getNode(String name) {
        return children.get(name);
    }

    public void delete(String name) {
        children.remove(name);
    }
}
