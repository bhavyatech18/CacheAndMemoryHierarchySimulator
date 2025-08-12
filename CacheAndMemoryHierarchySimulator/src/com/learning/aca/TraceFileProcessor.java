package com.learning.aca;

import java.io.*;

class TraceFileProcessor {
    public static void processTraceFile(String filename, CacheLevel l1, CacheLevel l2) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                long address = Long.decode(line.trim());
                if (!l1.access(address)) {
                    if (!l2.access(address)) {
                        // Optional: simulate main memory access delay or stat tracking here
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading trace file: " + e.getMessage());
        }
    }
}
