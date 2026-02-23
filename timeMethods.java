// Code is stored as 13template.java
import java.lang.Math.*;   import java.io.*;   import java.text.*;

public class timeMethods{
    public static int N = ....;
    public static void main(String args[]){

        DecimalFormat twoD = new DecimalFormat("0.00");
        DecimalFormat fourD = new DecimalFormat("0.0000");
        DecimalFormat fiveD = new DecimalFormat("0.00000");

        int array[] = new int[30];
        for(int i = 0; i<array.length; i++){
            array[i] = i;
        }

        long start, finish;
        double runTime = 0, runTime2 = 0, time;
        double totalTime = 0.0;
        int n = N;
        int repetition, repetitions = 30;

        runTime = 0;
        for(repetition = 0; repetition < repetitions; repetition++) {
            start = System.currentTimeMillis();


            // call the procedures to time here:
            int result = linearSearch(array[], n);
            if(result != -1)
                System.out.println("Element found at index: " + result);
            else
                System.out.println("Element not found");
            public static int linearSearch(int[] array, int n){
                for(int i = 0; i < array.length; i++){
                    if(array[0] == n)
                        return i;
                }

            }

            // Figure out how to alter this guideline here,

            finish = System.currentTimeMillis();

            time = (double)(finish - start);
            runTime += time;
            runTime2 += (time*time); }

        double aveRuntime = runTime/repetitions;
        double stdDeviation =
                Math.sqrt(runTime2 - repetitions*aveRuntime*aveRuntime)/(repetitions-1);

        System.out.printf("\n\n\fStatistics\n");
        System.out.println("________________________________________________");
        System.out.println("Total time   =           " + runTime/1000 + "s.");
        System.out.println("Total time\u00b2  =           " + runTime2);
        System.out.println("Average time =           " + fiveD.format(aveRuntime/1000)
                + "s. " + '\u00B1' + " " + fourD.format(stdDeviation) + "ms.");
        System.out.println("Standard deviation =     " + fourD.format(stdDeviation));
        System.out.println("n            =           " + n);
        System.out.println("Average time / run =     " + fiveD.format(aveRuntime/n*1000)
                + '\u00B5' + "s. ");

        System.out.println("Repetitions  =             " + repetitions);
        System.out.println("________________________________________________");
        System.out.println();
        System.out.println(); }	}

static void oneofyourMethods(int n,
                             yourMethodParameter1,
                             yourMethodParameter2, . . . ) {
// The declarations and body of your method / s
// The final statement of this code.} }