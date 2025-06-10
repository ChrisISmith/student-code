/*

Original (Denormalized) Data
Username	Password       Name   		Address,                             		Address Type  	Tax Amount     	Biography
 walti       	12345 		Walt    	410 Scott Drive Pittsburgh, PA       		Primary            	3.0        		Instructor at Tech Elevator
 oliver        	2342		Oliver 	 	410 Scott Drive Pittsburgh, PA       		Secondary          	3.0        		Cat that interrupts class
 swifty     	abc12		Taylor    	55 House Road New York, NY    				Primary            	4.0        		Aspiring comedian

*/

/*
	1NF "First Normal Form" 
	- Make information discrete in separate columns.
	- Add keys (primary keys)
	
	- Separate Address column into House Number, Street, City, State
	- Add PersonId and AddressId

PersonId	AddressId	Username	Password       Name   		House Number  	Street			City		State          Address Type  	Tax Amount     	    Biography
1 				1		walti       	12345 		Walt    	410 			Scott Drive 	Pittsburgh   PA       		Primary            	3.0        		Instructor at Tech Elevator
2 				1		oliver        	2342		Oliver 	 	410 			Scott Drive 	Pittsburgh   PA       		Secondary          	3.0        		Cat that interrupts class
3 				2		swifty     		abc12		Taylor    	55 				House Road  	New York	 NY    			Primary            	4.0        		Aspiring comedian

*/

/*
	2NF "Second Normal Form"
	- Eliminate partial dependencies
	
	- Separate into Person and Address tables
	- Add associative table PERSON_ADDRESS
	
			PERSON TABLE
 PK
PersonId	Username	  Password      Name   		Biography
1 			walti       	12345 		Walt    	Instructor at Tech Elevator
2 			oliver        	2342		Oliver 	 	Cat that interrupts class
3 			swifty     		abc12		Taylor    	Aspiring comedian


			ADDRESS TABLE
  PK
AddressId	House Number  	Street			City		State    	State Tax Amount    
1					410 			Scott Drive 	Pittsburgh   PA            	3.0      
2					55 				House Road  	New York	 	 NY            	4.0 
3					123 			Tech Elev Rd	Philadelphia PA			   		  3.0		


			PERSON_ADDRESS
	 ---- PK --		
	|          |
   FK		   FK
PersonId	AddressId		Address Type
1					1						Primary
2					1						Secondary
3					2						Primary
*/


/*
	3NF - Third Normal Form
	- Remove transitive dependencies
	
	- Isolate the State Abbreviation into its own table and move the Tax Amount into that table
	
	-- Extra Normalization. Isolate Address Types into their own table


			PERSON TABLE
 PK
PersonId	Username	  Password      Name   		Biography
1 			walti       	12345 		Walt    	Instructor at Tech Elevator
2 			oliver        	2342		Oliver 	 	Cat that interrupts class
3 			swifty     		abc12		Taylor    	Aspiring comedian


			ADDRESS TABLE
  PK													 FK
AddressId	House Number  	Street			City		State   
1			410 			Scott Drive 	Pittsburgh   PA      
2			55 				House Road  	New York	 NY      
3			123 			Tech Elev Rd	Philadelphia PA


			STATE TABLE
 PK
State		Tax Amount
PA			3.0 
NY  		4.0 

			PERSON_ADDRESS
	 ---- PK --		
	|          |
   FK		   FK			FK
PersonId	AddressId		Address Type Id
1			1								1
2			1								2
3			2								1


	ADDRESS_TYPES
	PK
AddressTypeId	AddressTypeName
1				Primary
2				Secondary
*/

