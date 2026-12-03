//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input=new Scanner(System.in);

//1.Write a program to find all of the longest word in a given dictionary.
//Example:  {"cat", "dog", "red", "is", "am" }
//Expected  Output:  "cat", "dog", "red"

    System.out.println("1-..............................................");
    String[] word1 = {"cat", "dog", "red", "is", "am"};
    int longest = 0;
    for (int count1 = 0; count1 < word1.length; count1++) {
        if (word1[count1].length() > longest) {
            longest = word1[count1].length();
        }
        if(word1[count1].length() == longest){
            System.out.print("\""+word1[count1]+"\""+",");
        }
    }
//................................................................................
//2. Write a program that displays the number of occurrences of an element in the array.
//Original Array:  [1,1,1,3,3,5]
//Expected Output:  3 occurs 2 times
// 1 occurs 3 times
// 9 occurs 0 time

    System.out.println("\n2-..............................................");
    int[] numberOccurs1 = {1, 1, 1, 3, 3, 5};
    int countOfOcc = 0;
    System.out.print("Enter number: ");
    int sumOcc = input.nextInt();
    for (int nO : numberOccurs1) {
        if (nO == sumOcc) {
            countOfOcc++;
        }
    }System.out.println(sumOcc + " occurs " + countOfOcc + " times");

//................................................................................
//3.Write a program to find the k largest elements in a given array.
// Elements in the array can be in any order.
//Original Array:  [1,4, 17, 7, 25, 3, 100]
//Expected Output:  3
//elements of the said array are:  100 25 17

    System.out.println("\n3-..............................................");
    int[] arrayK = {1, 4, 17, 7, 25, 3, 100};
    System.out.print("Enter k value: ");
    int kValue = input.nextInt();
    System.out.print(kValue+" largest elements of the said array are: ");
    for (int count2 = 0; count2 < kValue; count2++) {
        int largest1 = 0, indexNum = 0;
        for (int count3 = 0; count3 < arrayK.length; count3++) {
            if (arrayK[count3] > largest1) {
                largest1 = arrayK[count3];
                indexNum = count3;
            }
        }
        System.out.print(largest1 + " ");
        arrayK[indexNum] = 0;
    }

//................................................................................
//4. Create a method to reverse an array of integers.
//Implement the method without creating a new array.
//Original Array:  [5,4,3,2,1]
//Expected Output:  Reversed Array:  12345

    System.out.println("\n4-..............................................");
    ArrayList<Integer> array=new ArrayList<Integer>();
    array.add(5);
    array.add(4);
    array.add(3);
    array.add(2);
    array.add(1);
    System.out.println("Original Array: "+array);
    System.out.print("Reversed Array: ");
    reversArray(array);

//................................................................................
//5. Write a menu driven Java program with following option:
//1. Accept elements of an array
//2. Display elements of an array
//3. Search the element within array
//4. Sort the array
//5. To Stop
// the size of the array should be entered by the user.

    System.out.println("\n5-..............................................");
    System.out.print("Enter array size: ");
    int arraySize = input.nextInt();
    int[] arrayNum = new int[arraySize];
    int enterChoice;
    do {
        System.out.println("\nMenu driven Java program : " +
                "\n1. Accept elements of an array" +
                "\n2. Display elements of an array" +
                "\n3. Search the element within array" +
                "\n4. Sort the array" +
                "\n5. To Stop");
        enterChoice = input.nextInt();
        switch (enterChoice) {
            case 1:
                for (int addArray = 0; addArray < arrayNum.length; addArray++) {
                    System.out.print("Enter number in array: ");
                    arrayNum[addArray] = input.nextInt();
                    System.out.println("Done add");
                }
                break;
            case 2:
                System.out.print("Array: ");
                for (int i = 0; i <= arrayNum.length - 1; i++) {
                    System.out.print(arrayNum[i] + " ");
                }
                break;
            case 3:
                System.out.print("Enter number you wont search it: ");
                int search = input.nextInt();
                int numFound = 0;
                for (int nF : arrayNum) {
                    if (nF == search) {
                        numFound++;
                    }
                }
                if (numFound > 0) {
                    System.out.println("(" + search + ")" + " Found number");
                } else {
                    System.out.println("(" + search + ")" + " Not found number");
                }
                break;
            case 4:
                for(int i = 0 ; i < arrayNum.length;i++) {
                    for (int j = i + 1; j < arrayNum.length; j++) {
                        if (arrayNum[i] > arrayNum[j]) {
                            int temp = arrayNum[i];
                            arrayNum[i] = arrayNum[j];
                            arrayNum[j] = temp;
                        }
                    }
                }
                System.out.print(Arrays.toString(arrayNum)+" Done sort array");
                break;
            case 5:
                break;
            default:
                System.out.print("Not found choice");
        }
    } while (enterChoice !=5);

