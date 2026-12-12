/** 
* <p>Takes an unencrypted string or character as input and encrypts it using the Caesar Cypher.
* Will complain if too many or too few inputs are given.
* 
* @param args    the encrypted string or char to be decrypted without needing a known shift and how much to shift the given string
* @author        Didrik Dai
* @version       1.0, 21/02/2025
*/
public class Caesar {

    /** 
     * <p>Calls one of two methods, based on if a single char or a whole string was given, and uses the methods to encrypt the given string or char.
     * Will complain if too many or too few inputs are given.
    */
    public static void main(String[] args) {
        //Initialazion
        int shift = 0; //Initialize the shift
        String unshiftedInput = ""; //Initialize the string

        //Define and check if valid inputs
        try {
            shift = Integer.parseInt(args[0]); //Get shift from args
            unshiftedInput = args[1]; //Get the variable to be shifted from args
        }
        catch (Exception e) { //Complains if inputs are invalid
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
            return; //Stops excecution of the main function
        }

        //Stops code if too many paramaters
        try {
            String tooMany = args[2]; //Check if a arg for index 2 exists
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
            return; //Stops excecution of the main function
        }
        //Code will continue if no args[2] is found
        catch (Exception e) {
        }
        finally {
        }

        //Decides which function to call
        if (unshiftedInput.length() == 1) { //Calls function for char shifting
            char unshiftedChar = unshiftedInput.charAt(0);
            rotate(shift, unshiftedChar); //Overload method -> Calls function for char shifting
        }
        else { //Calls function to shift an entire string
            rotate(shift, unshiftedInput); //Call function to shift input (Will call different one depending on input)
        }
    }


    /**
     * <p>A method to encrypt an entire string using the Caesar Cyhper.
     * <p>It does so by looping through the whole string, and shifts each induvidual letter by the given shift.
     * Using the char characteristics, we can add the shift onto the character to shift it.
     * <p>It will ignore spaces and special characters.
     * 
     * @param input1    the shift user has inputted
     * @param input2    the string user has inputted to encrypt
     * @return          the encrypted string
     */
    public static String rotate(int input1, String input2) {
        //Initialize
        int shift = input1; //Get shift
        String unshiftedString = input2; //Get string to be shifted
        String shiftedString = ""; //This is our encrypted string

        //Will shift the string based on different factors -> Is is a character? Is it uppercase or lowercase?
        for (int i = 0; i < unshiftedString.length(); i++){
            //Will make sure only normal chars are shifted
            if (Character.isLetter(unshiftedString.charAt(i))) {
                //Will make sure to shift uppercase letters
                if (Character.isUpperCase(unshiftedString.charAt(i))) {
                    int splitChar = unshiftedString.charAt(i); //Split one part from string, and convert to int
                    int shiftedInt = (splitChar - 'A' + shift + 26) % 26 + 'A'; //Shift char and wrap around if needed
                    char shiftedChar = (char) shiftedInt; //Convert to char
                    shiftedString = shiftedString + shiftedChar; //Concatinate char into the final string
                }
                //Will make sure to shift lowercase letters
                else {
                    int splitChar = unshiftedString.charAt(i); //Split one part from string, and convert to int
                    int shiftedInt = (splitChar - 'a' + shift + 26) % 26 + 'a'; //Shift char and wrap around if needed
                    char shiftedChar = (char) shiftedInt; //Convert to char
                    shiftedString = shiftedString + shiftedChar; //Concatinate char into the final string
                }
            }
            //Adds unchanged special character to array
            else {
                char shiftedChar = unshiftedString.charAt(i); //Split one part from string, convert to char
                shiftedString = shiftedString + shiftedChar; //Concatinate char into the final string
            }
        }
        System.out.println(shiftedString);
        return shiftedString;
    }
 

    /**
     * <p>A method to encrypt a single character using the Caesar Cyhper.
     * <p>It does so by shifting the given character by the given shift. 
     * Using the char characteristics, we can add the shift onto the character to shift it.
     * <p>Will ignore special characters
     * 
     * @param input1    the shift user has inputted
     * @param input2    the character user has inputted to encrypt
     * @return          the encrypted character
     */
    public static char rotate(int input1, char input2) {
        //Initialize variables
        int shift = input1; //Define the shift
        int unshiftedChar = input2; //Define the char to shift
        char finalChar = 'A'; //The shifted char to return

        //Decide which shift to use -> lowercase and uppercase has different
        if (Character.isLetter(input2)) { //Will make sure only normal chars are shifted
            //Will shift the uppcase letters
            if (Character.isUpperCase(input2)) {
                int shiftedChar = (unshiftedChar - 'A' + shift + 26) % 26 + 'A'; //Shift char, and wrap around if needed
                finalChar = (char) shiftedChar; //Typecast int to char
            }
             //Will shift lowercase letters
            else {
                int shiftedChar = (unshiftedChar - 'a' + shift + 26) % 26 + 'a'; //Shift char, and wrap around if needed
                finalChar = (char) shiftedChar; //Typecast int to char
            }
        }
            
        System.out.println(finalChar);
        return finalChar;
    }
}
    