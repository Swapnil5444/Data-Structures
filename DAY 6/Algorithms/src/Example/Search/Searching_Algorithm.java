package Example.Search;

import java.util.Arrays;
import java.util.Scanner;

public class Searching_Algorithm {

	 static int sequential_search(int a[],int key)
	    {
	        int i;
	        for(i=0;i<a.length;i++)
	        {
	            if(key==a[i])
	            {
	                return i;//position where we found the data
	            }
	        }
	        return -1;
	    }

	public static void main(String[] args) {
		 int a[]={11,9,22,5,77,33,88,33};
	        Scanner in=new Scanner(System.in);
	        System.out.println("Enter key:");
	        int key=in.nextInt();
	        int response=sequential_search(a,key);
	        if(response==-1)
	            System.out.println(key+" not found");
	        else
	            System.out.println(key+" found at "+response+" in "+Arrays.toString(a));
	        }
}

