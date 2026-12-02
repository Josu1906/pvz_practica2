package pvz.exceptions;

public InvalidPositionException extends CommandExecuteException {
	
	private Position position;

	public InvalidPositionException(String message, Position position) {
		super(message);
		this.position = position;
	}

	public InvalidPositionException(String message, Position position, Throwable cause) {
		super(message, cause);
		this.position = position;
	}

	public Position getPosition() {
		return this.position;
	}
	
}