package game.weekend.interpreter.core;

@SuppressWarnings("serial")
public class InterpException extends Exception {
	public InterpException(String mes, int line, int fromPos, int toPos) {
		super(mes);
		this.line = line;
		this.fromPos = fromPos;
		this.toPos = toPos;
	}

	public final int line;
	public final int fromPos;
	public final int toPos;
}
