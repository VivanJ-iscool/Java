/******************************************************************************
Name: Vivan J
Course Code: ICS3U0
Assignment Title: Multi-Way Selection
Date Completed: Sunday, March 2nd

Program Description: A program that calculates both your federal and provincial tax, based on 
your salary bracket and the province you live in. Uses a variety of ifs, else ifs and a switch statement
*******************************************************************************/
import java.util.Scanner; //imports scanner 
public class Decisions_Project
{
	public static void main(String[] args) {
		
		double salary, fed_tax, tax_2, tax_3, tax_4, tax_5, sur_tax, Prov_tax; //initializing decimal vairables to also help calculations
		String name, marginal_rate, sur_rate; //initializing string variable strictly for display
		int Prov_num; //for prompted chioice of province number
		
		Scanner kb = new Scanner(System.in); //initializes scanner
		
		System.out.println("Please state your name: "); //prompts for name
		name = kb.nextLine();//stores name input
		
		System.out.println("State your annual salary: ");//prompts salary
		salary = kb.nextDouble(); //stores salary input
		
		System.out.println("State the number representing the province/territory you reside: \nAlberta- 1\nBritish Columbia- 2\nManitoba- 3\nNew Brunswick- 4\nNewfoundland and Labrador- 5\nNorthwest Territories- 6\nNova Scotia- 7\nNunavut- 8\nOntario- 9\nPrince Edward Island- 10\nQuebec- 11\nSaskatchewan- 12\nYukon- 13\nENTER HERE: "); //prompts province
		Prov_num = kb.nextInt(); //stores province num input
		
		
		//IF AND ELSE IF STATEMENTS:
		
		if (salary <= 11308){ //checks for salary under $11,309
		    marginal_rate = "0%"; //displays marginal tax rate that's 0%
		    fed_tax = (11308 - salary) *0; //basically, zero federal tax
		}
		
		else if (salary <= 54599){ //checks for salary under $54600
		    marginal_rate = "15%"; //displays marginal tax rate that's 15%
		    fed_tax = (salary - 11038) * 0.15; //subtracting your salary from the max amount in the previous bracket, then mutiplies it by marginal tax rate
		}
		
		else if (salary <= 98161){ //checks for salary under $98162
		    marginal_rate = "22%"; //displays marginal tax rate that's 22%
		    tax_2 = 43561 * 0.15; //bracket 2 calculation
            tax_3 = (salary - 54599) * 0.22; //new calculation for this bracket (same calculation with different numbers)
            fed_tax = tax_2 + tax_3; //adds them together for total federal tax
		}
		
		else if (salary <= 146092){ //checks for salary under $146093
		    marginal_rate = "26%"; //displays marginal tax raten that's 26%
		    tax_2 = 43561 * 0.15; //bracket 2 calculation
		    tax_3 = 43562 * 0.22; //bracket 3 calculation
		    tax_4 = (salary - 98161) * 0.26; // new calculation for this bracket (same calculation with different numbers)
		    fed_tax = tax_2 + tax_3 + tax_4; ////adds them together for total federal tax
		}
		
		else { //checks for salary over $146092
		    marginal_rate = "29%"; //displays marginal tax raten that's 29%
		    tax_2 = 43561 * 0.15; //bracket 2 calculation
		    tax_3 = 43562 * 0.22; //bracket 3 calculation
		    tax_4 = 47931 * 0.26; //bracket 4 calculation
		    tax_5 = (salary - 146092) * 0.29; //new calculation for this bracket (same calculation with different numbers)
		    fed_tax = tax_2 + tax_3 + tax_4 + tax_5; //add them together for total federal tax
		};
		
		
	    //SWITCH STATEMENT
	    
	    switch (Prov_num){
	        case 1: //porvince = Alberta
	        case 4: //province = Newfoundland
	        case 10://province = Quebec
	            sur_tax = 0.1; //provincial tax used for calculation
	            sur_rate = "10%"; //display Prov_tax
	            break; //breaks if this isn't the case
	        
	        case 2: //province = British Columbia
	        case 6: //province = Nova Scotia
	        case 9: //province = Prince Edward Island
	            sur_tax = 0.06; //provincial tax used for calculation
                sur_rate = "6%"; //display Prov_tax
                break; //breaks if this isn't the case
            
            case 3: //province = Manitoba
            case 5: //province = Northwest Territories
            case 12://province = Saskatchewan
                sur_tax = 0.11; //provincial tax used for calculation
                sur_rate = "11%"; //display Prov_tax
                break; //breaks if this isn't the case
            
            case 7: //province = Nunavut
            case 11: //province = 
                sur_tax = 0.09; //provincial tax used for calculation
                sur_rate = "9%"; //display Prov_tax
                break; //breaks if this isn't the case
            
            case 8:
                sur_tax = 0.04; //provincial tax used for calculation
                sur_rate = "4%"; //display Prov_tax
                break; //breaks if this isn't the case
           
            case 13:
                sur_tax = 0.07; //provincial tax used for calculation
                sur_rate = "7%"; //display Prov_tax
                break; //breaks if this isn't the case
           
            default: //similar to an else statement
                System.out.println("Invalid province number."); //not a prompted province
                return; //stops program
	    }
                
        Prov_tax = fed_tax * sur_tax; /*calculates complete provincial tax, that uses the previous federal tax
        calculation, multiplied by the new switch statement sur tax*/
        double total_tax = Prov_tax + fed_tax; //calculates final tax to display
            
        /*final print statement with marginal tax, sur tax, final tax, fed and prov tax:*/  System.out.println("\n" + name + "'s marginal tax rate is " + marginal_rate + ", and the sur tax rate is " + sur_rate + "\n" + name + "'s final tax is $" + total_tax + " with provincial tax payable being $" + Prov_tax + " and federal tax being $" + fed_tax);
	    
	
	    
	}
}
