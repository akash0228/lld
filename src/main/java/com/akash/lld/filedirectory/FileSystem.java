package com.akash.lld.filedirectory;

public class FileSystem {
    private DirectoryNode root;

    public FileSystem() {
        this.root = new DirectoryNode("/");
    }

    public void mkdir(String path) {
        traverse(path, true);
    }

    private DirectoryNode traverse(String path, boolean createMissingDirs) {
        String parts[] = path.split("/");
        DirectoryNode current = root;

        for(int i=1; i < parts.length; i++) {
            if(!(current.getNode(parts[i]) instanceof DirectoryNode)) {
                if(createMissingDirs) {
                    current.addNode(new DirectoryNode(parts[i]));
                } else {
                    return null;
                }
            }
            current = (DirectoryNode) current.getNode(parts[i]);
        }

        return current;
    }

    public void addFile(String filePath, String content) {
        DirectoryNode parent = traverse(filePath.substring(0, filePath.lastIndexOf('/')), true);
        String fileName = filePath.substring(filePath.lastIndexOf('/'));

        FileNode file  = (FileNode) parent.getNode(fileName);
        if(file == null) {
            file = new FileNode(fileName);
            parent.addNode(file);
        }
        file.appendContent(content);
    }


}
