package service;

public class TuitionFeePayment {
    private final double PRICE_PER_UNIT = 1000.00;
    private double balance;
    private double  tuition;
    private double totalTuition;

    public double calculateTuitionFee(int units, double discountRate){
        if(discountRate != 0){
            totalTuition = totalTuition - (totalTuition + PRICE_PER_UNIT);
        }

        return totalTuition;
    }

    public void makePayment(double amount){
        balance = totalTuition - amount;
    }

    public double getPayment(){
     return  getPayment();
    }

    public double getRemainingBalance(){
     return balance;
    }


    public boolean isFullyPaid(){
     return  balance == 0 ? true : false; //Ganito na mag if else of GUI's
    }




}
