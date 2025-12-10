package com.akash.lld.filedirectory.strategy;

import com.akash.lld.filedirectory.AbstractNode;
import com.akash.lld.filedirectory.DirectoryNode;
import com.akash.lld.filedirectory.chainofresponsibility.FileSizeFilter;
import com.akash.lld.filedirectory.chainofresponsibility.FilenameFilter;
import com.akash.lld.filedirectory.chainofresponsibility.NodeFilterChain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FilenameAndSizeSearchStrategy implements NodeSearchStrategy {

    private NodeFilterChain filterChain;

    public FilenameAndSizeSearchStrategy() {
        this.filterChain = new NodeFilterChain();
        filterChain.addFilter(new FilenameFilter());
        filterChain.addFilter(new FileSizeFilter());
    }

    @Override
    public List<AbstractNode> search(DirectoryNode directoryNode, Map<String, Object> params) {
        List<AbstractNode> result = new ArrayList<>();
        searchRecursive(directoryNode, params, result);
        return result;
    }

    private void searchRecursive(DirectoryNode directoryNode, Map<String, Object> params, List<AbstractNode> result) {
        for (AbstractNode node : directoryNode.getChildren()) {
            if (filterChain.applyFilters(node, params)){
                result.add(node);
            }
            if (node instanceof DirectoryNode) {
                searchRecursive((DirectoryNode) node, params, result);
            }
        }
    }
}
