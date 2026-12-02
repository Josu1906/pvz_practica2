package pvz.exceptions;

public NotCatchablePositionException extends CommandExecuteException {
	
	private Position position;

	public NotCatchablePositionException(String message, Position position) {
		super(message);
		this.position = position;
	}

	public NotCatchablePositionException(String message, Position position, Throwable cause) {
		super(message, cause);
		this.position = position;
	}

	public Position getPosition() {
		return this.position;
	}
	
}