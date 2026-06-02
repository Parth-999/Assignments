package service.demo;

public class SinglyLinkedList {

	Node head;
	
	class Node
	{
		int data;
		Node next;
		
		Node(int val)
		{
			data = val;
			next = null;
		}
	}
	
	public SinglyLinkedList()
	{
		head=null;
	}
	
	public void addNode(int val)
	{
		Node a = new Node(val);
		
		if(head==null)
		{
			head=a;
		}
		else
		{
			Node temp = head;
			
			while(temp.next!=null)
			{
				temp = temp.next;
			}
			
			temp.next=a;
		}
	}
	
	public void addByPosistion(int pos , int val)
	{
		Node newNode = new Node(val);
		
		if(pos==1)
		{
			newNode.next = head;
			head=newNode;
		}
		else
		{
			Node temp = head;
			
			for(int i=1 ; temp!=null && i<=pos-2;i++)
			{
				temp=temp.next;
			}
			
			if(temp!=null)
			{
				newNode.next=temp.next;
				temp.next=newNode;
			}
			else
			{
				System.out.println("Cannot add position is out of scope");
			}
		}
	}
	
	public void addAfterNum(int num , int val)
	{
		Node newNode = new Node(val);
		
		if(head.data==num)
		{
			newNode.next = head;
			head = newNode;
		}
		else
		{
			Node temp = head;
			
			while(temp!=null && temp.data!=num)
			{
				temp=temp.next;
			}
			if(temp!=null)
			{
				newNode.next = temp.next;
				temp.next = newNode;
			}
			else
			{
				System.out.println("Cannot found Num");
			}
		}
	}
	
	public void DeleteByValue(int val)
	{
		Node temp = head;
		
		if(head.data==val)
		{
			head = head.next;
			temp.next=null;
		}
		else
		{
			Node prev = null;
			
			while(temp!=null && temp.data!=val)
			{
				prev = temp;
				temp = temp.next;
			}
			
			if(temp!=null)
			{
				prev.next=temp.next;
				temp.next=null;
			}
			else
			{
				System.out.println("Value Not Found");
			}
		}
	}
	
	public void deleteByPosition(int pos)
	{
		Node temp = head;
		
		if(pos==1)
		{
			head=head.next;
			temp.next=null;
		}
		else
		{
			Node prev = null;
			
			for(int i=1 ; temp!=null && i<=pos-1;i++)
			{
				prev = temp;
				temp = temp.next;
			}
			if(temp!=null)
			{
				prev.next=temp.next;
				temp.next=null;
			}
			else
			{
				System.out.println("Position Out of Bounds");
			}
		}
	}
	
	public void displayData()
	{
		if(head==null)
		{
			System.out.println("List is Empty");
		}
		else
		{
			for(Node temp = head; temp!=null ; temp=temp.next)
			{
				System.out.print(temp.data + "------------------>");
			}
			System.out.println("null");
		}
	}
}