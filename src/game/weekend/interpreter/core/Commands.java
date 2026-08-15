package game.weekend.interpreter.core;

class Commands {

	protected Commands(WGLInterpreter i, TokenReader tr) {
		inter = i;
		tokenReader = tr;
	}

	/**
	 * Command PRINT
	 * 
	 * @throws InterpException
	 */
	protected void print_() throws InterpException {
		Token t;
		do {
			t = tokenReader.getToken();
			if (t.code == Token.Code.EOL || t.code == Token.Code.EOF)
				return;

			String result = "";
			if (t.type == Token.Type.STRING) {
				result = t.value;
			}
			inter.out.print(result);

			t = tokenReader.getToken();
		} while (t.value.equals(";") || t.value.equals(","));
	}

	/**
	 * Command PRINTLN
	 * 
	 * @throws InterpException
	 */
	protected void println_() throws InterpException {
		print_();
		inter.out.println("");
	}

	/** Command REM */
	protected void rem_() throws InterpException {
		tokenReader.nextLine();
	}

	private WGLInterpreter inter;
	private TokenReader tokenReader;
}
