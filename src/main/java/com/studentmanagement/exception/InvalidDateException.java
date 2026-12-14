// Purpose: Exception thrown when date of birth is in the future.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.exception;

public class InvalidDateException extends RuntimeException {

    public InvalidDateException() {
        super("Ngay sinh khong duoc la ngay trong tuong lai");
    }
}
