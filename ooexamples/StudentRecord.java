package ooexamples;

public class StudentRecord { 
	public String fullName;
	public int score;
	public void assignName(String name) { fullName = name; } 
	public void changeScore(int newScore ) { score = newScore; }
	public void printName( ) { System.out.println(fullName); }
	public void printScore( ) { System.out.println(score); }
}
