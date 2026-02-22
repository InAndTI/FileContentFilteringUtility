package org.example.stats;

public class StringStats {
    private int minLength = 0;
    private int maxLength = 0;
    private int count = 0;
    public void countingShortStatistics(){
        count++;
    }
    public void countingFullStatistics(String value){
        if (count == 0){
            maxLength = value.length();
            minLength = value.length();
        } else {
            if (value.length() < minLength)
                minLength = value.length();
            if (value.length() > maxLength)
                maxLength = value.length();
        }
        count++;
    }

    public String getShortStatistics(){
        return "\nString statistics:" +
                "\ncount: " + count;
    }

    public String getFullStatistics(){
        return "\nString statistics:" +
                "\ncount: " + count +
                "\nmax length: " + maxLength +
                "\nmin length: " + minLength;
    }

    public long getCount(){
        return count;
    }
}
