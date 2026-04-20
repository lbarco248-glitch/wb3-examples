package com.ProjectMoonFan;

public class ExceptionExample1{
public static void main(String[] args) //throws ArrayIndexOutOfBoundsException
// Throws statement specifies what exceptions should be thrown
    {
    {
        String[] names =
                {"Ezra", "Elisha", "Ian", "Siddalee", "Pursalane", "Sephiroth"};

    try
    {
        String name = names[7];
        System.out.println(name);
    } catch (Exception e)
    {
        e.printStackTrace();
    }
    /* If we only catch the error without the print statement, the console
       will fail to display information regarding the error type
    */

        /* Catch functionally doesn't add anything, but sort of acts as an
           acknowledgement that certain errors may occur. printStackTrace is
           a must to identify WHAT the error is in these instances.
        */
}

}
}