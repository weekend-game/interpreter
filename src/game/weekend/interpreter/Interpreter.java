package game.weekend.interpreter;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

import game.weekend.simplelibrary.LaF;
import game.weekend.simplelibrary.Loc;
import game.weekend.simplelibrary.Proper;

/**
 * Application.
 */
public class Interpreter {

	/** Application name */
	public static final String APP_NAME = "Interpreter";

	/** Version */
	public static final String APP_VERSION = "00.01";

	/** Date */
	public static final String APP_DATE = "08.08.2026";

	/** Copyright */
	public static final String APP_COPYRIGHT = "(c) Weekend Game, 2026";

	/** Purpose */
	public static final String APP_OTHER = "interpreter_of_weekend_game_language";

	/**
	 * Create an application. The application frame, objects required for operation,
	 * and frame controls are created.
	 */
	public Interpreter() {
		// Keeper of settings between application sessions
		Proper.read(APP_NAME);

		// Interface language
		Loc.setLanguage(Proper.getProperty("Language", "en"));
		Proper.setProperty("Language", Loc.getLanguage());

		// Application frame
		frame = new JFrame(APP_NAME);
		makeJFrame();

		LaF.setUpdateComponents(frame);
		LaF.setLookAndFeel(LaF.getLookAndFeel());
	}

	/**
	 * Customizing the main application frame.
	 */
	private void makeJFrame() {
		// Do nothing when trying to close the window, but
		frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
		// intercept this event
		frame.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				close();
			}
		});

		// I restore the position and size of the frame that it had in the previous work
		// session
		Proper.setBounds(frame);
	}

	/**
	 * Run application .
	 *
	 * @param args not used.
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				Interpreter bv = new Interpreter();
				bv.getFrame().setVisible(true);
			}
		});
	}

	/**
	 * Close application.
	 * 
	 * Saves everything that needs to be saved for restoration on next startup
	 */
	public void close() {
		Proper.saveBounds(frame);
		frame.dispose();
		Proper.save();
	}

	/**
	 * Get the main application frame.
	 * 
	 * @return main application frame.
	 */
	public JFrame getFrame() {
		return frame;
	}

	private JFrame frame;
}
