public class TestCustomException {
    public static void main(String[] args){
        try { 
            testMethod(5); 
        }

        catch (CustomException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void testMethod(int Pnumber) throws CustomException {
        if(Pnumber <= 0) {
            throw new CustomException("This is a custom exception triggered by a negative number input.");
        }
        else {
            System.out.println("You typed: " + Pnumber);
        }
    }
}
