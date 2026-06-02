package test.demo;

import service.demo.SinglyLinkedList;

public class TestSinglyLinkedList {

	public static void main(String[] args) {
		
		SinglyLinkedList lst = new SinglyLinkedList();
		
		lst.addNode(10);
		lst.addNode(20);
		lst.addNode(30);
		lst.addNode(40);
		lst.addNode(50);
		
		lst.displayData();
		
		lst.addAfterNum(20, 0);
		lst.addByPosistion(1, 90);
		
		lst.displayData();
		
		lst.DeleteByValue(50);
		lst.displayData();
		
		
		
		lst.deleteByPosition(5);
		lst.displayData();

	}

}
