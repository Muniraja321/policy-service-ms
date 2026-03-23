package net.javaguides.policyservicems.exceptionhandling;

public class PolicyAlreadyCancelledException extends RuntimeException{

    public PolicyAlreadyCancelledException(String message){
        super(message);
    }
}
