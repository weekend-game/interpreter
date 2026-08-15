package game.weekend.interpreter.core;

import java.io.BufferedReader;

import game.weekend.simplelibrary.Loc;

public class WGLInterpreter {

	public WGLInterpreter(BufferedReader inp, IOutput out) throws InterpException {
		this.out = out;
		text = new Text(inp);
		tokenReader = new TokenReader(text);
		commands = new Commands(this, tokenReader);
	}

	public void execute() throws InterpException {
		out.clear();

		Token t;
		do {
			// Sequential reading of lexemes
			t = tokenReader.getToken();
			if (t.type == Token.Type.COMMAND) {
				// For each command, we call the corresponding method of the commands object
				if (t.code == Token.Code.PRINT)
					commands.print_();
				else if (t.code == Token.Code.PRINTLN)
					commands.println_();
				else if (t.code == Token.Code.REM)
					commands.rem_();
			}
		} while (t.code != Token.Code.EOF && !stop);

		if (stop) {
			out.println(Loc.get("execution_interrupted") + ".");
		} else {
			out.println(Loc.get("execution_completed") + ".");
		}
	}

	public void stop() {
		stop = true;
	}

	protected IOutput out;

	private Text text;
	private TokenReader tokenReader;
	private Commands commands;
	private boolean stop = false;
}
