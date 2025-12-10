package com.akash.lldpractise.filefilter;

import java.io.File;

public class OwnerFileFilter implements FileFilter {
    private final String owner;

    public OwnerFileFilter(String owner) {
        this.owner = owner;
    }

    @Override
    public boolean apply(File file) {
        return "akash".equals(owner);
    }
}
