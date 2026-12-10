import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.lang.Math;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.*;

public class StudentCode {
    public static void main(String[] args) {
        String[] lines = readStringsFromFile("input.txt");
        char[][] matrix = readCharsFromFileInto2DArray("input.txt");
        // System.out.println(partA(lines));
        partA(lines, matrix);
        partB(lines, matrix);
    }

    public static void partA(String[] lines, char[][] matrix) {
        ArrayList<Integer> horizontalSplits = new ArrayList<>();
        horizontalSplits.add(-1);

        for (int r = 0; r < matrix.length; r++) {
            if (lines[r].equals("")) {
                horizontalSplits.add(r);
            }
        }

        horizontalSplits.add(matrix.length);

        // for (int r = 0; r < matrix.length; r++) {
        //     for (int c = 0; c < matrix[r].length; c++) {
        //         if (matrix[r][c] == '@')

        long result = 1;

        for (int i = 0; i < horizontalSplits.size() - 1; i++) {
            ArrayList<Integer> verticalSplits = new ArrayList<>();
            char[][] toLookAt = Arrays.copyOfRange(matrix, horizontalSplits.get(i) + 1, horizontalSplits.get(i+1));
            for (int c = 0; c < toLookAt[0].length; c++) {
                int count = 0;
                for (int r = 0; r < toLookAt.length; r++) {
                    if (toLookAt[r][c] == '#') {
                        count++;
                    }
                }
                if (count == toLookAt.length) {
                    verticalSplits.add(c);
                }
            }

            ArrayList<char[][]> prisons = new ArrayList<char[][]>();

            for (int prisonIndex = 0; prisonIndex < verticalSplits.size() - 1; prisonIndex++) {
                char[][] focus = new char[toLookAt.length][verticalSplits.get(prisonIndex+1) - verticalSplits.get(prisonIndex) + 1];
                for (int j = 0; j < focus.length; j++) {
                    // System.out.println("COPYING FROM RANGE " + verticalSplits.get(prisonIndex) + "TO " + (verticalSplits.get(prisonIndex + 1) + 1));
                    char[] test = Arrays.copyOfRange(toLookAt[j], verticalSplits.get(prisonIndex), verticalSplits.get(prisonIndex + 1) + 1);
                    focus[j] = test;
                }   
                prisons.add(focus);
            }

            int sum = 0;
            for (char[][] prison : prisons) {
                int[] start = new int[2];
                int[] safety = new int[2];
                for (int r = 0; r < prison.length; r++) {
                    for (int c = 0; c < prison[r].length; c++) {
                        if (prison[r][c] == '@') {
                            start[0] = r;
                            start[1] = c;
                        }
                        if (prison[r][c] == 'S') {
                            safety[0] = r;
                            safety[1] = c;
                        }
                    }
                }
                while (true) {
                    int updated = 0;
                    for (int r = 0; r < prison.length; r++) {
                        for (int c = 0; c < prison[r].length; c++) {
                            if (prison[r][c] == '.') {
                                int invalidMoves = 0;
                                if (prison[r-1][c] == '#') {
                                    invalidMoves++;
                                }
                                if (prison[r+1][c] == '#') {
                                    invalidMoves++;
                                }
                                if (prison[r][c-1] == '#') {
                                    invalidMoves++;
                                }
                                if (prison[r][c+1] == '#') {
                                    invalidMoves++;
                                }
                                if (invalidMoves == 3) {
                                    prison[r][c] = '#';
                                    updated++;
                                }
                            }
                        }
                    }
                    if (updated == 0) {
                        break;
                    }
                }
                System.out.println("flood fill done");
                int moves = 0;
                for (int r = 0; r < prison.length; r++) {
                    for (int c = 0; c < prison[r].length; c++) {
                        if (prison[r][c] != '#') {
                            moves++;
                        }
                    }
                }
                moves--;
                sum = sum + moves;
                printMatrix(prison);
            }
            // System.out.println("b");
            result = result * sum;
        }

        System.out.println(result);
    }

    public static void partB(String[] lines, char[][] matrix) {
        ArrayList<Integer> horizontalSplits = new ArrayList<>();
        horizontalSplits.add(-1);

        for (int r = 0; r < matrix.length; r++) {
            if (lines[r].equals("")) {
                horizontalSplits.add(r);
            }
        }

        horizontalSplits.add(matrix.length);

        // for (int r = 0; r < matrix.length; r++) {
        //     for (int c = 0; c < matrix[r].length; c++) {
        //         if (matrix[r][c] == '@')

        long result = 1;

        for (int i = 0; i < horizontalSplits.size() - 1; i++) {
            ArrayList<Integer> verticalSplits = new ArrayList<>();
            char[][] toLookAt = Arrays.copyOfRange(matrix, horizontalSplits.get(i) + 1, horizontalSplits.get(i+1));
            for (int c = 0; c < toLookAt[0].length; c++) {
                int count = 0;
                for (int r = 0; r < toLookAt.length; r++) {
                    if (toLookAt[r][c] == '#') {
                        count++;
                    }
                }
                if (count == toLookAt.length) {
                    verticalSplits.add(c);
                }
            }

            ArrayList<char[][]> prisons = new ArrayList<char[][]>();

            for (int prisonIndex = 0; prisonIndex < verticalSplits.size() - 1; prisonIndex++) {
                char[][] focus = new char[toLookAt.length][verticalSplits.get(prisonIndex+1) - verticalSplits.get(prisonIndex) + 1];
                for (int j = 0; j < focus.length; j++) {
                    // System.out.println("COPYING FROM RANGE " + verticalSplits.get(prisonIndex) + "TO " + (verticalSplits.get(prisonIndex + 1) + 1));
                    char[] test = Arrays.copyOfRange(toLookAt[j], verticalSplits.get(prisonIndex), verticalSplits.get(prisonIndex + 1) + 1);
                    focus[j] = test;
                }   
                prisons.add(focus);
            }
            int[][][] everyPositionEver = new int[prisons.size()][prisons.get(0).length][prisons.get(0)[0].length];
            for (int prisonIndex = 0; prisonIndex < prisons.size(); prisonIndex++) {
                char[][] prison = prisons.get(prisonIndex);
                for (int r = 0; r < prison.length; r++) {
                    for (int c = 0; c < prison[0].length; c++) {
                        System.out.println(prison[r][c]);
                        if (".@S".indexOf(prison[r][c]) != -1) {
                            everyPositionEver[prisonIndex][r][c] = checkDistance(prison, new int[] {r, c});
                        }
                    }
                }
            }
            
        }

        System.out.println(result);
    }

