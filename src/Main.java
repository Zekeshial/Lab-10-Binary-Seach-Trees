import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.concurrent.ThreadLocalRandom;

public class Main {


    /**
     * This method generates a random list of integers
     * @param size the size of the list or how many integers you wish to create
     * @param bound the size of the integers you wish to create or the max value an integer can be. Example is 100 would generate integers from 1-100.
     * @return The list of integers you generated.
     */
    public static ArrayList<Integer> generateRandomList(int size, int bound) {
        ArrayList<Integer> list = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            // nextInt(origin, bound) is inclusive of origin, exclusive of bound
            int randomNum = ThreadLocalRandom.current().nextInt(0, bound +1);
            list.add(randomNum);
        }

        return list;
    }

    /**
     * This returns the mean of a list of integers
     * @param list the list of integers you wish to find the mean on
     * @return the mean
     */
    public static double getAverageSumOfListOfIntegers(ArrayList<Integer> list) {
        int sum = 0;
        for (int i : list) {
            sum += i;
        }
        return BigDecimal.valueOf((double) sum /list.size()).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
    }

    /**
     * This returns the mean of a list of Doubles. The mean is rounded up to the second decimal place
     * @param list the list of doubles you wish to get the mean on
     * @return the mean rounded up on the hundredth decimal place.
     */
    public static double getAverageSumOfListOfDouble(ArrayList<Double> list) {
        double sum = 0;
        for (Double i : list) {
            sum += i;
        }
        return BigDecimal.valueOf((double) sum /list.size()).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
    }

    /**
     * This returns the mean of a list of Doubles. The mean is rounded up to the 10th decimal place.
     * @param list the list of doubles you wish to get the mean on
     * @return the mean rounded up on the hundredth decimal place.
     */
    public static double getAverageSumOfListOfDoubleScale10(ArrayList<Double> list) {
        double sum = 0;
        for (Double i : list) {
            sum += i;
        }
        return BigDecimal.valueOf((double) sum /list.size()).setScale(10, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
    }

    /**
     * This returns the average number of nodes you would need to cross assuming a list is sequential and to find a node you have to check each node sequentially.
     * @param size the size of the list
     * @return the average number of nodes one needs to cross rounded up.
     */
    public static double getAverageNumOfNodesToCrossForEachNode(int size) {

        double totalNumberOfNodesCrossed = BigDecimal.valueOf((double) (size*(size+1)/2)).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
        return BigDecimal.valueOf( totalNumberOfNodesCrossed/size).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
    }


    /**
     * Finds the time to take to find a value in a tree map as a double rounded to the 10th decimal place.
     * @param map The tree map you wish to search
     * @param valueToFind the value you wish to find
     * @return the time it took to find that value as a double rounded to the 10th decimal place.
     */
    public static double findTestTimeForTreeMapOfInteger(TreeMap<Integer, Integer> map, Integer valueToFind) {
        // Start measuring execution time
        long startTime = System.nanoTime();

        map.get(valueToFind);

        // Stop measuring execution time
        long endTime = System.nanoTime();

        // Calculate the execution time in nanoseconds

        return BigDecimal.valueOf((double) (endTime-startTime)/1000000).setScale(10, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
    }

    public static void main() {

        //Creating objects to be used in the code
        Scanner scanner = new Scanner(System.in);
        int userInputMain;
        Random rand = new Random();

        do {
            System.out.println("Enter a digit to proceed with selected options.");
            System.out.println("Quit: 0,\n" +
                    "Test average nodes you need to traverse on random list of numbers based on selected range of digits and total number of digits: 1,\n" +
                    "Test tree Traversal on a random list of numbers based on selected range of digits and total number of digits and a min and max value of your choosing: 2\n" +
                    "To test how long it would take to find value in a random value in a BST vs a TreeMap: 3");
            userInputMain = scanner.nextInt();
            switch (userInputMain) {
                //Used for ending the code
                case 0:
                    break;

                //Testing the average nodes you need to traverse on random list of numbers based on selected range of digits and total number of digits
                case 1:
                    System.out.println("Welcome to the Binary Search Tree info tester?\n" +
                            "In this code you will be promoted to give a number for the max value a range of random number that can be generated and a size of how many numbers to generate. \n" +
                            "An example for the first prompt is 100 would give you a range of 0-100 for random numbers to generate.\n" +
                            "An example for the second prompt is 1000 would generate 1000 numbers.\n" +
                            "It will then add them into a Binary Search Tree and tell you what the height of the tree is.\n" +
                            "It will then repeat this process 10 times for the selected values and give you an average height.\n" +
                            "It will then tell you how many nodes it would take to find a value assuming they were put into a sequential array list\n" +
                            "and you tried to find each number by looking through the whole list.");

                    System.out.println("Give me a number for the largest number that can be generated:");

                    int range = scanner.nextInt();

                    System.out.println("Give me a number for how many numbers you wish to generate: ");
                    int size = scanner.nextInt();

                    int numOfTimesToRun = 10;
                    ArrayList<Integer> listOfHeights = new ArrayList<>(numOfTimesToRun);
                    ArrayList<Double> listOfAverageNodeTraversals = new ArrayList<>(numOfTimesToRun);
                    for (int i = 0; i < numOfTimesToRun; i++) {
                        BinaryTree bt = new BinaryTree();
                        ArrayList<Integer> listOfRandomInteger = generateRandomList(size, range);
                        for(int j: listOfRandomInteger) {
                            bt.insert(j);
                        }
                        double averageNodeTraversals = bt.findAverageNodeTraversal(listOfRandomInteger);
                        System.out.println("Average Node traversal on Tree " + i + ":" + averageNodeTraversals);
                        System.out.println("Height of tree " + i + ":" + bt.heightIterative());
                        listOfHeights.add(bt.heightIterative());
                        listOfAverageNodeTraversals.add(averageNodeTraversals);
                    }
                    System.out.println("Your average height: " + getAverageSumOfListOfIntegers(listOfHeights));
                    System.out.println("Your average time to find a node in a sequential list of your size: " + getAverageNumOfNodesToCrossForEachNode(size));
                    System.out.println("Your average time to find a node a binary search tree of your selected size: " + getAverageSumOfListOfDouble(listOfAverageNodeTraversals));

                    //Testing tree Traversal on a random list based on your size and list of integers
                case 2:
                    System.out.println("Welcome to the random tree traversal section of the program.\n" +
                            "In this code you will be promoted to give a number for the max value a range of random number that can be generated and a size of how many numbers to generate. \n" +
                            "An example for the first prompt is 100 would give you a range of 0-100 for random numbers to generate.\n" +
                            "An example for the second prompt is 1000 would generate 1000 numbers.\n" +
                            "You will then be asked to provide a min and max value to run the traversal to find out if those values exist in your binary tree or not.\n" +
                            "Finally the numbers that exist in your tree will be printed out.");

                    System.out.println("Give me a number for the largest number that can be generated:");

                    int range2 = scanner.nextInt();

                    System.out.println("Give me a number for how many numbers you wish to generate: ");
                    int size2 = scanner.nextInt();

                    ArrayList<Integer> listOfRandomInteger = generateRandomList(size2, range2);
                    BinaryTree bt = new BinaryTree();
                    for(int j: listOfRandomInteger) {
                        bt.insert(j);
                    }

                    System.out.println("Give me a min value you wish to search over the BST.");
                    int low = scanner.nextInt();
                    System.out.println("Give me a max value you wish to search over the BST.");
                    int high = scanner.nextInt();

                    ArrayList<Integer> result = bt.traverseVectorsLowToHigh(low, high);
                    System.out.println("The resulting numbers found in your randomly generated BST are: " + result.toString()+"\n");

                    //Testing how long it would take to find a value in a random tree map and BST given an average of 10 attempts in milliseconds
                case 3:
                    System.out.println("Welcome to the Binary Search Tree info tester?\n" +
                            "In this code you will be promoted to give a number for the max value a range of random number that can be generated and a size of how many numbers to generate. \n" +
                            "An example for the first prompt is 100 would give you a range of 0-100 for random numbers to generate.\n" +
                            "An example for the second prompt is 1000 would generate 1000 numbers.\n" +
                            "It will then add them into a Binary Search Tree and a Tree map and then tell you the average time to find a value in each data structure in a total of 10 attempts.\n");

                    System.out.println("Give me a number for the largest number that can be generated:");
                    int range3 = scanner.nextInt();

                    System.out.println("Give me a number for how many numbers you wish to generate: ");
                    int size3 = scanner.nextInt();

                    //Size of the number of attempts done for the average.
                    int numOfTimesToRun2 = 10;




                    ArrayList<Double> listOfTimesForBST = new ArrayList<>(numOfTimesToRun2);
                    ArrayList<Double> listOfTimesForTree = new ArrayList<>(numOfTimesToRun2);
                    for (int i = 0; i < numOfTimesToRun2; i++) {
                        BinaryTree bt2 = new BinaryTree();
                        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
                        ArrayList<Integer> listOfRandomInteger2 = generateRandomList(size3, range3);

                        for(int j: listOfRandomInteger2) {
                            bt2.insert(j);
                        }

                        int index = 0;
                        for(int k: listOfRandomInteger2) {
                            treeMap.put(index,k);
                            index ++;
                        }

                        int indexRandomValueToFind = rand.nextInt(size3);
                        int randomIntToFind = listOfRandomInteger2.get(indexRandomValueToFind);
                        listOfTimesForBST.add(bt2.findTimeTest(randomIntToFind));
                        listOfTimesForTree.add(findTestTimeForTreeMapOfInteger(treeMap, indexRandomValueToFind));
                    }
                    System.out.println("Your average time to find a value in BST in ms: " + getAverageSumOfListOfDoubleScale10(listOfTimesForBST));
                    System.out.println("Your average time to find a value in TreeMap in ms: " + getAverageSumOfListOfDoubleScale10(listOfTimesForTree));


            }
        } while (userInputMain != 0);









    }
}
