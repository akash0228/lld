package com.akash.lldpractise.unixfilesystem;

import java.util.List;

public class FileSystem {
    DirectoryNode root;

    public FileSystem() {
        root = new DirectoryNode("/");
    }

    public void mkdir(String path) {
        traverse(path);
    }

    public void addFile(String path, String content) {
        DirectoryNode parentNode = traverse(path.substring(0, path.lastIndexOf('/')));
        String fileName = path.substring(path.lastIndexOf('/')+1);

        FileNode fileNode = (FileNode) parentNode.getNode(fileName);

        if (fileNode == null) {
            fileNode = new FileNode(fileName);
            parentNode.addNode(fileNode);
        }

        fileNode.apendContent(content);
    }

    public String readFile(String path) {
        DirectoryNode parentNode = traverse(path.substring(0, path.lastIndexOf('/')));
        String fileName = path.substring(path.lastIndexOf('/')+1);

        FileNode fileNode = (FileNode) parentNode.getNode(fileName);

        if (fileNode == null) {
            throw new IllegalArgumentException("File Doesn't exist");
        }
        return fileNode.readContent();
    }

    List<FileSystemNode> ls(String path) {
        if (path.equals("/")) return root.getChildren();

        DirectoryNode parentNode = traverse(path.substring(0, path.lastIndexOf('/')));
        String last = path.substring(path.lastIndexOf('/') + 1);
        FileSystemNode node = parentNode.getNode(last);

        if (node == null) throw new IllegalArgumentException("Path not found");

        if (node instanceof FileNode) return List.of(node);
        else return ((DirectoryNode) node).getChildren();
    }

    void delete(String path) {
        DirectoryNode parentNode = traverse(path.substring(0, path.lastIndexOf('/')));
        String fileName = path.substring(path.lastIndexOf('/')+1);
        parentNode.delete(fileName);
    }

    void move(String srcPath, String destPath) {
        DirectoryNode srcParentNode = traverse(srcPath.substring(0, srcPath.lastIndexOf('/')));
        String fileName = srcPath.substring(srcPath.lastIndexOf('/')+1);

        FileNode fileNode = (FileNode) srcParentNode.getNode(fileName);

        if (fileNode == null) {
            throw new IllegalArgumentException("File Doesn't exist");
        }

        addFile(destPath, fileNode.readContent());
        srcParentNode.delete(fileName);
    }

    private DirectoryNode traverse(String path) {
        String parts[] = path.split("/");
        DirectoryNode currentNode = root;

        for(int i = 1; i<parts.length; i++){
            FileSystemNode child = currentNode.getNode(parts[i]);

            if (child == null) {
                child = new DirectoryNode(parts[i]);
                currentNode.addNode(child);
            }

            if (!(child instanceof DirectoryNode)) {
                throw new IllegalArgumentException(parts[i] + " is not a directory.");
            }

            currentNode = (DirectoryNode) child;
        }

        return currentNode;
    }
}
