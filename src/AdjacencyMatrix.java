
/* AdjacencyMatrix.java - This file creates an adjacency matrix using the provided file containing vertices and edge cases, and then prompts the user in the console to manually check and see if a pair of two vertices are connected or not.
 *
 * BufferedReader - Used for reading the input file
 * FileReader - Used for reading the input file
 * IOException - Throws an exception if the input file cannot be found
 * ArrayList - Used as the storage for the vertices/edges because it can expand without needing to be manually set.
 * HashMap - Used to help index and connect specific edges to vertices
 * Map - Similar to above, used to help with indexing of variables
 * Scanner - Used to read user input so that the user can manually choose two vertices to compare
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AdjacencyMatrix {

    /* readGraph - This method takes and reads the provided file, taking it and adding the vertices to the vertices arraylist, and the edges to the edges arraylist
     *
     * @param file - the string name of the file, used to find the file
     * @param vertices - the arraylist that the method will compile all of the vertices in the file into
     * @param edges - the arraylist that the method compiles all of the edges in the file into
     */
    public static void readFile(String file, ArrayList<String> vertices, ArrayList<String[]> edges){ //edges has String[] to store sublists of the edge 'rows'

        try {
            BufferedReader inputStream = new BufferedReader(new FileReader(file)); //uses bufferedreader to progress through and read the whole file

            String line; //the line it is currently reading
            boolean edgesFound = false; //has it reached the line with "EDGES" on it

            while((line = inputStream.readLine()) != null) { //while  the file still has lines to read from, keep doing this code

                if (line.equals("EDGES")){
                    edgesFound = true;
                    continue; //Had to look this up, but it prevents the loop from continuing and including "EDGES"
                }

                if (edgesFound == false){
                    vertices.add(line); //adds the line that was read to the vertices list
                } else{
                    String[] parts = line.split("\\s"); //Splits the 'row' for the edge values at the space between the variables.
                    edges.add(parts); //adds the edges to the edge arraylist as their own sublists.
                }
            }

        } catch (IOException ioe){ //inputoutput error
            System.out.println("There was an error reading the file");
        }
    }

    /* makeMatrix - As the name implies, this method makes the matrix, using a map to help with indexing the edges of each vertex
     *
     * @param vertices - this is the arraylist containing all vertices mentioned in the text file
     * @param edges - this is an arraylist that contains further lists of all of the edge nodes/objects that are associated with it
     * @param indexes - this is a map that is used to map out the indexes of the edges in relation to their vertices
     * @return matrix - returns the fully assembled and formatted matrix
     */
    public static int[][] makeMatrix(ArrayList<String> vertices, ArrayList<String[]> edges, Map<String, Integer> indexes){ //edges requires String[] to contain sublists. Utilizing a hashmap to access and index the locations of the edges and vertices
        int size = vertices.size();
        int[][] matrix = new int[size][size]; //makes matrix of the size of the number of vertices

        for(int i = 0; i < vertices.size(); i++){
            indexes.put(vertices.get(i), i); //assigns an index value to each vertices value until there are no more.
        }

        for (String[] edge : edges){
            int i = indexes.get(edge[0]);
            int j = indexes.get(edge[1]); //grabs each edge value from each edges list

            matrix[i][j] = 1;
            matrix[j][i] = 1; //if they match either of these, they equal 1
        }

        return matrix;
    }

    /* displayMatrix - This method displays the matrix in its rows and columns to show the relationships in the console
     *
     * @param vertices - this parameter is the arraylist of vertices, used to format the matrix
     * @param matrix - this is the matrix that has been completed, being inserted and used in this method to print all of its values to get a visual representation of what is stored in it
     */
    public static void displayMatrix(ArrayList<String> vertices, int[][] matrix){
        System.out.println("Adjacency Matrix:");
        System.out.println();

        for (int i = 0; i < vertices.size(); i++){ //prints out all of the vertices
            System.out.println(vertices.get(i));
        }

        System.out.println(); //Buffer

        for(int i = 0; i < matrix.length; i++){ //loop checks all i rows, prints all of the edges in the matrix
            System.out.print(vertices.get(i) + ": ");

            for (int j = 0; j < matrix[i].length; j++) { //nested loop, checks all of the 'j' rows for each i row
                System.out.print(matrix[i][j] + " "); //prints the result of the matrix, along with adding spaces for better formatting
            }
            System.out.println(); //Buffer
        }
    }

    /* isConnected - this method uses the assembled matrix and indexes relating to certain variables to check if the two vertices provided by the console/user are connected
     *
     * @param matrix - the fully assembled and formatted matrix that the method uses to check comparisons
     * @param vertex1 - the first vertex that the method will check for to check connections for
     * @param vertex2 - the second vertex that is being compared with vertex1
     * @param indexes - this is a map that is used to map out the indexes of the edges in relation to their vertices
     */
    public static boolean isConnected(int[][] matrix, String vertex1, String vertex2, Map<String, Integer> indexes){ //compares two vertices to see if they are connected

        if(indexes.containsKey(vertex1) == false || indexes.containsKey(vertex2) == false){ //checks to see that both vertices being looked for exist in the map/matrix, if not they are false in connection
            return false;
        }

        return matrix[indexes.get(vertex1)][indexes.get(vertex2)] == 1; //Checks to see if they are connected by checking to see if they produce an edge.
    }

    /* main - this is where the code is conducted and tested, allowing for the user to manually compare two vertices if they want to
     *
     */
    public static void main(String args[]){

        String file = "vertex_edge_list.txt";
        ArrayList<String> vertices = new ArrayList<>();
        ArrayList<String[]> edges = new ArrayList<>();

        boolean looping = false; //allows for testing infinite combo of comparisons without rerunning the program

        Map<String, Integer> indexes = new HashMap<>();

        Scanner scanner = new Scanner(System.in); //scanner for input file/newlines

        readFile(file, vertices, edges); //Reads the graph

        int[][] matrix = makeMatrix(vertices, edges, indexes); //makes a new matrix after reading the values that were inserted in the file

        displayMatrix(vertices, matrix); //displays the matrix

        while (looping == false) {
            System.out.println("Enter the first vertex you want to compare:");
            String vertex1 = scanner.nextLine(); //collects the first vertex

            System.out.println("Enter the second vertex you want to compare:");
            String vertex2 = scanner.nextLine(); //collects the second vertex

            System.out.println("The vertices being connected returns: " + isConnected(matrix, vertex1, vertex2, indexes)); //indicates if two vertices were connected or not with true or false

        }
    }
}
