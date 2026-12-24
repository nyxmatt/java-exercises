//**This class implements a simple program that will compute the amount of interest earned on
// GHC5293.29 invested at an interest rate of 0.12 per annum. The interest and the value of the
// investment are printed to standard output

public class Interest {

    public static void main(String[] args) {

    double principal = 5293.29;
    double rate = 0.12;

    double interest = principal * rate;
    double valueOfInvestment = principal + interest;

    System.out.println("The interest earned on GHC" +  principal + " is GHC" + interest);
    System.out.println("The value of the investment after a year is GHC" + valueOfInvestment);
    }
}
