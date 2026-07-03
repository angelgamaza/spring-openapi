package com.gamaza.examples.springopenapi.exception;

import java.io.Serial;

/**
 * Exception for Not Found cases
 */
public class NotFoundException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -8927335103164793570L;

    public NotFoundException() {
        super("The object was not found");
    }

}
