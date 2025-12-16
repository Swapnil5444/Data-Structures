package Tree_Examples;

import java.util.Scanner;

public class Tree_Class 
{
	Node root;
	
	void insert(Node r,Node n)//r is root,parent is n new node
	{
		if(root==null)//first node
            root=n;
        else
        {
            if(n.data<r.data)//left
            {
                if(r.left==null)
                    r.left=n;
                else
                    insert(r.left,n);//go to left and explore
            }
            else
            {
                if(r.right==null)
                    r.right=n;
                else
                    insert(r.right,n);//go to right and explore
            }

        }
    }

    

void inorder(Node r)
{
    if(r!=null)//LPR
    {
        inorder(r.left);//L
        System.out.print(r.data+",");//P
        inorder(r.right);//R
    }
}

void preorder(Node r)
{
    if(r!=null)//PLR
    {
    	System.out.print(r.data+",");//P
        preorder(r.left);//L
        preorder(r.right);//R
    }
}

void postorder(Node r)
{
    if(r!=null)//LRP
    {
        postorder(r.left);//L
        postorder(r.right);//R
        System.out.print(r.data+",");//P
    }
}

//Count of Nodes
int count_node(Node r)
{
    if(r==null)
        return 0;
    else
        return 1+count_node(r.left)+count_node(r.right);
}

//Count of leaf node
int count_leaf_node(Node r)
{
	if(r==null)
		return 0;
	else if(r.left==null && r.right==null)
		return 1;
	else
		return 1+count_leaf_node(r.left)+count_leaf_node(r.right);
}

//Count of Sum of Node.
int sum_of_node(Node r)
{
	if(r==null)
		return 0;
	else 
		return r.data + sum_of_node(r.left) + sum_of_node(r.right);
}

int count_depth(Node r) {
	if(r==null)
		return 0;
	else
	{
		int length_left=count_depth(r.left);
		int length_right=count_depth(r.right);
		return 1+Math.max(length_left, length_right);
	}
}

public static void main(String[] args) {
    Tree_Class t=new Tree_Class();
    t.insert(t.root,new Node(10));
    t.insert(t.root,new Node(20));
    t.insert(t.root,new Node(5));
    t.insert(t.root,new Node(15));
    t.insert(t.root,new Node(30));
    System.out.print("\nInorder:");
    t.inorder(t.root);//5,10,15,20,30
    System.out.print("\nPreorder:");
    t.preorder(t.root);
    System.out.print("\nPostorder:");
    t.postorder(t.root);
    System.out.print("\nTotal Nodes are:"+t.count_node(t.root));
    System.out.print("\nTotal Leaf are:"+t.count_leaf_node(t.root));
    System.out.print("\nSum of Nodes are:"+t.sum_of_node(t.root));
    System.out.println("\nCount of Depth is:"+t.count_depth(t.root));
    
//    Scanner sc = new Scanner(System.in);
//    Tree_Class list = new Tree_Class();
//    int ch;
//    do
//    {
//        System.out.println("\n\n=====TREE =====");
//        System.out.println("1. INORDER ");
//        System.out.println("2. PREORDER");
//        System.out.println("3. POSTORDER");
//        System.out.println("0. Exit");
//        System.out.print("Enter choice: ");
//         ch = sc.nextInt();
//
//        switch(ch)
//        {
//            case 1:
//                System.out.print("Enter element: ");
//                list.insert_left(sc.nextInt());
//                break;
//
//            case 2:
//                list.delete_left();
//                break;
//
//            case 3:
//                System.out.print("Enter element: ");
//                list.insert_right(sc.nextInt());
//                break;
//
//            case 4:
//                list.delete_right();
//                break;
//
//            case 5:
//                list.print_list();
//                break;
//
//            case 6:
//                System.out.print("Enter key: ");
//                System.out.println(list.search_list(sc.nextInt()) ? "\nFound" : "\nNot Found");
//                break;
//
//            case 7:
//                System.out.print("Enter reference element: ");
//                int ref = sc.nextInt();
//                System.out.print("Enter new element: ");
//                int newel = sc.nextInt();
//                list.insert_after(ref, newel);
//                break;
//
//            case 8:
//                System.out.print("Enter element to delete: ");
//                list.delete_element(sc.nextInt());
//                break;
//
//            case 0:
//                System.out.println("Mission terminated. Exiting… ✨");
//                break;
//
//            default:
//                System.out.println("Invalid choice, boss.");
//        }
//    }while(ch!=0);
//}

   }
}



