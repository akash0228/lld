package com.akash.lldpractise.filefilter;

import java.io.File;

public class OrFileFilter implements FileFilter {
    private final FileFilter filter1;
    private final FileFilter filter2;

    public OrFileFilter(FileFilter filter1, FileFilter filter2) {
        this.filter1 = filter1;
        this.filter2 = filter2;
    }

    @Override
    public boolean apply(File file) {
        return filter1.apply(file) || filter2.apply(file);
    }
}
