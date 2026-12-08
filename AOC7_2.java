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
        String[] lines = readStringsFromFile("sample.txt");
        // testGaussJordan();
        partB(lines);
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
                    int countZeros = 0;
                    for (int k = 0; k < matrix.length; k++) {
                        if (matrix[i][k] == 0d) {
                            countZeros++;
                        }
                    }
                    if (countZeros == matrix[i].length - 1) {
                        i++;
                    } else {
                        double largest = 0d;
                        double[] largestRow = new double[0];
                        double[] temp = new double[0];
                        int index = 0;
                        for (int m = i + 1; m < matrix.length; m++) {
                            if (matrix[m][j] != 0d & matrix[m][j] > largest) {
                                index = m;
                                largestRow = matrix[m];
                                largest = matrix[m][j];
                            }
                        }
                        if (largest != 0d) {
                            temp = matrix[i];
                            matrix[i] = matrix[index];
                            matrix[index] = temp;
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

    public static void partB(String[] lines) {
        ArrayList<String> vars = new ArrayList<>();
        for (String line : lines) {
            ArrayList<String> capitals = myRegex(line, "[A-Z]+");
            for (String capital : capitals) {
                if (!vars.contains(capital)) {
                    vars.add(capital);
                }
            }
        }
        double[][] matrixX = new double[lines.length][vars.size()];
        double[][] matrixY = new double[lines.length][vars.size()];
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            ArrayList<String> capitals = myRegex(line, "[A-Z]+");
            ArrayList<String> numbers = myRegex(line, "[0-9]+");
            double[] equationX = new double[vars.size()];
            double[] equationY = new double[vars.size()];
            if (line.contains("at")) {
                String capital = capitals.get(0);
                String x = numbers.get(0);
                String y = numbers.get(1);
                System.out.println(vars.indexOf(capital));
                equationX[vars.indexOf(capital)] = 1;
                equationY[vars.indexOf(capital)] = 1;
                equationX[equationX.length - 1] = Integer.parseInt(x);
                equationY[equationY.length - 1] = Integer.parseInt(y);
                matrixX[i] = equationX;
                matrixY[i] = equationY;
            } else if (line.contains("from")) {
                String c1 = capitals.get(0);
                String c2 = capitals.get(1);
                String x = numbers.get(0);
                String y = numbers.get(1);
                boolean first = true;
                for (int charIndex = 0; charIndex < line.length(); charIndex++) {
                    if (first) {
                        if (line.substring(charIndex, charIndex + 1).equals("-")) {
                            x = "-" + x;
                            first = false;
                        }
                        if (line.substring(charIndex, charIndex + 1).equals("+")) {
                            first = false;
                        }
                    } else {
                        if (line.substring(charIndex, charIndex + 1).equals("-")) {
                            y = "-" + y;
                        }
                    }
                }
                equationX[vars.indexOf(c1)] = 1;
                equationY[vars.indexOf(c1)] = 1;
                equationX[vars.indexOf(c2)] = -1;
                equationY[vars.indexOf(c2)] = -1;
                equationX[equationX.length - 1] = Integer.parseInt(x);
                equationY[equationY.length - 1] = Integer.parseInt(y);
                matrixX[i] = equationX;
                matrixY[i] = equationY;
            } else {
                System.out.println("BETWEEN");
                System.out.println(line);
                String c1 = capitals.get(0);
                String c2 = capitals.get(1);
                String c3 = capitals.get(2);
                equationX[vars.indexOf(c1)] = 1;
                equationY[vars.indexOf(c1)] = 1;
                equationX[vars.indexOf(c2)] = -0.5;
                equationY[vars.indexOf(c2)] = -0.5;
                equationX[vars.indexOf(c3)] = -0.5;
                equationY[vars.indexOf(c3)] = -0.5;
                matrixX[i] = equationX;
                matrixY[i] = equationY;
            }
        }
        matrixX = gaussJordan(matrixX);
        matrixY = gaussJordan(matrixY);
        System.out.println("DONE");
    }

    public static void print(Object myObject) {
        System.out.println(myObject);
    }

	// below here are just methods to help read input files into Arrays and ArrayLists
	// don't need to modify anything down below!
	// (but add other helper methods if you want!)

    
    public static ArrayList<String> myRegex(String stringToCheck, String captureGroup) {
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
