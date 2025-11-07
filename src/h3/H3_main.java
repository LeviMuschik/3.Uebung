package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 5, fix = 2, wartend = 2;
		boolean istVoll = false;
	    if (max != fix) {
	       int freiePlätze = max - fix;
	       if (freiePlätze >= wartend) {
	    	   fix = fix + wartend;
	    	   wartend = 0;
	    	   if (freiePlätze == wartend) {istVoll = true;} else {istVoll = false;} }
	       else {
	    	   fix = fix + freiePlätze;
	    	   wartend = wartend - freiePlätze;
	    	   istVoll = true;} }
	    else {
           istVoll = true;}
	    System.out.println("fix = " + fix);
	    System.out.println("wartend = " + wartend);
	    System.out.println("istVoll = " + istVoll);
 }
}