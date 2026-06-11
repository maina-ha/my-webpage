import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class MenuExample2 implements ActionListener {
    JFrame f;
    JMenuBar mb;
    JMenu file, edit, help;
    JMenuItem cut, copy, paste, selectAll, save, saveAs;
    JTextArea ta;
    File currentFile = null;

    MenuExample2() {
        f = new JFrame("Text Editor");

        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        selectAll = new JMenuItem("Select All");

        cut.addActionListener(this);
        copy.addActionListener(this);
        paste.addActionListener(this);
        selectAll.addActionListener(this);

        save = new JMenuItem("Save");
        saveAs = new JMenuItem("Save As");

        save.addActionListener(this);
        saveAs.addActionListener(this);

        mb = new JMenuBar();
        file = new JMenu("File");
        edit = new JMenu("Edit");
        help = new JMenu("Help");

        file.add(save);
        file.add(saveAs);

        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        edit.add(selectAll);

        mb.add(file);
        mb.add(edit);
        mb.add(help);

        ta = new JTextArea();
        ta.setBounds(5, 5, 360, 320);

        f.add(ta);
        f.setJMenuBar(mb);
        f.setLayout(null);
        f.setSize(400, 400);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cut) ta.cut();
        if (e.getSource() == copy) ta.copy();
        if (e.getSource() == paste) ta.paste();
        if (e.getSource() == selectAll) ta.selectAll();

        if (e.getSource() == save) {
            if (currentFile != null) {
                saveToFile(currentFile);
            } else {
                saveAsFile();
            }
        }

        if (e.getSource() == saveAs) {
            saveAsFile();
        }
    }

    private void saveToFile(File file) {
        try (FileWriter fw = new FileWriter(file)) {
            fw.write(ta.getText());
            JOptionPane.showMessageDialog(f, "File saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(f, "Error saving file: " + ex.getMessage());
        }
    }

    private void saveAsFile() {
        JFileChooser fc = new JFileChooser();
        int option = fc.showSaveDialog(f);
        if (option == JFileChooser.APPROVE_OPTION) {
            currentFile = fc.getSelectedFile();
            saveToFile(currentFile);
        }
    }

    public static void main(String[] args) {
        new MenuExample2();
    }
}

