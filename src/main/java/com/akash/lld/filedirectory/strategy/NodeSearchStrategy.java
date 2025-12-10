package com.akash.lld.filedirectory.strategy;

import com.akash.lld.filedirectory.AbstractNode;
import com.akash.lld.filedirectory.DirectoryNode;

import java.util.List;
import java.util.Map;

public interface NodeSearchStrategy {
    List<AbstractNode> search(DirectoryNode directoryNode, Map<String, Object> params);
}
