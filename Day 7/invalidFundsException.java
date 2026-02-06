public class invalidFundsException extends Exception{
    public invalidFundsException(String message){
        super(message);
    }
    public static void main(String[] args)
    {
         try{
            int debitAmount = 5000;

            int accountBalance = 3000;
            if(debitAmount > accountBalance){
                throw new invalidFundsException("Insufficient funds.");
            }
         }
         catch(invalidFundsException e){
            System.out.println(e.getMessage());
         }


    }

}