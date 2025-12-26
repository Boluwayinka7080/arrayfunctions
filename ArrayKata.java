public class ArrayKata{
    public static int ArrayOfIntegers(int[] numbers){
    int largest = [0];
    for(int count = 0; count < numbers.length; count++){
    if(numbers[count] > largest){
    largest = number[count]
    }
}
    return largest;
}
    
    public static int ArrayOfIntegers2(int[] numbers){
    int smallest = [0];
    for(int count = 0; count < numbers.length; count++){
    if(numbers[count] < smallest){
    smallest = number[count]
    }
}
    return smallest;
}


    public static int sumOfArrayIntegers(int[] numbers){
    int sum = 0;
    for(int count = 0; count < numbers.length ; count++){
    sum += numbers[count];
}
    return sum;
}


    public static int sumOfEvenArrayIntegers(int[] numbers){
    int sum = 0;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 == 0){
    sum += numbers[count];
}
    }
    return sum;
}

    public static int sumOfOddArrayIntegers(int[] numbers){
    int sum = o;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 != 0){
    sum += numbers[count]
    }
}
    return sum;

}


    public static int noOfOddNumbers(int[] numbers){
    int counter = o;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 == o){
    counter++
    }
}
    return counter;
}

    public static int noOfEvenNumbers(int[] numbers){
    int counter = o;
    for(int count = 0; count < numbers.length ; count++){
    if(numbers[count] % 2 != o){
    counter++
    }
}
    return counter;
}
    
    public static int range(int[] numbers){
    int largest = [0];
    int smallest = [0];
    for(int count = 0; count < numbers.length; count++){
    if(numbers[count] > largest){
    largest = number[count];
    }
}
    for(int count = 0; count < numbers.length; count++){
    if (numbers[count] < smallest){
    smallest = numbers[count];
    }
}
    return largest;
    return smallest;
}


    public static int evenNumbers(int[] numbers){
    int number = [0];
    for(int count = 0;count < numbers.length ; count++){
    if(numbers[count] % 2 == 0){
    number = numbers[]count;
}    
    }
    return number;
}

    public static int oddNumbers(int[] numbers){
    int number = [0];
    for(int count = 0;count < numbers.length ; count++){
    if(numbers[count] % 2 != 0){
    number = numbers[]count;
}    
    }
    return number;
}

    public static int squareNumber(int[] numbers){
    for(int count = 0; count < numbers.length ; count++){
    int square[] = numbers * numbers;
    }
    return square;
}
    
}
