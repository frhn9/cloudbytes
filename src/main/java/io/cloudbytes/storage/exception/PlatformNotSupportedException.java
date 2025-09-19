package io.cloudbytes.storage.exception;

public class PlatformNotSupportedException extends RuntimeException {

    public PlatformNotSupportedException(String platform) {
        super(platform + " platform is not supported.");
    }

}
