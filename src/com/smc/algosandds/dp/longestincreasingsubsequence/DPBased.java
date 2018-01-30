package com.smc.algosandds.dp.longestincreasingsubsequence;

import java.util.ArrayList;
import java.util.List;

/**
 * @author seshu
 */
public class DPBased {

    private final int[] input;
    private final int n;

    private final Result[] cachedResults;


    public DPBased(int[] input) {
        this.input = input;
        this.n = input.length;

        this.cachedResults = new Result[input.length + 1];
    }

    public static void main(String[] args) {
        // int[] input = {2, 5, 1, 8, 3};
        // int[] input = {2, 4, 3, 5, 1, 7, 6, 9, 8};
        // int[] input = {10, 22, 9, 33, 21, 50, 41, 60};
        int[] input = {3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};


        DPBased lis = new DPBased(input);
        lis.run();
    }

    private void run() {

        subseqSize0();
        subseqSize1();


        for (int i = 2; i <= this.input.length; i++) {
            Result newResult = new Result();

            Result result = this.cachedResults[i - 1];
            for (Sequence seq : result.sequences) {
                for (int j = seq.endPos + 1; j < this.input.length; j++) {
                    if (this.input[j] > seq.getLast()) { // Consider expanding subsequence only if the number is larger than last number in previous result
                        Sequence newSeq = new Sequence();

                        newSeq.numbers.addAll(seq.numbers);
                        newSeq.numbers.add(this.input[j]);
                        newSeq.startPos = seq.startPos;
                        newSeq.endPos = j;

                        newResult.sequences.add(newSeq);
                    }
                }
            }

            if (newResult.size() == 0) {
                this.cachedResults[i] = result;
            } else {
                this.cachedResults[i] = newResult;
            }
        }

        Result maxLengthSubSeqResult = this.cachedResults[this.cachedResults.length - 1];
        for (Sequence seq : maxLengthSubSeqResult.sequences) {
            System.out.println(seq.toString());
        }
    }

    private void subseqSize1() {
        Result result = new Result();
        for (int i = 0; i < this.input.length; i++) {
            Sequence seq = new Sequence();
            seq.numbers.add(this.input[i]);

            seq.startPos = i;
            seq.endPos = i;

            result.sequences.add(seq);
        }
        this.cachedResults[1] = result;
    }

    private void subseqSize0() {
        this.cachedResults[0] = Result.EMPTY;
    }
}

class Result {
    List<Sequence> sequences = new ArrayList<>();
    public static Result EMPTY;

    public int size() {
        return this.sequences.size();
    }
}

class Sequence {
    List<Integer> numbers = new ArrayList<>();
    int startPos = -1;
    int endPos = -1;

    public int getLast() {
        return this.numbers.get(this.numbers.size() - 1);
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("(");
        for (Integer i : this.numbers) {
            sb.append(i).append(", ");
        }
        sb.append(")");
        sb.append("; Begin: " + this.startPos);
        sb.append("; End: " + this.endPos);

        return sb.toString();
    }
}
