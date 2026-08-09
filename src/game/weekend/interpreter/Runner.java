package game.weekend.interpreter;

import game.weekend.editorlibrary.Filer;
import game.weekend.interpreter.core.IOutput;

/**
 * Control of execution by the interpreter.
 */
public class Runner {

	/**
	 * Create an object that controls the execution of the interpreter.
	 * 
	 * @param filer  - file handling object.
	 * @param output - implementation of the IOutput interface for processing
	 *               interpreter messages.
	 */
	public Runner(Filer filer, IOutput output) {
		this.filer = filer;
		this.output = output;
	}

	/**
	 * Set the Act object.
	 */
	public void setAct(Act act) {
		this.act = act;
	}

	/**
	 * "Run".
	 */
	public void run() {
	}

	/**
	 * "Stop".
	 */
	public void stop() {
	}

	private Filer filer;
	private Act act;
	private IOutput output;
}