//................................................................................
//6. Create a method that generates a random number within a given range.
//Allow the user to specify the range and call the method to display random numbers.
//Hint: use Random class

    System.out.println("\n6-..............................................");
    System.out.print("Enter the minimum value of the range: ");
    int startNum = input.nextInt();
    System.out.print("Enter the maximum value of the range: ");
    int endNum = input.nextInt();
    System.out.print("Enter the number of random numbers to generate: ");
    int randNum = input.nextInt();
    System.out.print(randNum+" Random  numbers within the specified range: ");
    for (int count1 = 0; count1 < randNum; count1++) {
        System.out.print(randomNumber(startNum, endNum)+" - ");
    }

//................................................................................
//7. Write a program that checks the strength of a password.
//Create a method that evaluates a password based on
//criteria like length, inclusion of special characters, and uppercase/lowercase letters.

    System.out.println("\n7-..............................................");
    System.out.print("Enter password: ");
    String password1=input.nextLine();
    String password=input.nextLine();
    int totalScore = checkLength(password)
            + checkSpecialCharacters(password)
            + checkUpperCaseLowerCase(password);

    if (totalScore >= 8) {
        System.out.println("Password is strong.");
    } else if (totalScore >= 5) {
        System.out.println("Password is moderately strong.");
    } else {
        System.out.println("Password is weak.");
    }

//................................................................................
//8.Create a method that generates the Fibonacci sequence up to a specified number of terms.
//Hint: The Fibonacci sequence is a mathematical sequence of numbers
//that starts with 0 and 1, and each subsequent number in
//the sequence is the sum of the two preceding ones.

    System.out.println("\n8-..............................................");
    System.out.print("Enter the number of Fibonacci terms to generate: ");
    int numberF= input.nextInt();
    System.out.print("Fibonacci sequence with "+numberF+" terms:   ");
    fibonacci(numberF);
    System.out.println("\n..............................................");

}

//4-method..........................................................
static void reversArray(ArrayList<Integer> array){
    for(int count5=array.size()-1;count5>=0;count5--){
        System.out.print(array.get(count5));
    }
}

//6-method..........................................................
static int randomNumber(int startNum,int endNum){
    Random rand=new Random();
    return rand.nextInt(startNum,endNum);
}

//7-method..........................................................
static int checkLength(String password) {
    if (password.length() >= 8) {
        return 3;
    } else if (password.length() >= 6) {
        return 2;
    } else {
        return 0;
    }
}
static int checkSpecialCharacters(String password) {
    if (password.matches(".*[!@#$%^&*].*")) {
        return 2;
    } else {
        return 0;
    }
}
static int checkUpperCaseLowerCase(String password) {
    if (password.matches(".*[A-Z].*") && password.matches(".*[a-z].*")) {
        return 3;
    } else {
        return 0;
    }
}

//8-method..........................................................
static void fibonacci(int numberF) {
    int firstNum = 0, secondNum = 1;
    for (int countF = 0; countF < numberF; countF++){
        System.out.print(firstNum + " ");
        int next = firstNum + secondNum;
        firstNum = secondNum;
        secondNum = next;
    }
}