package game.weekend.interpreter.core;

public interface IOutput {
	void clear();

	void print(String s);

	void println(String s);

	void error(InterpException e);
}
