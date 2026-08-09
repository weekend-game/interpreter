package game.weekend.interpreter;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

import game.weekend.editorlibrary.Editor;
import game.weekend.editorlibrary.Filer;
import game.weekend.editorlibrary.Finder;
import game.weekend.editorlibrary.Replacer;
import game.weekend.simplelibrary.LaF;
import game.weekend.simplelibrary.LastFiles;
import game.weekend.simplelibrary.Loc;
import game.weekend.simplelibrary.Mes;
import game.weekend.simplelibrary.Proper;
import game.weekend.simplelibrary.StatusBar;
import game.weekend.simplelibrary.images.Icons;
import game.weekend.simplelibrary.images.Img;

/**
 * Application.
 */
public class Interpreter {

	/** Application name */
	public static final String APP_NAME = "Interpreter";

	/** Version */
	public static final String APP_VERSION = "00.02";

	/** Date */
	public static final String APP_DATE = "09.08.2026";

	/** Copyright */
	public static final String APP_COPYRIGHT = "(c) Weekend Game on Github.com, 2026";

	/** Purpose */
	public static final String APP_OTHER = "interpreter_of_weekend_game_language";

	/** Path to pictograms */
	public static final String IMAGE_PATH = "/game/weekend/interpreter/images/";

	/** Status bar */
	public static final StatusBar status = new StatusBar();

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

		// Messages
		Mes.setJFrame(frame);

		// Text editor
		editor = new Editor();

		// Output pane
		output = new Output(editor);

		splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, true, editor.getScrollPane(), output.getScrollPane());
		int div = (int) (frame.getHeight() / 2);

		div = Proper.getProperty("Divider", div);
		splitPane.setDividerLocation(div);
		frame.getContentPane().add(splitPane, BorderLayout.CENTER);

		// Keeper of names of the last opened files (five, for example)
		lastFiles = new LastFiles(5);

		// Search in an open file
		Finder finder = new Finder(editor.getPane(), frame, status);

		// Replace in open file
		Replacer replacer = new Replacer(editor.getPane(), frame, status);

		// Working with files
		filer = new Filer(APP_NAME, "wgl", "*.wgl - " + Loc.get("weekend_game_language_source_code_files"), frame,
				editor, lastFiles, finder, replacer, status);

		Runner runner = new Runner(filer, output);

		// Working with menus and toolbars
		act = new Act(this, editor, filer, lastFiles, finder, replacer, runner);

		// Menu
		frame.setJMenuBar(act.getMenuBar());

		// Toolbar
		toolbarOn = Proper.getProperty("ToolbarON", "TRUE").equalsIgnoreCase("TRUE") ? true : false;
		toolbar = act.getToolBar();
		if (toolbarOn)
			frame.getContentPane().add(toolbar, BorderLayout.NORTH);

		// Status bar
		statusbarOn = Proper.getProperty("StatusbarON", "TRUE").equalsIgnoreCase("TRUE") ? true : false;
		statusbar = Interpreter.status.getPanel();
		if (statusbarOn)
			frame.getContentPane().add(statusbar, BorderLayout.SOUTH);

		editor.setAct(act);
		editor.setFiler(filer);
		filer.setAct(act);
		filer.newFile();
		runner.setAct(act);

		LaF.setUpdateComponents(frame, editor.getPopupMenu(), toolbar, statusbar);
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
				if (!filer.saveFileIfNecessary())
					return;

				// and call this method. It will save the settings
				close();
			}
		});

		frame.setIconImage(Img.getImageIcon(Icons.Game).getImage());

		// For ContentPane I set BorderLayout layout manager
		Container cp = frame.getContentPane();
		cp.setLayout(new BorderLayout());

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
	 * Display the toolbar.
	 * 
	 * @param toolbarON true - display, false - do not display
	 */
	public void setTooolbarON(boolean toolbarON) {
		this.toolbarOn = toolbarON;
		if (toolbarOn)
			frame.getContentPane().add(toolbar, BorderLayout.NORTH);
		else
			frame.getContentPane().remove(toolbar);

		frame.setVisible(true);
		Proper.setProperty("ToolbarON", toolbarOn ? "TRUE" : "FALSE");
	}

	/**
	 * Display status bar.
	 * 
	 * @param statusbarOn true - display, false - do not display
	 */
	public void setStatusbarON(boolean statusbarOn) {
		this.statusbarOn = statusbarOn;
		if (statusbarOn)
			frame.getContentPane().add(statusbar, BorderLayout.SOUTH);
		else
			frame.getContentPane().remove(statusbar);

		frame.setVisible(true);
		Proper.setProperty("StatusbarON", statusbarOn ? "TRUE" : "FALSE");
	}

	/**
	 * Close application.
	 * 
	 * Saves everything that needs to be saved for restoration on next startup
	 */
	public void close() {
		Proper.setProperty("Divider", splitPane.getDividerLocation());

		Proper.saveBounds(frame);
		frame.dispose();
		lastFiles.save();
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
	private Editor editor;
	private Output output;
	private JSplitPane splitPane;
	private JToolBar toolbar;
	private JPanel statusbar;
	private Act act;
	private Filer filer;
	private LastFiles lastFiles;

	private boolean toolbarOn;
	private boolean statusbarOn;
}
