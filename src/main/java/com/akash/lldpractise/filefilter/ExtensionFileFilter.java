package com.akash.lldpractise.filefilter;

import java.io.File;

public class ExtensionFileFilter implements FileFilter{
    private final String extension;

    public ExtensionFileFilter(String extension){
        this.extension = extension;
    }

    @Override
    public boolean apply(File file) {
        return file.getName().endsWith(extension);
    }
}
