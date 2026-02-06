package ooexamples;

public class StudentRecordDemo {
	public static void main(String[ ] args) {
		StudentRecord David = new StudentRecord();
		David.assignName("David Goggins");
		David.changeScore(70);
		David.changeScore(93);
		David.printName();
		David.printScore();
		StudentRecord Emily = new StudentRecord();
		Emily.assignName("Emily Hope");
		Emily.changeScore(98);
		Emily.changeScore(84);
		Emily.changeScore(94);
		Emily.printName();
		Emily.printScore();	
		StudentRecord Jacob = new StudentRecord();
		Jacob.assignName("Jacob Jones");
		Jacob.changeScore(100);
		Jacob.changeScore(73);
		Jacob.printName();
		Jacob.printScore();
	}
}
