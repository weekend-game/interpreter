package game.weekend.interpreter.core;

import game.weekend.simplelibrary.Loc;

class Variables {

	protected Variables() {
	}

	protected int getVar(String name) throws InterpException {
		int c = (int) name.toUpperCase().charAt(0);
		if (c < 65 || c > 90) {
			throw new InterpException(
					Loc.get("the_name") + " '" + name + "' " + Loc.get("is_not_a_variable") + ".", 0, 0, 0);
		}
		return var[c - 65];
	}

	protected void setVar(String name, int value) throws InterpException {
		int c = (int) name.toUpperCase().charAt(0);
		if (c < 65 || c > 90) {
			throw new InterpException(
					Loc.get("the_name") + " '" + name + "' " + Loc.get("is_not_a_variable") + ".", 0, 0, 0);
		}
		var[c - 65] = value;
	}

	private int[] var = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
}
