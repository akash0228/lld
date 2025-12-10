package com.akash.lldpractise.unixfilesystem;

public class FileNode extends FileSystemNode {

    private final StringBuilder content;
    private int size;

    public FileNode(String name) {
        super(name);
        this.content = new StringBuilder();
        this.size = 0;
    }

    public void apendContent(String newContent) {
        content.append(newContent);
        size+=newContent.length();
    }

    public String readContent() {
        return content.toString();
    }

    public int getSize() {
        return size;
    }
}
