import java.util.*;

//Simple banking System very crude and simple
// There is no memory system

public class bankingSystem{
    public static String[] BANK_ACCOUNTS;

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Do you want to create a Bank account with Frazuo Bank of Bears, y or n");
        String bank = input.nextLine();

        if(bank.equalsIgnoreCase("y")){

        BANK_ACCOUNTS = accCreate(input);
        System.out.println(Arrays.toString(BANK_ACCOUNTS));
        
        String ACCESS = accessAcc(input);
        System.out.println("You selected account: " + ACCESS);
    
        int TOTAL = total();
        

        System.out.println("Do you want to make a Deposit or Withdrawl today? D for Deposit W for Withdrawl and F to Forget this and go Home");
        String choice = input.nextLine();

        if(choice.equalsIgnoreCase("d")){

            System.out.println("Your new total is " + deposit(TOTAL, input) + " Have a good day.");
        }

        else if(choice.equalsIgnoreCase("w")){

            System.out.println("Your total now is " + withdrawl(TOTAL,input) + " Have a good day!");
        }

        else{

            System.out.println("Have a good day!");
        }

    }

    else{

        System.out.println("Thank you for no Business have a great day.");
    }


    }
// I want to create method for each banking action
// I will print everything to terminal as I am not comfortable with GUI

    public static String[] accCreate(Scanner input){

    
            System.out.println("One account or Two today, enter 1 for one, 2 for two");

            int res2 = input.nextInt();
            input.nextLine();
            if(res2 == 2){
                    // Intitlizing main Array where accounts will be stored
                    BANK_ACCOUNTS = new String[] {"CHECKING_ACCOUNT", "SAVINGS_ACCOUNT"};
    
                    return BANK_ACCOUNTS;
                }
                else{
    
                    BANK_ACCOUNTS = new String[] {"CHECKING_ACCOUNT"};
    
                    return BANK_ACCOUNTS;
                }

    }

    public static String accessAcc(Scanner input){
        
        if(BANK_ACCOUNTS.length >= 2){
            System.out.println("Which account do you want to access today, Please enter C for checking, S for Savings");
            String acc = input.nextLine();

            if(acc.equalsIgnoreCase("c")){
                return "CHECKING";
            }

            else{
                return "SAVINGS";
            }
        }
        else{

            System.out.println("Accessing accounts... ");
            return "CHECKING";
        }

    }

    public static int total(){

        System.out.println("You currently have, 1000 in your account");
        return 1000;
    }

    public static int deposit(int TOTAL, Scanner input){
        do{

        System.out.println("How much do you want to deposit today?");
        int dep = input.nextInt();
        input.nextLine();

        TOTAL+= dep;

        System.out.println("New total is " + TOTAL);

        System.out.println("Want to make another Deposit today? y or n");
        String rep = input.nextLine();

        if(rep.equalsIgnoreCase("N")){

            return TOTAL;

            
        }
        }while(true); 
    }

    public static int withdrawl(int TOTAL, Scanner input){
        do{

        System.out.println("How much do you want to withdrawl today?");
        int wit = input.nextInt();
        input.nextLine();

        TOTAL-= wit;

        System.out.println("New total is " + TOTAL);
        if(TOTAL <= 0){

            System.out.println("LEAVE THE BANK!, you are at negative money");
            return TOTAL;
        }
        System.out.println("Want to make another Withdrawl today? y or n");
        String rep = input.nextLine();

        if(rep.equalsIgnoreCase("N")){

            return TOTAL;

            
        }
        }while(true); 
    }

}
