package org.exception;

public class TrainerNotFoundException extends RuntimeException {
	public TrainerNotFoundException() {
		super("TRAINER DOES NOT EXIST IN THE DATABASE");
	}

}
