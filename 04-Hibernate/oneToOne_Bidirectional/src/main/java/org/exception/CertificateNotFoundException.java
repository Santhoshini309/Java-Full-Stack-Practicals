package org.exception;

public class CertificateNotFoundException extends RuntimeException {
	public CertificateNotFoundException() {
		super("No Certificate");
	}

}
