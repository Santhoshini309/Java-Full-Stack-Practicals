package org.exception;

public class TrainerNotFoundException extends RuntimeException {
	public TrainerNotFoundException() {
		super("TRAINER IS NOT PRESENT IN DATABASE");
	}

}
