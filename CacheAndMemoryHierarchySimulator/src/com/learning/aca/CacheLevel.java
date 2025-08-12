package com.learning.aca;

import java.util.*;

class CacheLevel {
    private final int numSets;
    private final int associativity;
    private final int blockSize;
    private final String name;
    private final List<Deque<CacheBlock>> sets;
    private int hits = 0, misses = 0;

    public CacheLevel(int totalBlocks, int associativity, int blockSize, String name) {
        this.associativity = associativity;
        this.blockSize = blockSize;
        this.name = name;
        this.numSets = totalBlocks / associativity;
        this.sets = new ArrayList<>(numSets);
        for (int i = 0; i < numSets; i++) {
            sets.add(new LinkedList<>());
        }
    }

    public boolean access(long address) {
        long blockAddress = address / blockSize;
        int index = (int) (blockAddress % numSets);
        Deque<CacheBlock> set = sets.get(index);

        for (CacheBlock block : set) {
            if (block.getBlockAddress() == blockAddress) {
                hits++;
                set.remove(block);
                set.addFirst(block);
                return true;
            }
        }

        misses++;
        if (set.size() >= associativity) {
            set.removeLast();
        }
        set.addFirst(new CacheBlock(blockAddress));
        return false;
    }

    public void printStats() {
        System.out.printf("%s Hits: %d, Misses: %d, Miss Rate: %.2f%%\n",
                name, hits, misses, (misses * 100.0) / (hits + misses));
    }
}
