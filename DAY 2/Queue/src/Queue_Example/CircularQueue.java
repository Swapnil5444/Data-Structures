package Queue_Example;

import java.util.Scanner;

public class CircularQueue //bounded buffer uses this
{

	int front,rear,MaxSize,queue[],counter;
	int c=0;
    void create_queue(int size)
    {
        MaxSize=size;
        rear=-1;//init as stack starts from 0th index(Array)
        front=0;
        counter=0;
        queue=new int[MaxSize];
    }
    //Enqueue:Entry on queue.
    //in this rear+1 and then new entry taken
    void enqueue(int data)
    {
        rear=(rear+1)%MaxSize;
        queue[rear]=data;
        counter++;
    }
    //is_full:
    // if rear==MaxSize-1 then full 
    boolean is_full()
    {
        return(counter==MaxSize);
    }
    //dequeue:Remove an returns element from front
    //In this front+1 an every dequeue
    int dequeue()
    {
    	int temp = queue[front];
    	front=(front+1)%MaxSize;
    	counter--;
        return(temp);
    }

    //is_empty
    //front>rear then empty
    boolean is_empty()
    {
        return(counter==0);
    }
   
    
    void print_queue()//print queue in FIFO manner means from front to rear
    {
    	if(c<counter) {
        for(int i=front;i<rear;i++)
            System.out.println(queue[i]+",");
    	}
    }
    
    static public void main(String[] args) {
    	
        Queue_Class obj=new Queue_Class();
        Scanner in=new Scanner(System.in);
        System.out.println("Enter size of Queue:");
        int size=in.nextInt();
        int choice=0;
        obj.create_queue(size);
        do
        {
            System.out.print("\nQueue Menu");
            System.out.print("\n----------");
            System.out.print("\n1.Enqueue");
            System.out.print("\n2.Dequeue");
            System.out.print("\n3.Print");
            System.out.print("\n0.Exit");
            System.out.print("\n:");
            choice=in.nextInt();
            switch (choice) {
                case 1:
                    if (!obj.is_full())//not full
                    {
                        System.out.print("\nEnter Data:");
                        int data=in.nextInt();
                        obj.enqueue(data);
                        System.out.print("\n"+data+" enqueued");
                    }
                    else
                        System.out.print("\n Queue Full");
                    break;
                case 2:
                    if (!obj.is_empty())//not empty
                    {
                        System.out.print("\n"+obj.dequeue()+" is dequeued..");
                    }
                    else
                        System.out.print("\n Queue Empty");
                    break;
                case 3:
                    if (!obj.is_empty())//not empty
                    {
                        System.out.print("\nQueue has:\n");
                        obj.print_queue();
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
                case 0:
                    System.out.print("\n Thanks for using the code!!!");
                    break;
                default:
                    System.out.print("\nWrong Choice given.");
                    break;

            }
        }while(choice!=0);
    } 

}

