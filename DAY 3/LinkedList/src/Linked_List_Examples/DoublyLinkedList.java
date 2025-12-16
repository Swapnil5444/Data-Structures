package Linked_List_Examples;

import java.util.Scanner;

public class DoublyLinkedList {

	 Dnode root;//single data member
	    //insert_left
	    void insert_left(int data)
	    {
	        Dnode n=new Dnode(data);//created Dnode
	        if(root==null)//not assigned till now
	            root=n;
	        else
	        {
	            n.right=root;//1:   2100
	            root.left=n;//2 root=3400
	            root=n;//3
	        }
	    }
	    void delete_left()
	    {
	    	 if(root==null)//not assigned till now
	             System.out.print("\nList empty");
	         else
	         {
	             Dnode t=root;//1
	             if(root.right==null)//one element only
	                 root=null;
	             else {
	                 root = root.right;//2
	                 root.left = null;//3 should be used iff root exists
	             }
	             System.out.println(t.data+" Deleted");
	         }
	    }
	    void insert_right(int data)
	    {
	        Dnode n=new Dnode(data);//created Dnode
	        if(root==null)//not assigned till now
	            root=n;
	        else
	        {
	           Dnode t=root;//1
	           while(t.right!=null)//2  right most
	               t=t.right;
	           t.right=n;//3
	           n.left=t;
	        }
	    }
	    void delete_right()
	    {
	        if(root==null)//not assigned till now
	            System.out.print("\nList empty");
	        else
	        {
	            Dnode t,t2;
	            t=root;//1
	            while(t.right!=null)//2
	            {
	                t=t.right;
	            }
	            if(t==root)
	                root=null;//manual deletion
	            else
	            {
	            	 t2=t.left;
	            	 t2.right=null;//3
	            }
	           
	            System.out.println(t.data+" Deleted");
	        }
	    }
	    void print_list()
	    {
	        if(root==null)//not assigned till now
	            System.out.print("\nList empty");
	        else {
	            Dnode t;
	            t = root;//1
	            while (t != null)//2
	            {
	                System.out.print("<-|" + t.data + "|->");
	                t = t.right;
	            }
	        }

	    }
	    void print_list_reverse()
	    {
	        if(root==null)//not assigned till now
	            System.out.print("\nList empty");
	        else {
	            Dnode t;
	            t = root;//1
	            while (t.right!= null)//2
	            {
	                t = t.right;
	            }
	            while(t!=null)
	            {
	            	System.out.print("<-|" + t.data + "|->");
	            	t=t.left;
	            }
	        }

	    }
	    
	    static public void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        DoublyLinkedList list = new DoublyLinkedList();
	        int ch;
	        do {
	            System.out.println("\n\n===== LINKED LIST OPS =====");
	            System.out.println("1. Insert Left");
	            System.out.println("2. Delete Left");
	            System.out.println("3. Insert Right");
	            System.out.println("4. Delete Right");
	            System.out.println("5. Print List");
	            System.out.println("6.Print Reverse List");
	            System.out.println("0. Exit");
	            System.out.print("Enter choice: ");
	            ch = sc.nextInt();

	            switch (ch) {
	                case 1:
	                    System.out.print("Enter element: ");
	                    list.insert_left(sc.nextInt());
	                    break;

	                case 2:
	                    list.delete_left();
	                    break;

	                case 3:
	                    System.out.print("Enter element: ");
	                    list.insert_right(sc.nextInt());
	                    break;

	                case 4:
	                    list.delete_right();
	                    break;

	                case 5:
	                    list.print_list();
	                    break;
	                case 6:
	                	list.print_list_reverse();
	                	break;
	                case 0:
	                    System.out.println("Mission terminated. Exiting… ✨");
	                    break;

	                default:
	                    System.out.println("Invalid choice, boss.");
	            }
	        } while (ch != 0);
	    }
}
