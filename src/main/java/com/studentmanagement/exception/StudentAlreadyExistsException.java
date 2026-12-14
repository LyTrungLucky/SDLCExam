// Purpose: Exception thrown when CCCD already exists.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.exception;

public class StudentAlreadyExistsException extends RuntimeException {

    public StudentAlreadyExistsException(String cccd) {
        super("CCCD da ton tai: " + cccd);
    }
}
