package asteroids;

public class CustomRuntimeException extends RuntimeException {
	public CustomRuntimeException (String errorMessage) {
		super(errorMessage);
	}
}
