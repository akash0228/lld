package com.akash.lldpractise.unixfilesystem;

import java.util.List;

public class FileSystemDemo {
    public static void main(String[] args) {
        FileSystem fileSystem = new FileSystem();

        fileSystem.mkdir("/akash/downloads");

        List<FileSystemNode> nodes = fileSystem.ls("/akash");
        for(FileSystemNode node : nodes){
            System.out.print(node.name+" ");
        }
        System.out.println();

        fileSystem.addFile("/akash/downloads/doc.txt", "This is doc file");

        System.out.println(fileSystem.readFile("/akash/downloads/doc.txt"));

        fileSystem.move("/akash/downloads/doc.txt", "/akash/desktop/doc.txt");

        System.out.println(fileSystem.readFile("/akash/desktop/doc.txt"));
        fileSystem.delete("/akash/desktop/doc.txt");
        System.out.println(fileSystem.readFile("/akash/desktop/doc.txt"));

        System.out.println(fileSystem.readFile("/akash/downloads/doc.txt"));
    }
}
