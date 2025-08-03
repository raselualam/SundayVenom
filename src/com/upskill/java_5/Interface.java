package com.upskill.java_5;

public interface Interface {
	
	public abstract void iColor();
	
	public abstract void iDoor();
	
	public abstract void iWheel();
	
	public abstract void iEngine();

}


/*
(Parent)				   (Keyword) 				(Child)					 (Keyword) 					(GrandChild)
						
Class(0)					extends					 Class(0)		 
Abstract Class(2)			extends					 Class(2-2=0)
Interface(2) 			  	implements				 Class(2-2=0)
Interface(2)				extends					Interface(2)+(2)			implements					Class(4-4=0)
Interface(2) 	  			implements				Abstract Class (2-2=0)
Abstract Class(2) 		 	extends					Interface (2)+(2)   		implements					Class (4-4=0)	
*/


