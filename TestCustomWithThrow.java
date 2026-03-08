public class TestCustomWithThrow {
    public static void main(String[] args) throws CustomException{
        testMethod(5);
        testMethod(-5);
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
