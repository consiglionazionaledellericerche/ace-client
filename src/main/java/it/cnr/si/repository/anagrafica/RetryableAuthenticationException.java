package it.cnr.si.repository.anagrafica;

import feign.RetryableException;

import java.util.Date;

public class RetryableAuthenticationException extends RetryableException {

    public RetryableAuthenticationException(String message, Date retryAfter) {
        super(message, retryAfter);
    }
}
