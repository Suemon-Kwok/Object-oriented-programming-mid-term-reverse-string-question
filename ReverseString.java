/*
Object oriented programming Midterm question 5


Complete the main method in the ReverseString class by using a do while loop to print the reverse characters of "Hello World!" on the console
For example:
Test	Result
ReverseString.main(new String[]{})	!dlroW olleH


Starter code

public class ReverseString
{
    public static void main(String[] args)
    {
       
    }
}
*/
public class ReverseString
{
    public static void main(String[] args)
    {
        String str = "Hello World!";
        int index = str.length() - 1;
        
        // Use a do-while loop to print each character in reverse order
        do {
            System.out.print(str.charAt(index));
            index--;
        } while (index >= 0);
    }
}
