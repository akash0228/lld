package com.akash.lld.filedirectory.chainofresponsibility;

import com.akash.lld.filedirectory.AbstractNode;

import java.util.Map;
import java.util.regex.Pattern;

public class FilenameFilter implements NodeFilter {
    @Override
    public boolean apply(AbstractNode node, Map<String, Object> params) {
        if (!params.containsKey("filenameRegex")) return true;
        String regex = (String) params.get("filenameRegex");
        return Pattern.matches(regex, node.getName());
    }
}
