package org.example.stats;

import java.math.BigInteger;

public class IntegerStats {

    private BigInteger min;
    private BigInteger max;
    private BigInteger sum = BigInteger.ZERO;
    private long count = 0;

    public void countShort() {
        count++;
    }

    public void countFull(BigInteger value) {
        if (count == 0) {
            min = value;
            max = value;
        } else {
            if (value.compareTo(min) < 0)
                min = value;

            if (value.compareTo(max) > 0)
                max = value;
        }
        sum = sum.add(value);
        count++;
    }

    public String getShortStatistics() {
        if (count == 0)
            return "";

        return "\nInteger statistics:" +
                "\ncount: " + count;
    }

    public String getFullStatistics() {
        if (count == 0)
            return "";

        BigInteger avg = sum.divide(BigInteger.valueOf(count));

        return "\nInteger statistics:" +
                "\ncount: " + count +
                "\nsum: " + sum +
                "\naverage: " + avg +
                "\nmax: " + max +
                "\nmin: " + min;
    }

    public long getCount() {
        return count;
    }
}