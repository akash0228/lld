package com.akash.lldpractise.filefilter;

import java.io.File;

public class SizeFileFilter implements FileFilter{

    private final long maxSize;
    private final long minSize;

    public SizeFileFilter(long maxSize, long minSize){
        this.maxSize = maxSize;
        this.minSize = minSize;
    }

    @Override
    public boolean apply(File file) {
        return file.length()<=maxSize && file.length()>=minSize;
    }
}
