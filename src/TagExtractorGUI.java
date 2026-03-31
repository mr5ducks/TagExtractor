import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.Map;
import java.util.Set;
public class TagExtractorGUI extends JFrame {
    private JTextArea outputArea;
    private JLabel fileLabel;
    private File textFile = null;
    private File stopFile = null;
    public TagExtractorGUI() {
    setTitle("Tag / Keyword Extractor");
    setSize(700, 500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
    JPanel topPanel = new JPanel();
    JButton loadTextBtn = new JButton("Load Text File");
    JButton loadStopBtn = new JButton("Load Stop Words");
    JButton processBtn = new JButton("Extract Tags");
    JButton saveBtn = new JButton("Save Output");
    topPanel.add(loadTextBtn);
    topPanel.add(loadStopBtn);
    topPanel.add(processBtn);
    topPanel.add(saveBtn);
    add(topPanel, BorderLayout.NORTH);
    outputArea = new JTextArea();
    JScrollPane scrollPane = new JScrollPane(outputArea);
    add(scrollPane, BorderLayout.CENTER);
    fileLabel = new JLabel("No file selected");
    add(fileLabel, BorderLayout.SOUTH);
    loadTextBtn.addActionListener(e -> chooseTextFile());
    loadStopBtn.addActionListener(e -> chooseStopFile());
    processBtn.addActionListener(e -> processFiles());
    saveBtn.addActionListener(e -> saveOutput());
    }
    private void chooseTextFile() {
    JFileChooser chooser = new JFileChooser();
    if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
    textFile = chooser.getSelectedFile();
    fileLabel.setText("Text File: " + textFile.getName());
    }
    }
    private void chooseStopFile() {
    JFileChooser chooser = new JFileChooser();
    if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
    stopFile = chooser.getSelectedFile();
   fileLabel.setText("Stop Words File: " + stopFile.getName());
   }
    }
    private void processFiles() {
    if (textFile == null || stopFile == null) {
    JOptionPane.showMessageDialog(this, "Please select BOTH files first!");
    return;
    }

    try {
    Set<String> stopWords = TextProcessor.loadStopWords(stopFile);
    Map<String, Integer> wordMap = TextProcessor.processFile(textFile, stopWords);
    String output = TextProcessor.mapToString(wordMap);
    outputArea.setText(output);
    } catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error processing files: " + e.getMessage());
    }
    }
    private void saveOutput() {
    JFileChooser chooser = new JFileChooser();
    if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
    try {
    TextProcessor.saveToFile(chooser.getSelectedFile(), outputArea.getText());
    JOptionPane.showMessageDialog(this, "File saved successfully!");
    } catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
    }
    }
    }
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
    new TagExtractorGUI().setVisible(true);
    });
    }
}
