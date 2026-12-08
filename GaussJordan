import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.lang.Math;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.*;

public class StudentCode {
    public static void main(String[] args) {
        // String[] lines = readStringsFromFile("src/main/java/sample.txt");
        // System.out.println(partA(lines));
        testGaussJordan();
    }

    public static double[][] gaussJordan(double[][] matrix) {
        int i = 0;
        int j = 0;
        while (i < matrix.length) {
            boolean canBeAllZero = true;
            for (int k = i; k < matrix.length; k++) {
                if (matrix[k][j] != 0d) {
                    canBeAllZero = false;
                }
            }
            if (canBeAllZero) {
                j++;
            } else {
                boolean worked = false;
                if (matrix[i][j] == 0d) {
                    for (int k = i + 1; k < matrix.length; k++) {
                        if (matrix[k][j] != 0d) {
                            double[] temp = matrix[i];
                            matrix[i] = matrix[k];
                            matrix[k] = temp;
                        }
                    }
                } else if (matrix[i][j] != 1d) {
                    double toDivide = matrix[i][j];
                    for (int k = j; k < matrix[i].length; k++) {
                        matrix[i][k] = matrix[i][k] / toDivide;
                    }
                } else {
                    for (int l = 0; l < matrix.length; l++) {
                        double toMultiply = matrix[l][j];
                        if (l != i) {
                            for (int k = 0; k < matrix[l].length; k++) {
                                matrix[l][k] = matrix[l][k] - (matrix[i][k] * toMultiply);
                            }
                        }
                    }
                    i++;
                    j++;
                } 
            }
            System.out.println("DONE");
        }
        return matrix;
    }
    
    public static void testGaussJordan() {
        double[][] testMatrix = new double[][] {{-1d, 2d, 6d, 7d, 15d}, {3d, -6d, 0d, -3d, -9d}, {1d, 0d, 6d, -1d, 5d}};
        gaussJordan(testMatrix);
    }

    public static int indexOfItemInStrArray(String[] arr, String item) {
        for (int j = 0; j < 6; j++) {
            if (arr[j].equals(item)) {
                return j;
            }
        }
        return -1;
    }

    public static void print(Object myObject) {
        System.out.println(myObject);
    }

	// below here are just methods to help read input files into Arrays and ArrayLists
	// don't need to modify anything down below!
	// (but add other helper methods if you want!)

    
    public ArrayList<String> myRegex(String stringToCheck, String captureGroup) {
        ArrayList<String> matches = new ArrayList<>();
        Matcher m = Pattern.compile(captureGroup).matcher(stringToCheck);
        while (m.find()) {
            matches.add(m.group());
        }
        return matches;
    }

    public static String[] readStringsFromFile(String fileName) {
        try {
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            int lineCount = 0;

            while (myReader.hasNextLine()) {
                myReader.nextLine();
                lineCount++;
            }
            myReader.close();

            String[] lines = new String[lineCount];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                String data = myReader2.nextLine();
                lines[index] = data;
                index++;
            }
            myReader2.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            String[] dummy = new String[1];
            return dummy;
        }
    }
	
	public static int[] readIntsFromFile(String fileName) {
		try {
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            int lineCount = 0;

            while (myReader.hasNextLine()) {
                myReader.nextLine();
                lineCount++;
            }
            myReader.close();

            int[] lines = new int[lineCount];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                int data = Integer.parseInt(myReader2.nextLine());
                lines[index] = data;
                index++;
            }
            myReader2.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            int[] dummy = new int[1];
            return dummy;
        }
            
    }
	
	public static long[] readLongsFromFile(String fileName) {
		try {
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            int lineCount = 0;

            while (myReader.hasNextLine()) {
                myReader.nextLine();
                lineCount++;
            }
            myReader.close();

            long[] lines = new long[lineCount];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                long data = Long.parseLong(myReader2.nextLine());
                lines[index] = data;
                index++;
            }
            myReader2.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            long[] dummy = new long[1];
            return dummy;
        }
    }

	public static char[][] readCharsFromFileInto2DArray(String fileName) {
        try {
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            int lineCount = 0;

            while (myReader.hasNextLine()) {
                myReader.nextLine();
                lineCount++;
            }
            myReader.close();

            char[][] grid = new char[lineCount][];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                String line = myReader2.nextLine();
				char[] tempRow = new char[line.length()];
				for (int i = 0; i < tempRow.length; i++) {
					tempRow[i] = line.charAt(i);
				}
                grid[index] = tempRow;
                index++;
            }
            myReader2.close();
            return grid;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            char[][] dummy = new char[1][1];
            return dummy;
        }
    }

	public static ArrayList<String> readStringsFromFileIntoArrayList(String fileName) {
        try {
            ArrayList<String> lines = new ArrayList<String>();
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                lines.add(data);
            }
            myReader.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            ArrayList<String> dummy = new ArrayList<String>();
            return dummy;
        }
    }
	
	public static ArrayList<Integer> readIntsFromFileIntoArrayList(String fileName) {
		try {
            ArrayList<Integer> lines = new ArrayList<Integer>();
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                lines.add(Integer.parseInt(data));
            }
            myReader.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            ArrayList<Integer> dummy = new ArrayList<Integer>();
            return dummy;
        }
    }
	
	public static ArrayList<Long> readLongsFromFileIntoArrayList(String fileName) {
		try {
            ArrayList<Long> lines = new ArrayList<Long>();
            File myObj = new File(fileName);
            Scanner myReader = new Scanner(myObj);
            
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                lines.add(Long.parseLong(data));
            }
            myReader.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            ArrayList<Long> dummy = new ArrayList<Long>();
            return dummy;
        }
    }
	
        
}
