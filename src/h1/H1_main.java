package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben = -100, monEingang = 200;
		int rating = -2; 
	    boolean warnhinweis = true, negativ = false;
	   
	    warnhinweis = false;
	    if (guthaben<0) {
	    	negativ = true; 
	    	if (Math.abs(monEingang) >= Math.abs(guthaben)) {
	    	 rating = rating + 1; }
	    	if (Math.abs(monEingang) < Math.abs(guthaben)) {
	         rating = rating - 1;
	         if (rating < 0) {
	        	 warnhinweis = true; }}}
	    else {
	    	negativ = false;}
        if (guthaben>0) {
        	rating = rating + 3; }
        if (guthaben == 0) {
        	rating = rating + 2; }	  
        System.out.println("negativ = " + negativ);
        System.out.println("rating = " + rating);
        System.out.println("warnhinweis = " + warnhinweis);
 }
}