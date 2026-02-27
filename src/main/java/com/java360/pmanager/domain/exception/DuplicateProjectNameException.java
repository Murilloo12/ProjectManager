package com.java360.pmanager.domain.exception;

import com.java360.pmanager.infrastructure.exception.RequestException;

public class DuplicateProjectNameException extends RequestException {

    public DuplicateProjectNameException(String name) {
        super("ProjectDuplicate", "A project with the name already exists: " + name);
    }
}
