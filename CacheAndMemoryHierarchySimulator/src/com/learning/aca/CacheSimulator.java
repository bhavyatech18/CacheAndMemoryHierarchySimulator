package com.learning.aca;

import java.util.Scanner;

class CacheSimulator {
    private final String[] traceFiles = {
        "src/com/learning/aca/SampleTraces/trace1.txt",
        "src/com/learning/aca/SampleTraces/trace2.txt",
        "src/com/learning/aca/SampleTraces/trace3.txt",
        "src/com/learning/aca/SampleTraces/trace4.txt",
        "src/com/learning/aca/SampleTraces/trace5.txt"
    };

    private final int[] l1Sizes = {8, 16, 32};
    private final int[] l1Assocs = {1, 2};
    private final int[] l2Sizes = {64, 128};
    private final int[] l2Assocs = {2, 4};
    private final int[] blockSizes = {4, 8};

    public void runBatchSimulations() {
        int count = 0;
        for (String trace : traceFiles) {
            for (int blockSize : blockSizes) {
                for (int l1 : l1Sizes) {
                    for (int l1a : l1Assocs) {
                        for (int l2 : l2Sizes) {
                            for (int l2a : l2Assocs) {
                                System.out.printf("\nSimulation %d: Trace=%s, BlockSize=%d, L1=%d/%d, L2=%d/%d\n",
                                        ++count, trace, blockSize, l1, l1a, l2, l2a);
                                CacheLevel l1Cache = new CacheLevel(l1, l1a, blockSize, "L1");
                                CacheLevel l2Cache = new CacheLevel(l2, l2a, blockSize, "L2");
                                TraceFileProcessor.processTraceFile(trace, l1Cache, l2Cache);
                                l1Cache.printStats();
                                l2Cache.printStats();
                            }
                        }
                    }
                }
            }
        }
        System.out.printf("\nTotal simulations run: %d\n", count);
    }
}
