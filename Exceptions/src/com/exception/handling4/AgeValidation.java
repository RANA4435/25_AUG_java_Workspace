
package com.exception.handling4;

public class AgeValidation {

    public void doAge() {
        System.out.println("Started the age");

        try {
            validateAge();
        }
        catch (InvalideAgeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("End of the age");
    }

    private boolean validateAge() throws InvalideAgeException {

        try {
            int age = 17;

            if (age > 18 && age <= 60) {
                throw new InvalideAgeException(
                    "Age is invalid: " + age
                );
            }

            System.out.println("Age is valid");
            return true;
        }
        catch(InvalideAgeException e) {
        	System.out.println("The age is less");
        	e.printStackTrace();
        }
        finally {
            System.out.println("The age must be 18 or above and below 60");
        }
		return false;
    }
}
