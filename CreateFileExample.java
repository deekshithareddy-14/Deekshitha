package deeks;

import java.io.File;
import java.io.IOException;
public class CreateFileExample
{
public static void main(String[] args)
{
try {
	File file=new File("Tech.txt");
	
	if(file.createNewFile())
{
	System.out.println("File created Successfully");
}
else
{
	System.out.println("File alredy exists");
 
}
}
catch(IOException e)
{
	e.printStackTrace();
}
}
 
}