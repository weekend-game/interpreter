package game.weekend.interpreter;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JSeparator;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.UIManager;

import game.weekend.editorlibrary.Editor;
import game.weekend.editorlibrary.Filer;
import game.weekend.editorlibrary.Finder;
import game.weekend.editorlibrary.ITextEditorActs;
import game.weekend.editorlibrary.Replacer;
import game.weekend.simplelibrary.LaF;
import game.weekend.simplelibrary.LastFiles;
import game.weekend.simplelibrary.Loc;
import game.weekend.simplelibrary.Mes;
import game.weekend.simplelibrary.Proper;
import game.weekend.simplelibrary.TypicalActs;

/**
 * Menu bar, context menu and toolbar. And also all Actions that are in the
 * application.
 */
public class Act implements ITextEditorActs {

	/**
	 * Create a menu bar, context menu and toolbar object.
	 * 
	 * @param app       applicateion.
	 * @param editor    editing panel.
	 * @param filer     working with file.
	 * @param lastFiles last opened files.
	 * @param finder    finder.
	 * @param replacer  replacer.
	 * @param laf       LaF.
	 * @param messenger displaying messages.
	 */
	@SuppressWarnings("serial")
	public Act(Interpreter app, Editor editor, Filer filer, LastFiles lastFiles, Finder finder, Replacer replacer,
			Runner runner) {

		this.filer = filer;
		this.lastFiles = lastFiles;

		// Actions can be used both in the menu and in the toolbar, so it is better to
		// create and remember them once in the designer.

		newFile = new TypicalActs.New() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				filer.newFile();
			}
		};
		open = new TypicalActs.Open() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				filer.openFile();
			}
		};
		save = new TypicalActs.Save() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				filer.saveFile();
			}
		};
		saveAs = new TypicalActs.SaveAs() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				filer.saveAsFile();
			}
		};

		exit = new TypicalActs.Exit() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				app.close();
			}
		};

		undo = new TypicalActs.Undo() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				editor.undo();
			}
		};
		redo = new TypicalActs.Redo() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				editor.redo();
			}
		};
		cut = new TypicalActs.Cut() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				editor.cut();
			}
		};
		copy = new TypicalActs.Copy() {
			@Override
			public void actionPerformed(ActionEvent e) {
				editor.copy();
			}
		};
		paste = new TypicalActs.Paste() {
			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				editor.paste();
			}
		};
		selectAll = new TypicalActs.SelectAll() {
			@Override
			public void actionPerformed(ActionEvent e) {
				editor.selectAll();
			}
		};

		find = new TypicalActs.Find() {
			@Override
			public void actionPerformed(ActionEvent e) {
				finder.find();
			}
		};
		findForward = new TypicalActs.FindForward() {
			@Override
			public void actionPerformed(ActionEvent e) {
				finder.findForward();
			}
		};
		findBack = new TypicalActs.FindBack() {
			@Override
			public void actionPerformed(ActionEvent e) {
				finder.findBack();
			}
		};
		replace = new TypicalActs.Replace() {
			@Override
			public void actionPerformed(ActionEvent e) {
				replacer.find();
			}
		};

		toolbarOn = new TypicalActs.ToolbarOn() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JCheckBoxMenuItem i = (JCheckBoxMenuItem) e.getSource();
				app.setTooolbarON(i.isSelected());
			}
		};
		statusbarOn = new TypicalActs.StatusbarOn() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JCheckBoxMenuItem i = (JCheckBoxMenuItem) e.getSource();
				app.setStatusbarON(i.isSelected());
			}
		};

		monoFont = new TypicalActs.MonoFont() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JCheckBoxMenuItem i = (JCheckBoxMenuItem) e.getSource();
				editor.setMonoFont(i.isSelected());
			}
		};
		incFontSize = new TypicalActs.IncFontSize() {
			@Override
			public void actionPerformed(ActionEvent e) {
				editor.changeFontSize(1);
			}
		};
		decFontSize = new TypicalActs.DecFontSize() {
			@Override
			public void actionPerformed(ActionEvent e) {
				editor.changeFontSize(-1);
			}
		};
		defFontSize = new TypicalActs.DefFontSize() {
			@Override
			public void actionPerformed(ActionEvent e) {
				editor.setFontSize(12);
			}
		};

		run = getActRun(filer, runner);
		stop = getActStop(runner);

		about = new TypicalActs.About() {
			public void actionPerformed(ActionEvent actionEvent) {
				String str = "\n" + Interpreter.APP_NAME + "\n" + Loc.get("version") + " " + Interpreter.APP_VERSION
						+ " " + Loc.get("from") + " " + Interpreter.APP_DATE + "\n" + Interpreter.APP_COPYRIGHT + "\n\n"
						+ Loc.get(Interpreter.APP_OTHER) + "\n\n";
				Mes.inf(str, Loc.get("about"));
			}
		};
	}

	/**
	 * Get the application menu.
	 * 
	 * @return the application menu.
	 */
	@SuppressWarnings("serial")
	public JMenuBar getMenuBar() {
		menu = new JMenuBar();

		refreshMenuFile();

		JMenu editMenu = new JMenu(Loc.get("edit"));
		editMenu.add(undo);
		editMenu.add(redo);
		editMenu.add(new JSeparator());
		editMenu.add(cut);
		editMenu.add(copy);
		editMenu.add(paste);
		editMenu.add(new JSeparator());
		editMenu.add(selectAll);
		editMenu.add(new JSeparator());
		editMenu.add(find);
		editMenu.add(findForward);
		editMenu.add(findBack);
		editMenu.add(replace);

		JMenu viewMenu = new JMenu(Loc.get("view"));
		ButtonGroup btgLaf = new ButtonGroup();
		for (UIManager.LookAndFeelInfo lafi : UIManager.getInstalledLookAndFeels()) {
			JMenuItem mi = new JRadioButtonMenuItem();
			mi.setAction(new AbstractAction() {
				{
					putValue(Action.NAME, lafi.getName());
				}

				public void actionPerformed(ActionEvent ae) {
					LaF.setLookAndFeel(lafi.getClassName());
				}
			});
			mi.setSelected(LaF.getLookAndFeel().equals(lafi.getClassName()));
			btgLaf.add(mi);
			viewMenu.add(mi);
		}

		viewMenu.add(new JSeparator());

		JCheckBoxMenuItem i = null;

		i = new JCheckBoxMenuItem(toolbarOn);
		i.setSelected(Proper.getProperty("ToolbarON", "TRUE").equalsIgnoreCase("TRUE") ? true : false);
		viewMenu.add(i);

		i = new JCheckBoxMenuItem(statusbarOn);
		i.setSelected(Proper.getProperty("StatusbarON", "TRUE").equalsIgnoreCase("TRUE") ? true : false);
		viewMenu.add(i);

		viewMenu.add(new JSeparator());

		i = new JCheckBoxMenuItem(monoFont);
		i.setSelected(Proper.getProperty("MonoFont", "TRUE").equalsIgnoreCase("TRUE") ? true : false);
		viewMenu.add(i);

		viewMenu.add(new JSeparator());

		viewMenu.add(incFontSize);
		viewMenu.add(decFontSize);
		viewMenu.add(defFontSize);

		viewMenu.add(new JSeparator());

		ButtonGroup btgLan = new ButtonGroup();

		JMenuItem ru = new JRadioButtonMenuItem();
		ru.setAction(new TypicalActs.LanguageRU());
		ru.setSelected(Loc.getLanguage().equalsIgnoreCase("ru"));
		btgLan.add(ru);
		viewMenu.add(ru);

		JMenuItem en = new JRadioButtonMenuItem();
		en.setAction(new TypicalActs.LanguageEN());
		en.setSelected(Loc.getLanguage().equalsIgnoreCase("en"));
		btgLan.add(en);
		viewMenu.add(en);

		JMenu runMenu = new JMenu(Loc.get("run"));
		runMenu.add(run);
		runMenu.add(new JSeparator());
		runMenu.add(stop);

		JMenu helpMenu = new JMenu(Loc.get("help"));
		helpMenu.add(about);

		menu.add(fileMenu);
		menu.add(editMenu);
		menu.add(viewMenu);
		menu.add(runMenu);
		menu.add(helpMenu);

		return menu;
	}

	/**
	 * Get the application toolbar.
	 * 
	 * @return the application toolbar.
	 */
	@SuppressWarnings("serial")
	public JToolBar getToolBar() {

		JToolBar toolBar = new JToolBar() {
			// Toolbar buttons should not take focus.
			// Otherwise, the text selection in JEditorPane is lost.
			@Override
			protected JButton createActionComponent(Action a) {
				JButton b = super.createActionComponent(a);
				b.setRequestFocusEnabled(false);
				return b;
			}
		};

		toolBar.setRollover(true);
		toolBar.setFloatable(false);

		toolBar.add(newFile);
		toolBar.add(open);
		toolBar.add(save);
		toolBar.addSeparator();
		toolBar.add(cut);
		toolBar.add(copy);
		toolBar.add(paste);
		toolBar.addSeparator();
		toolBar.add(find);
		toolBar.add(findForward);
		toolBar.add(findBack);
		toolBar.add(replace);
		toolBar.addSeparator();
		toolBar.add(run);
		toolBar.add(stop);

		return toolBar;
	}

	public JPopupMenu getPopupMenu() {
		if (popupMenu == null) {
			popupMenu = new JPopupMenu();

			popupMenu.add(newFile);
			popupMenu.add(open);
			popupMenu.add(save);
			popupMenu.add(saveAs);
			popupMenu.add(new JSeparator());
			popupMenu.add(undo);
			popupMenu.add(redo);
			popupMenu.add(new JSeparator());
			popupMenu.add(cut);
			popupMenu.add(copy);
			popupMenu.add(paste);
			popupMenu.add(new JSeparator());
			popupMenu.add(selectAll);
			popupMenu.add(new JSeparator());
			popupMenu.add(find);
			popupMenu.add(findForward);
			popupMenu.add(findBack);
			popupMenu.add(replace);
			popupMenu.add(new JSeparator());
			popupMenu.add(run);
			popupMenu.add(new JSeparator());
			popupMenu.add(stop);
		}

		return popupMenu;
	}

	/**
	 * Create/recreate the File menu.
	 * <p>
	 * After opening a file, Filer adds it to the list of names of the last opened
	 * files (LastFiles) and updates the File menu. Therefore, a separate method is
	 * needed to create/update this menu.
	 */
	@SuppressWarnings("serial")
	public void refreshMenuFile() {
		// If the menu has not yet been created, then I will create it
		if (fileMenu == null) {
			fileMenu = new JMenu(Loc.get("file"));
			menu.add(fileMenu);
		} else
			// Otherwise, I clear all points
			fileMenu.removeAll();

		fileMenu.add(newFile);
		fileMenu.add(open);
		fileMenu.add(save);
		fileMenu.add(saveAs);

		// I get a list of recently opened files
		List<String> list = this.lastFiles.getList();

		// And if there were any
		if (list.size() > 0) {
			// add a separator to the menu
			fileMenu.add(new JSeparator());

			// and a list of open files
			int i = 1;
			for (String name : list)
				fileMenu.add(new TypicalActs.OpenFile(i++, name) {
					@Override
					public void actionPerformed(ActionEvent actionEvent) {
						filer.open(new File(name));
					}
				});
		}

		fileMenu.add(new JSeparator());
		fileMenu.add(exit);
	}

	/**
	 * Activate/deactivate the Cut menu item.
	 * <p>
	 * The Cut menu item is disabled. But if the user selects a text fragment, Cut
	 * should be activated; if the user clears the selection, Cut should be
	 * disabled. This is implemented by a listener on the JEditorPane (see the
	 * Editor constructor, pane.addCaretListener...), which calls this method.
	 * <p>
	 * 
	 * @param enabled true - activate, flase - deactivate the Copy menu item.
	 */
	public void setEnabledCut(boolean enabled) {
		cut.setEnabled(enabled);
	}

	/**
	 * Activate/deactivate the Copy menu item.
	 * <p>
	 * The Copy menu item is disabled. But if the user selects a text fragment, Copy
	 * should be activated; if the user clears the selection, Copy should be
	 * disabled. This is implemented by a listener on the JEditorPane (see the
	 * Editor constructor, pane.addCaretListener...), which calls this method.
	 * <p>
	 * 
	 * @param enabled true - activate, flase - deactivate the Copy menu item.
	 */
	public void setEnabledCopy(boolean enabled) {
		copy.setEnabled(enabled);
	}

	public void setEnabledUndo(boolean enabled) {
		undo.setEnabled(enabled);
	}

	public void setEnabledRedo(boolean enabled) {
		redo.setEnabled(enabled);
	}

	/**
	 * Get Action for "Replace..."
	 * 
	 * @return action for "Replace..."
	 */
	public AbstractAction getReplaceAction() {
		return replace;
	}

	/**
	 * Determine the activity of actions for the program execution mode or for the
	 * original mode.
	 * 
	 * @param arg if true, then an execution mode is set in which a number of
	 *            actions are unavailable, otherwise it is the normal mode.
	 */
	public void setRunMode(boolean arg) {
		if (arg) {
			newFile.setEnabled(false);
			open.setEnabled(false);
			saveOldValue = save.isEnabled();
			save.setEnabled(false);
			saveAs.setEnabled(false);

			cutOldValue = cut.isEnabled();
			cut.setEnabled(false);
			pasteOldValue = paste.isEnabled();
			paste.setEnabled(false);

			replace.setEnabled(false);

			run.setEnabled(false);
			stop.setEnabled(true);
		} else {
			newFile.setEnabled(true);
			open.setEnabled(true);
			save.setEnabled(saveOldValue);
			saveAs.setEnabled(true);

			cut.setEnabled(cutOldValue);
			paste.setEnabled(pasteOldValue);

			replace.setEnabled(true);

			run.setEnabled(true);
			stop.setEnabled(false);
		}
	}

	/**
	 * Get an ImageIcon for the specified icon file name.
	 * 
	 * @param fileName icon file name.
	 * @return ImageIcon for the specified icon file name.
	 */
	private ImageIcon getImageIcon(String fileName) {
		return new ImageIcon(getClass().getResource(Interpreter.IMAGE_PATH + fileName));
	}

	/**
	 * "Run".
	 */
	@SuppressWarnings("serial")
	private AbstractAction getActRun(Filer filer, Runner runner) {
		return new AbstractAction() {
			{
				putValue(Action.NAME, Loc.get("run"));
				putValue(Action.SHORT_DESCRIPTION, Loc.get("run_program"));
				putValue(Action.SMALL_ICON, getImageIcon("run.gif"));
				putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0));
			}

			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				if (filer.saveFileWithoutDialog())
					runner.run();
			}
		};
	}

	/**
	 * "Stop".
	 */
	@SuppressWarnings("serial")
	private AbstractAction getActStop(Runner runner) {
		return new AbstractAction() {
			{
				putValue(Action.NAME, Loc.get("stop"));
				putValue(Action.SHORT_DESCRIPTION, Loc.get("stop_program"));
				putValue(Action.SMALL_ICON, getImageIcon("stop.gif"));
				putValue(Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
				enabled = false;
			}

			@Override
			public void actionPerformed(ActionEvent actionEvent) {
				runner.stop();
			}
		};
	}

	private JMenuBar menu;
	private JMenu fileMenu;
	private JPopupMenu popupMenu;

	private AbstractAction newFile;
	private AbstractAction open;
	private AbstractAction save;
	private AbstractAction saveAs;
	private AbstractAction exit;

	private AbstractAction undo;
	private AbstractAction redo;

	private AbstractAction cut;
	private AbstractAction copy;
	private AbstractAction paste;
	private AbstractAction selectAll;

	private AbstractAction find;
	private AbstractAction findForward;
	private AbstractAction findBack;
	private AbstractAction replace;

	private AbstractAction toolbarOn;
	private AbstractAction statusbarOn;
	private AbstractAction monoFont;
	private AbstractAction incFontSize;
	private AbstractAction decFontSize;
	private AbstractAction defFontSize;

	private AbstractAction run;
	private AbstractAction stop;

	private AbstractAction about;

	private Filer filer;
	private LastFiles lastFiles;

	private boolean cutOldValue, pasteOldValue, saveOldValue;
}
