import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    //Testing that you can get the average sum of a list of integers
    @Test
    void getAverageSumOfListOfIntegersTest2() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(20);
        list.add(2);
        list.add(3);
        list.add(15);

        double actual = Main.getAverageSumOfListOfIntegers(list);
        double expected = 9.17;

        assertEquals(expected, actual);
    }

    //Testing the AverageNumOfNodesToCrossForEachNode method to see that it will generate the correct number.
    @Test
    void getAverageNumOfNodesToCrossForEachNode() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(4);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        list.add(5);
        list.add(5);
        double actual = Main.getAverageNumOfNodesToCrossForEachNode(list.size());
        double expected = 4.5;
        assertEquals(expected, actual);
    }



    @Test
    void findTestTimeForTreeMapOfInteger() {
        TreeMap<Integer, Integer> tm = new TreeMap<>();

        int count = 0;
        ArrayList<Integer> list = new ArrayList<>(List.of(55,66,77,88,99,100,88,11,77,55,33,66,44,88));
        for (Integer i : list) {
            tm.put(count, i);
            count ++;
        }

        // Start measuring execution time
        long startTime = System.nanoTime();

        tm.get(77);

        // Stop measuring execution time
        long endTime = System.nanoTime();

        long test2 = endTime - startTime;
        System.out.println(test2);

        // Calculate the execution time in milliseconds
        double answer = BigDecimal.valueOf((double) (endTime-startTime)/1000000).setScale(9, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();


        double test = (double) 5300 /1000000;
        System.out.println(test);
        System.out.println(answer);
    }
}