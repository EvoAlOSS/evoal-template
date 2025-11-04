import "definitions" from 'de.evoal.core.constraints';

module 'ackley-data' {
	data:
		@LowerBoundary { boundary := -15.0; inclusive := true; }
		@UpperBoundary { boundary :=  15.0; inclusive := true; }
		quotient real data 'x:0';
	
		@LowerBoundary { boundary := -15.0; inclusive := true; }
		@UpperBoundary { boundary :=  15.0; inclusive := true; }
		quotient real data 'x:1';
		
		quotient real data 'y:0';
}