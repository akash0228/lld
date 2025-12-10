package com.akash.lld.filedirectory.chainofresponsibility;

import com.akash.lld.filedirectory.AbstractNode;

import java.util.Map;

public interface NodeFilter {
    boolean apply(AbstractNode node, Map<String, Object> params);
}
