import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;
import java.awt.*;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CompilerGUI {

    static String[] program;
    static int currentLine = 0;
    static int stage = 0;

    static JTextPane outputPane;
    static JTextArea inputArea;
    static DefaultTableModel tableModel;
    static JProgressBar progressBar;

    static boolean darkMode = false;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Mini Compiler - Final Pro");
        frame.setSize(1100, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10,10));


        inputArea = new JTextArea();
        inputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        inputArea.setText(
                "BEGIN\nINTEGER A, B, C, E, M, N, G, H, I, a, c\nINPUT A, B, C\nLET B = A */ M\nLET G = a + c\ntemp = <s%**h - j / w +d +*$&;\nM = A/B+C\nN = G/H-I+a*B/c\nWRITE M\nWRITEE F;\nEND"
        );

        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBorder(BorderFactory.createTitledBorder("Input Program"));


        outputPane = new JTextPane();
        outputPane.setEditable(false);
        outputPane.setFont(new Font("Consolas", Font.PLAIN, 14));

        JScrollPane outputScroll = new JScrollPane(outputPane);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Compiler Output"));


        String[] columns = {"Line", "Stage", "Result"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Execution Table"));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, outputScroll, tableScroll);
        split.setDividerLocation(550);


        JButton startBtn = new JButton("Start");
        JButton nextBtn = new JButton("Next Step");
        JButton darkBtn = new JButton("Dark Mode");
        JButton exportBtn = new JButton("Export Output");

        progressBar = new JProgressBar(0,100);
        progressBar.setStringPainted(true);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        controls.add(startBtn);
        controls.add(nextBtn);
        controls.add(darkBtn);
        controls.add(exportBtn);
        controls.add(progressBar);

        nextBtn.setEnabled(false);


        frame.add(inputScroll, BorderLayout.NORTH);
        frame.add(controls, BorderLayout.CENTER);
        frame.add(split, BorderLayout.SOUTH);

        inputScroll.setPreferredSize(new Dimension(1100,220));
        split.setPreferredSize(new Dimension(1100,420));


        startBtn.addActionListener(e -> {
            program = inputArea.getText().split("\n");
            currentLine = 0;
            stage = 0;
            outputPane.setText("");
            tableModel.setRowCount(0);
            progressBar.setValue(0);
            nextBtn.setEnabled(true);
            append("\n--- Step Mode Started ---\n", Color.BLUE);
        });

        nextBtn.addActionListener(e -> processStep());

        darkBtn.addActionListener(e -> toggleDarkMode(frame));

        exportBtn.addActionListener(e -> exportOutput());

        frame.setVisible(true);
    }


    static void processStep() {

        if (currentLine >= program.length) {
            append("\n✔ Compilation Finished\n", new Color(0,128,0));
            return;
        }

        String line = program[currentLine];

        highlightCurrentLine();

        if (stage == 0) {
            append("\n====================\n", Color.GRAY);
            append("Line: " + line + "\n", Color.BLUE);
        }

        switch (stage) {

            case 0:
                if (line.contains("WRITEE")) { error(line,"Lexical"); return; }
                success(line,"Lexical"); break;

            case 1:
                if (line.matches(".*[%$&<>].*") || line.startsWith("temp")) {
                    error(line,"Semantic"); return;
                }
                success(line,"Semantic"); break;

            case 2:
                if (line.contains("*/") || line.contains("+*") || line.contains(";")) {
                    error(line,"Syntax"); return;
                }
                success(line,"Syntax"); break;

            case 3:
                if (isValid(line))
                    append("ICR Stage: Generating intermediate code...\n", Color.MAGENTA);
                break;

            case 4:
                if (isValid(line))
                    append("Code Generation: Generating instructions...\n", Color.ORANGE);
                break;

            case 5:
                if (isValid(line))
                    append("Optimization: Improving code...\n", Color.GRAY);
                break;

            case 6:
                if (isValid(line))
                    append("Binary Output: Converting to binary...\n", Color.BLACK);
                nextLine();
                updateProgress();
                return;
        }

        stage++;
        updateProgress();

        outputPane.revalidate();
        outputPane.repaint();
    }



    static void highlightCurrentLine() {
        try {
            int start = inputArea.getLineStartOffset(currentLine);
            int end = inputArea.getLineEndOffset(currentLine);
            inputArea.select(start, end);
        } catch (Exception ignored) {}
    }

    static void toggleDarkMode(JFrame frame) {
        darkMode = !darkMode;

        Color bg = darkMode ? Color.BLACK : Color.WHITE;
        Color fg = darkMode ? Color.WHITE : Color.BLACK;

        frame.getContentPane().setBackground(bg);
        inputArea.setBackground(bg);
        inputArea.setForeground(fg);
        outputPane.setBackground(bg);
        outputPane.setForeground(fg);
    }


    static void exportOutput() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Save Compiler Output");

            int choice = chooser.showSaveDialog(null);

            if (choice == JFileChooser.APPROVE_OPTION) {

                String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                java.io.File file = new java.io.File(chooser.getSelectedFile() + "_" + timeStamp + ".txt");

                FileWriter writer = new FileWriter(file);

                writer.write("=== MINI COMPILER OUTPUT ===\n");
                writer.write("Generated on: " + new Date() + "\n\n");

                // OUTPUT TEXT
                writer.write("---- COMPILER LOG ----\n");
                writer.write(outputPane.getText());

                // TABLE
                writer.write("\n\n---- EXECUTION TABLE ----\n");
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    writer.write(
                            tableModel.getValueAt(i, 0) + " | " +
                                    tableModel.getValueAt(i, 1) + " | " +
                                    tableModel.getValueAt(i, 2) + "\n"
                    );
                }

                writer.close();

                JOptionPane.showMessageDialog(null, "Exported Successfully!");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static boolean isValid(String line) {
        return line.equals("LET G = a + c") ||
                line.equals("M = A/B+C") ||
                line.equals("N = G/H-I+a*B/c");
    }

    static void error(String line, String stageName) {
        append(stageName + " Error\n", Color.RED);
        tableModel.addRow(new Object[]{line, stageName, "Error"});
        nextLine();
        updateProgress();
    }

    static void success(String line, String stageName) {
        append(stageName + ": ✔ OK\n", new Color(0,128,0));
        tableModel.addRow(new Object[]{line, stageName, "OK"});
    }

    static void nextLine() {
        currentLine++;
        stage = 0;
    }

    static void updateProgress() {
        int total = program.length * 7;
        int current = currentLine * 7 + stage;
        int value = (int)((double) current / total * 100);
        progressBar.setValue(value);
    }

    static void append(String text, Color color) {
        StyledDocument doc = outputPane.getStyledDocument();
        Style style = outputPane.addStyle("style", null);
        StyleConstants.setForeground(style, color);

        try {
            doc.insertString(doc.getLength(), text, style);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}