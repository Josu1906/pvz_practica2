package pvz.exceptions;

public NotEnoughSuncoinsException extends CommandExecuteException {

	public NotEnoughSuncoinsException(String message) {
		super(message);
		this.position = position;
	}

	public NotEnoughSuncoinsException(String message, Throwable cause) {
		super(message, cause);
	}
	
}