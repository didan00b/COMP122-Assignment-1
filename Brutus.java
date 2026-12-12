public class Brutus {
    public static void main(String[] args) {
        //Initialization of variables
        String encryptedString = "Grsczob wo k vyfo cyxq :)"; //Initialize the encrypted string to be decrypted
        StringBuilder encryptedStringB = new StringBuilder(encryptedString); //String to be decrypted (Stringbuilder version)
        String decrypedString = ""; //Initialize the string where decrypted string will be stored
        int cStringLength = encryptedString.length();
        String tooMany = ""; //Will check for too many inputs

        int[] letterCounts = new int[26]; //Initialize array to hold the occurance of letter
        double[] letterFreq = new double[26]; //Initialize array to hold the frequency of letter
        double chiSquared = 0; //Initialize variable to hold lowest value of chi

        //Define and check if valid inputs
        try {
            encryptedString = args[0]; //Get string to be decrypted from args
            }
        catch (Exception e) { //Complains if inputs are invalid
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
            return; //Stops excecution of the main function
        }

        //Stops code if too many paramaters
        try {
            tooMany = args[1]; //Check if a arg for index 2 exists
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
            return; //Stops excecution of the main function
        }
        //Code will continue if no args[2] is found
        catch (Exception e) {
        }
        finally {
        }

        //FINDING THE SHIFT VALUE//
        //Shift once for every letter in the alphabet (that's every single shift tested), and see what the lowest chi is, THAT is our decrypted text
        //Initialize some variables
        int shift = 0; //Initialize our shift
        double newChiValue = 0; //Initialize our second new chi value
        double lowestChiValue = 0;

        //Initiate our first chi value
        letterCounts = count(encryptedStringB.toString()); //Call and get the return value from the occurance method
        letterFreq = frequency(letterCounts, encryptedStringB.toString()); //Call and get the return value from the frequency method
        chiSquared = chiSquared(letterFreq, english); //Call and get the return value from the chiSquared function
        lowestChiValue = chiSquared; //Initialize first lowest chi value

        for (int int1 = 0; int1 < 26; int1++) {
            //Shift the encrypted string by one to get a new chi
            for (int int2 = 0; int2 < cStringLength; int2++) { //Loop through string to shift
                char shiftedChar = encryptedStringB.charAt(int2); //Split char off string

                //Check that it's not special character
                if (Character.isLetter(encryptedStringB.charAt(int2))) {
                    //Will shift uppercase letters
                    if (Character.isUpperCase(encryptedStringB.charAt(int2))) {
                        shiftedChar = (char) ((shiftedChar - 'A' - 1 + 26) % 26 + 'A'); //Shift char by one, and wrap around if neccecary
                        encryptedStringB.setCharAt(int2, shiftedChar); //Concatinate the shifted char into the final string
                    }
                    //Will shift lowercase letters
                    else { 
                        shiftedChar = (char) ((shiftedChar - 'a' - 1 + 26) % 26 + 'a'); //Shift char by one, and wrap around if neccecary
                        encryptedStringB.setCharAt(int2, shiftedChar); //Concatinate the shifted char into the final string
                    }
                }
                //Just adds special character into string without any modification
                else { 
                    encryptedStringB.setCharAt(int2, shiftedChar);
                }
            }

            //Update our chi value
            letterCounts = count(encryptedStringB.toString()); //Call and get the return value from the occurance method
            letterFreq = frequency(letterCounts, encryptedStringB.toString()); //Call and get the return value from the frequency method
            newChiValue = chiSquared(letterFreq, english); //Call and get the return value from the chiSquared function (going to be compared)
            
            
            //Take note of shift when we get a new lowest chi value
            if (lowestChiValue > newChiValue) {
                shift = int1 + 1; //Update the shift
                lowestChiValue = newChiValue; //Update the lowest chi value
            }
        }

        
        //ACTUAL DECIPYHERING PART//
        //Shift the encrypted string by one to get a new chi
            for (int int2 = 0; int2 < cStringLength; int2++) { //Loop through string to decrypt
                char encryptedChar = encryptedString.charAt(int2); //Split char off string
                char decryptedChar = 'a'; //Initialize where to store decryped characters
                
                //Check that it's not special character
                if (Character.isLetter(encryptedString.charAt(int2))) {
                    //Will shift uppercase letters
                    if (Character.isUpperCase(encryptedChar)) {
                        decryptedChar = (char) ((encryptedChar - 'A' - shift + 26) % 26 + 'A'); //Shift entire string by one, and wrap around if neccecary
                        decrypedString = decrypedString + decryptedChar; //Concatinate the shifted char into the final string
                    }
                    //Will shift lowercase letters
                    else { 
                        decryptedChar = (char) ((encryptedChar - 'a' - shift + 26) % 26 + 'a'); //Use shift to decrypt, and wrap around if neccecary
                        decrypedString = decrypedString + decryptedChar; //Concatinate the unshifted char into the final string
                    }
                }
                //Just adds special character into string without any modification
                else { 
                    decrypedString = decrypedString + encryptedChar;
                }
            }
            System.out.println(decrypedString);
        }


    //Frequency of english words
    public static final double[] english = {
        0.0855, 0.0160, 0.0316, 0.0387, 0.1210, 0.0218, 0.0209, 0.0496, 0.0733,
        0.0022, 0.0081, 0.0421, 0.0253, 0.0717, 0.0747, 0.0207, 0.0010, 0.0633,
        0.0673, 0.0894, 0.0268, 0.0106, 0.0183, 0.0019, 0.0172, 0.0011
    };


    //Will count the occurance of each letter in string
    public static int[] count(String input1) {
        //Initialization of variables
        String stringToCount = input1.toLowerCase(); //String to be counted (encrypted) and in lowercase
        int countStart = 97; //This is where lowercase a starts, used to check for what char
        int countEnd = 123; //This is where the last letter ends lowercase Z
        int totalLetters = countEnd - 97; //How many letters to check

        int[] letterCounts = new int[26];  //Array to count the occurance of letters


       //Will iterate through the string, and note the frequency
        for (int int1 = 0; int1 < stringToCount.length(); int1++) {
            int splitChar = stringToCount.charAt(int1); //Split a char off string and covert to int
            countStart = 97; //Reset where to count after each letter checked
            

            //This will count the letter frequency
            if (Character.isLetter(splitChar)) { //Check if it's not a special character
                for (int int2 = 0; int2 < totalLetters; int2++) { //Loop through every single possible letter
                    //Will test if letter matches the ascii code to a spesific letter
                    if (splitChar == countStart) {
                        letterCounts[int2] += 1; //Increment the value in the array
                        break;
                    }
                    //Search for next letter if not anything is found
                    else {
                        countStart++; 
                    }
                }
            } 
        }

        return letterCounts; //Returns the array of frequencies
    }


    //Will calculate the frequency
    public static double[] frequency(int[] letterCounts, String input2) {
        //Initialization of variables
        String stringInput = input2.replaceAll("\\s+",""); //Will remove whitespaces for counting
        double stringLength = stringInput.length(); //Count length

        double[] letterFreq = new double[26];  //Array to count the frequency of letters

        //Will loop through the letterCount array and find frequency for each letter
        for (int i = 0; i < letterCounts.length; i++) {
            double frequency = letterCounts[i] / stringLength; //Calculate the frequency
            letterFreq[i] = frequency; //Append frequency to letterFreq
        }

        return letterFreq;
    }


    //Will calculate the chi squared for the encrypted text
    public static double chiSquared(double[] letterFreq, double[] englishFreq) {
        //Initialization of variables
        double chiSquared = Math.pow((letterFreq[0] - englishFreq[0]), 2) / englishFreq[0]; //Initialize first chi

        //Loop through the arrays and sum each iduvidual chi value to find the sum
        for (int i = 1; i < englishFreq.length; i++) { //Start at once, since we already found first chi squared
            chiSquared = chiSquared + Math.pow((letterFreq[i] - englishFreq[i]), 2) / englishFreq[i]; //Sum the chi value found
        }

        return chiSquared; //Return the chi found    
    }

}


