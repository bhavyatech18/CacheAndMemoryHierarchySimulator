Java Cache Simulator
====================

A small Java program that simulates a 2-level CPU cache (L1 and L2) using the LRU (Least Recently Used) policy.
It reads memory addresses from trace files and reports hits, misses, and miss rate.

How It Works
------------
1. L1 cache is checked first.
2. If L1 misses, L2 is checked.
3. If both miss, data is fetched from main memory.
4. Caches use set-associative mapping.

Folder Structure
----------------
src/com/learning/aca/
    CacheBlock.java
    CacheLevel.java
    CacheSimulator.java
    Main.java
    TraceFileProcessor.java
    SampleTraces/
        trace1.txt
        trace2.txt
        trace3.txt
        trace4.txt
        trace5.txt

Example Trace File
------------------
Example: trace1.txt
0x00000010
0x00000014
0x00000018
0x00000010
0x0000001C
0x00000014
0x00000020

How to Run
----------
1. Compile:
   javac -d out $(find src -name "*.java")

2. Run:
   java -cp out com.learning.aca.Main

Example Output
--------------
Simulation 1: Trace=trace1.txt, BlockSize=4, L1=8/1, L2=64/2
L1 Hits: 3, Misses: 4, Miss Rate: 57.14%
L2 Hits: 2, Misses: 2, Miss Rate: 50.00%

Customization
-------------
You can change:
- Cache sizes (l1Sizes, l2Sizes)
- Associativity (l1Assocs, l2Assocs)
- Block sizes (blockSizes)
- Trace files (traceFiles)

All settings are inside CacheSimulator.java.
