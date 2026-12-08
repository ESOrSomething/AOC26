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
        String[] lines = """
        Seed: cnksbfmp
Password start: 1315
Password length: 16""".split("\n");
        partA(lines);
        partB(lines);
    }

    public static void partA(String[] lines) {
        String seed = lines[0].split(": ")[1];
        int start = Integer.parseInt(lines[1].split(": ")[1]);
        int len = Integer.parseInt(lines[2].split(": ")[1]);

        int i = 1;
        while (seed.length() < start + len) {
            String toAdd = new StringBuilder(seed.substring(i - 1, 2 * i - 1)).reverse().toString();
            seed = seed + toAdd;
            i++;
            // System.out.println(seed);
        }
        System.out.println(seed.length());
        String result = seed.substring(start - 1, start - 1 + len);
        System.out.println(result);
    }

    public static void partB(String[] lines) {
        String seed = lines[0].split(": ")[1];
        long start = (long) (Integer.parseInt(lines[1].split(": ")[1])) + 100000000000000L;
        int len = Integer.parseInt(lines[2].split(": ")[1]);

        System.out.println();
        
        System.out.println("ABCDACBADCBCADDABCA");
        workBackwards(5L, 4);

        int i = 1;
        long chars = (long) seed.length();

        int initialPlaced = seed.length();

        String password = "";

        System.out.println("BUILT STRING");

        for (int j = 0; j < len; j++) {
            long character = (long) j + start;
            while (character > seed.length()) {
                // System.out.println("INITIAL PLACED: " + initialPlaced);
                character = workBackwards((long) character, initialPlaced);
                // System.out.println();
            }
            // System.out.println("CHARACTER " + character);
            password = password + seed.substring((int) character - 1, (int) character);
        }
        System.out.println("PASSWORD");
        System.out.println(password);

        // System.out.println(seed.length());
        // String result = seed.substring(start - 1, start - 1 + len);
        // System.out.println(result);

    }

    public static long workBackwards(long x, int initialPlaced) {
        int groupNum = (int) Math.ceil((Math.sqrt(1 + 8 * (x - initialPlaced)) - 1) / 2);
        // System.out.println("Group " + groupNum);
        long groupStartingPosition = (long) ((groupNum - 1) * (groupNum) / 2) + initialPlaced;
        long groupLength = (long) ((groupNum) * (groupNum + 1) / 2);
        long endOfGroup = (long) ((groupNum) * (groupNum + 1) / 2) + initialPlaced;
        int positionInGroup = (int) (endOfGroup - x);
        // System.out.println(groupStartingPosition);
        // System.out.println(positionInGroup);
        long nextPosition = (long) groupNum + (positionInGroup);
        // if (nextPosition >= groupStartingPosition) {
        //     nextPosition = x - initialPlaced;
        // }
        // System.out.println(nextPosition);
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
