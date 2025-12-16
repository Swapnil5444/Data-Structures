package Linked_List_Student;

import java.util.LinkedList;
import java.util.Scanner;

class Snode{
	String name;
	int age,rollno;
	String gender;
	
	Snode next;
	Snode(int rollno,String name,String gender,int age){
		this.rollno = rollno;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.next = null;
	}
	void print_SNode()
	{
		 System.out.print("\nRoll no:"+rollno+"\tName:"+name+"\tGender:"+gender+"\tAge:"+age);
	}
}


public class Student_Management_System_Basic 
{
	public static void main(String[] args)
    {
        LinkedList<Snode> StudentList=new LinkedList<>();
        Scanner in= new Scanner(System.in);
        //adding record

        Snode s=new Snode(1,"abcde","male",26);
        StudentList.add(s);
        Snode s1=new Snode(2,"appu","male",16);
        StudentList.add(s1);
        Snode s2=new Snode(3,"appi","female",6);
        StudentList.add(s2);
        Snode s3=new Snode(4,"appa","male",56);
        StudentList.add(s3);
        for(Snode item:StudentList)
        {
        	item.print_SNode();
        }
        //searching
        System.out.println("\nEnter roll number to search:");
        int roll=in.nextInt();
        boolean flag=false;
        for(Snode item:StudentList)
        {
        	if(item.rollno==roll)
        	{
        		System.out.println("\nFound");
        		item.print_SNode();
        		flag=true;
        	}
        }
        if(flag==false) {
        	System.out.println("Roll Number not Found.");
        }
        
    }

	

}
