package org.exception;

public class PassportNotAssociatedException extends RuntimeException {
	public PassportNotAssociatedException() {
		super("Person does not have a passport");
	}
}