    public static void printMatrix(char[][] matrix) {
        for (char[] row : matrix) {
            String myString = "";
            for (char col : row) {
                myString = myString + col;
            }
            System.out.println(myString);
        }
    }

    public static void doMove(ArrayList<char[][]> prisonsOld, String move) {
        ArrayList<char[][]> prisons = new ArrayList<>();
        for (char[][] prison : prisonsOld) {
            prisons.add(prison);
        }
        int[][] startPositions = new int[prisons.size()][2];
        int[] target = new int[2];
        int[][][] everyPositionEver = new int[prisons.size()][prisons.get(0).length][prisons.get(0)[0].length];
        int[] upDownLeftRightSums = new int[4];
        for (int i = 0; i < prisons.size(); i++) {
            char[][] prison = prisons.get(i);
            for (int r = 0; r < prison.length; r++) {
                for (int c = 0; c < prison[r].length; c++) {
                    if (prison[r][c] == '@') {
                        startPositions[i] = new int[] {r, c};
                        if (prison[r-1][c] != '#') {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r-1, c});
                            // up
                        } else {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r, c});
                        }
                        if (prison[r+1][c] != '#') {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r+1, c});
                            // down
                        } else {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r, c});
                        }
                        if (prison[r][c-1] != '#') {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r, c-1});
                            // left
                        } else {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r, c});
                        }
                        if (prison[r][c+1] != '#') {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r, c});
                            // right
                        } else {
                            upDownLeftRightSums[0] = upDownLeftRightSums[0] + checkDistance(prison, new int[] {r, c+1});
                        }
                    }
                }
            }
        }

        System.out.println();
    }

    public static int checkDistance(char[][] prisonOld, int[] start) {
        
        char[][] prison = new char[prisonOld.length][prisonOld[0].length];
        
        for (int r = 0; r < prison.length; r++) {
            for (int c = 0; c < prison[r].length; c++) {
                prison[r][c] = prisonOld[r][c];
                if (prison[r][c] == '@') {
                    prison[r][c] = '.';
                }
                if (start[0] == r && start[1] == c) {
                    prison[r][c] = '@';
                }
            }
        }
        while (true) {
            int updated = 0;
            for (int r = 0; r < prison.length; r++) {
                for (int c = 0; c < prison[r].length; c++) {
                    if (prison[r][c] == '.') {
                        int invalidMoves = 0;
                        if (prison[r-1][c] == '#') {
                            invalidMoves++;
                        }
                        if (prison[r+1][c] == '#') {
                            invalidMoves++;
                        }
                        if (prison[r][c-1] == '#') {
                            invalidMoves++;
                        }
                        if (prison[r][c+1] == '#') {
                            invalidMoves++;
                        }
                        if (invalidMoves == 3) {
                            prison[r][c] = '#';
                            updated++;
                        }
                    }
                }
            }
            if (updated == 0) {
                break;
            }
        }
        System.out.println("flood fill done");
        int moves = 0;
        for (int r = 0; r < prison.length; r++) {
            for (int c = 0; c < prison[r].length; c++) {
                if (prison[r][c] != '#') {
                    moves++;
                }
            }
        }
        moves--;
        return moves;
    }

    public static int workBackwards(int x, int initialPlaced) {
        int groupNum = (int) Math.ceil((Math.sqrt(1 + 8 * (x - initialPlaced)) - 1) / 2);
        System.out.println("Group " + groupNum);
        int groupStartingPosition = ((groupNum - 1) * (groupNum) / 2) + initialPlaced;
        int groupLength = ((groupNum) * (groupNum + 1) / 2);
        int positionInGroup = x - groupStartingPosition;
        System.out.println(groupStartingPosition);
        System.out.println(positionInGroup);
        int nextPosition = x - groupLength + 2 * (groupNum - positionInGroup) + 1;
        // if (nextPosition >= groupStartingPosition) {
        //     nextPosition = x - initialPlaced;
        // }
        System.out.println(nextPosition);
        return nextPosition;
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

    public static void print(char[][] myArray) {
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
