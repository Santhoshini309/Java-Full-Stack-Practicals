package org.exception;

public class TrainerAlreadyExistsException extends RuntimeException {
	public TrainerAlreadyExistsException() {
		super("TRAINER ALREADY PRESENT IN DATABASE");
	}

}
