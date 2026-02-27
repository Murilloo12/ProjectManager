package com.java360.pmanager.domain.exception;

import com.java360.pmanager.infrastructure.exception.RequestException;

public class DuplicateMemberEmailException extends RequestException {

    public DuplicateMemberEmailException(String email) {
        super("MemberDuplicateEmail", "A member with the email already exists: " + email);
    }
}
