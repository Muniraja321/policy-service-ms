package net.javaguides.policyservicems.exceptionhandling;

public class InvalidPolicyStateException extends RuntimeException{

    public InvalidPolicyStateException(String message){
        super(message);
    }
}
