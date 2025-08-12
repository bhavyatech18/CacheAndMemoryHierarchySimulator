package com.learning.aca;

class CacheBlock {
    private final long blockAddress;

    public CacheBlock(long blockAddress) {
        this.blockAddress = blockAddress;
    }

    public long getBlockAddress() {
        return blockAddress;
    }
}
