package com.akash.lldpractise.filefilter;

import java.io.File;

public class FileFilterDemo {
    public static void main(String[] args) {
        String folderPath = "C:/Users/akkumar/Downloads";
        File folder = new File(folderPath);

        if (!folder.exists() || !folder.isDirectory()){
            System.out.println("Invalid folder path.");
            return;
        }

        FileFilter filter = new AndFileFilter(
                new ExtensionFileFilter(".txt"),
                new SizeFileFilter(1024L * 1024 * 1024, 0)
        );

        System.out.println("Matching files:");

        for(File file : folder.listFiles()){
            if (file.isFile() && filter.apply(file)){
                System.out.println(file.getName());
            }
        }

    }
}
