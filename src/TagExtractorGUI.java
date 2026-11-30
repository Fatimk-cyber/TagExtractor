import javax.swing.*;
import java.awt.*;

public class TagExtractorGUI extends JFrame {

    private JTextField literatureField;
    private JTextField stopWordsField;
    private JTextArea resultsArea;

    public TagExtractorGUI() {

        setTitle("Tag and Keyword Extractor");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Top panel
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        literatureField = new JTextField();
        stopWordsField = new JTextField();

        JPanel literaturePanel = new JPanel(new BorderLayout());
        literaturePanel.add(new JLabel("Literature File: "), BorderLayout.WEST);
        literaturePanel.add(literatureField, BorderLayout.CENTER);

        JPanel stopWordsPanel = new JPanel(new BorderLayout());
        stopWordsPanel.add(new JLabel("Stop Words File: "), BorderLayout.WEST);
        stopWordsPanel.add(stopWordsField, BorderLayout.CENTER);

        JButton literatureButton = new JButton("Browse");
        literatureButton.addActionListener(e -> chooseLiteratureFile());
        literaturePanel.add(literatureButton, BorderLayout.EAST);

        JButton stopWordsButton = new JButton("Browse");
        stopWordsButton.addActionListener(e -> chooseStopWordsFile());
        stopWordsPanel.add(stopWordsButton, BorderLayout.EAST);

        topPanel.add(literaturePanel);
        topPanel.add(stopWordsPanel);

        add(topPanel, BorderLayout.NORTH);

        JButton extractButton = new JButton("Extract Tags");

        extractButton.addActionListener(e -> extractTags());

        JPanel buttonPanel = new JPanel();

        JButton saveButton = new JButton("Save Results");
        saveButton.addActionListener(e -> saveResults());

        buttonPanel.add(extractButton);
        buttonPanel.add(saveButton);

        add(buttonPanel, BorderLayout.SOUTH);


        // Results area
        resultsArea = new JTextArea();
        resultsArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultsArea);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }


    private void chooseLiteratureFile() {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            literatureField.setText(
                    chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void chooseStopWordsFile() {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            stopWordsField.setText(
                    chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void extractTags() {

        String literatureFile = literatureField.getText();
        String stopWordsFile = stopWordsField.getText();

        if (literatureFile.isEmpty() || stopWordsFile.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select both files first.");
            return;
        }

        java.util.Set<String> stopWords =
                StopWords.loadStopWords(stopWordsFile);

        java.util.Map<String, Integer> tags =
                TagExtractor.extractTags(literatureFile, stopWords);

        resultsArea.setText("");

        for (String tag : tags.keySet()) {
            resultsArea.append(tag + " : " + tags.get(tag) + "\n");
        }

        JOptionPane.showMessageDialog(this,
                "Keyword extraction complete!");
    }

    private void saveResults() {

        if (resultsArea.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please extract tags before saving.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Tag Results");

        int result = chooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                java.io.PrintWriter writer =
                        new java.io.PrintWriter(chooser.getSelectedFile());

                writer.print(resultsArea.getText());
                writer.close();

                JOptionPane.showMessageDialog(this,
                        "Results saved successfully!");

            } catch (java.io.IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Error saving file: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TagExtractorGUI());
    }

}
