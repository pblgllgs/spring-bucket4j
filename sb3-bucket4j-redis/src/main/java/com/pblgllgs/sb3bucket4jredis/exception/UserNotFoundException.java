package com.pblgllgs.sb3bucket4jredis.exception;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */

public class UserNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public UserNotFoundException(String string) {
        super(string);
    }
}
