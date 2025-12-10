package com.akash.lldpractise.unixfilesystem;

import java.util.Date;

public abstract class FileSystemNode {
    String name;
    Date createdAt;

    public FileSystemNode(String name) {
        this.name = name;
        createdAt = new Date();
    }

    public String getName() {
        return name;
    }

    public Date getCreatedAt() {
        return createdAt;
    }
}
