package org.example.stats;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FloatStats {

    private BigDecimal min;
    private BigDecimal max;
    private BigDecimal sum = BigDecimal.ZERO;
    private long count = 0;

    public void countShort() {
        count++;
    }

    public void countFull(BigDecimal value) {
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

        return "\nFloat statistics:" +
                "\ncount: " + count;
    }

    public String getFullStatistics() {
        if (count == 0)
            return "";

        BigDecimal avg = sum.divide(BigDecimal.valueOf(count), 10, RoundingMode.HALF_UP);

        return "\nFloat statistics:" +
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