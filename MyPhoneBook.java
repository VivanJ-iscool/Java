//MyPhoneBook class object file
import java.io.*;

class MyPhoneBook
{
	int numEntries; //global variables, count number of entries
	String [][] names = new String [100][6]; //store 6 areas of data
	int counter = 0;
	public MyPhoneBook (){
		numEntries = 0;
// 		phoneNumbers = new String [100];
	} // PhoneBook constructor


	public void add (String name, String lastName, String email, String num, String tiktokUser, String gamerTag){
		names [numEntries][0] = name;
		names [numEntries][1] = lastName;
		names [numEntries][2] = email;
		names [numEntries][3] = num;
		names [numEntries][4] = tiktokUser;
		names [numEntries][5] = gamerTag;
		
		numEntries++;
	} // add method


	public String [][] lookUp (String name, String email){
    
    String [][] list;
    list = new String [100][6];
    
    int listTally = 0;
    
    //checking variable to determine lookup type
    if (email.equals("")){
        
        //lookup by first name
        for (int cnt = 0 ; cnt < numEntries ; cnt++){
            
            if (name.equals(names[cnt][0])){
                
                //copy matching row into list array
                for (int infoTally = 0; infoTally < 6; infoTally++){
                    list[listTally][infoTally] = names[cnt][infoTally];
                }
                
                listTally += 1;
            }
        }
    }
    
    //lookup by email
    else{
        
        for (int cnt = 0 ; cnt < numEntries ; cnt++){
            
            if (email.equals(names[cnt][2])){
                
                //copy matching row into list array
                for (int infoTally = 0; infoTally < 6; infoTally++){
                    list[listTally][infoTally] = names[cnt][infoTally];
                }
                
                listTally += 1;
            }
        }
    }
    
    return list; //return matching contacts
    
}
	
	
	public boolean edit (String name, String lastName, String num, String email, String tiktokUser, String gamerTag){
    
    for (int cnt = 0 ; cnt < numEntries ; cnt++){
        
        // find matching first + last name
        if (name.equals(names[cnt][0]) && lastName.equals(names[cnt][1])){
            
            // overwrite editable information
            names[cnt][2] = email;
            names[cnt][3] = num;
            names[cnt][4] = tiktokUser;
            names[cnt][5] = gamerTag;
            return true; // edit successful
        }
    }
    return false; // no match found
}


	public boolean remove (String name, String lastName){

        for (int cnt = 0 ; cnt < numEntries ; cnt++){

            // match BOTH first and last name
            if (name.equals(names[cnt][0]) && lastName.equals(names[cnt][1])){

                // shift rows upward
                for (int cnt1 = cnt + 1 ; cnt1 < numEntries ; cnt1++){
                    for (int infoTally = 0 ; infoTally < 6 ; infoTally++){
                        names[cnt1 - 1][infoTally] = names[cnt1][infoTally];
                    }
                }

                numEntries--;
                return true;
            }
        }

        return false;
    }
	
    
    public String[][] viewAll (){ //simply returns data
        return names;
    }

    public int getSize (){ //allows program to output rows solely with info/data for the view all method
        return numEntries;
    }

    public void write(){
        try{
            PrintWriter output = new PrintWriter(new FileWriter("info.txt"));

            for (int userTally = 0; userTally < numEntries; userTally++){
                for (int infoTally = 0; infoTally < 6; infoTally++){
                    output.println(names[userTally][infoTally]);
                }
            }
            output.close();
        }
        catch (Exception e){
            System.out.println("error");
        }
    }
	
	
    public void read(){
    try{
        BufferedReader input;
        input = new BufferedReader(new FileReader("info.txt"));

        String name;
        name = input.readLine();

        while (name != null){
            String lastName = input.readLine();
            String email = input.readLine();
            String num = input.readLine();
            String tiktokUser = input.readLine();
            String gamerTag = input.readLine();
            
            add(name, lastName, email, num, tiktokUser, gamerTag);
            name = input.readLine();
        }
        
        input.close();
    }

    catch (Exception e){
        System.out.println("error");
    }
}

    
    
}	
	
	
	
	
	
	
	
	