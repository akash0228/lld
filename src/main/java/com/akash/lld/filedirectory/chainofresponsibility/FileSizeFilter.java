package com.akash.lld.filedirectory.chainofresponsibility;

import com.akash.lld.filedirectory.AbstractNode;
import com.akash.lld.filedirectory.FileNode;

import java.util.Map;

public class FileSizeFilter implements NodeFilter {
    @Override
    public boolean apply(AbstractNode node, Map<String, Object> params) {
        if(!(node instanceof FileNode)) return true;
        if(!params.containsKey("minSize") || !params.containsKey("maxSize")) return true;

        int minSize = (int) params.get("minSize");
        int mazSize = (int) params.get("maxSize");
        int size = ((FileNode) node).getSize();

        return size>=minSize && size<=mazSize;
    }
}
