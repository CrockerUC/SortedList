import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame
{
    private SortedList sortedList;

    private JTextField addField;
    private JTextField searchField;
    private JTextArea outputArea;

    private JButton addButton;
    private JButton searchButton;
    private JButton quitButton;

    public SortedListGUI()
    {
        sortedList = new SortedList();

        setTitle("Sorted Array List");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        addField = new JTextField();
        searchField = new JTextField();

        addButton = new JButton("Add String");
        searchButton = new JButton("Search");

        inputPanel.add(new JLabel("Enter String:"));
        inputPanel.add(addField);
        inputPanel.add(addButton);

        inputPanel.add(new JLabel("Search String:"));
        inputPanel.add(searchField);
        inputPanel.add(searchButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(quitButton);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addString());
        searchButton.addActionListener(e -> searchString());
        quitButton.addActionListener(e -> System.exit(0));

        addField.addActionListener(e -> addString());
        searchField.addActionListener(e -> searchString());

        outputArea.append("Sorted List initialized.\n");
        displayList();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addString()
    {
        String value = addField.getText().trim();

        if (value.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Please enter a String.", "Input Error", JOptionPane.WARNING_MESSAGE);

            return;
        }

        int position = sortedList.binarySearch(value);

        sortedList.add(value);

        outputArea.append("\nAdded: " + value + "\n");
        outputArea.append("Inserted at index: " + position + "\n");

        addField.setText("");

        displayList();
    }

    private void searchString()
    {
        String value = searchField.getText().trim();

        if (value.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Please enter a String to search for.", "Search Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int position = sortedList.binarySearch(value);

        outputArea.append("\nSearching for: " + value + "\n");

        if (position < sortedList.size() && sortedList.get(position).equals(value))
        {
            outputArea.append("Found \"" + value + "\" at index " + position + ".\n");
        }
        else
        {
            outputArea.append("\"" + value + "\" was not found.\n");

            outputArea.append("It would be inserted at index " + position + ".\n");
        }
        searchField.setText("");
    }

    private void displayList()
    {
        outputArea.append("\nCurrent Sorted List:\n");

        if (sortedList.isEmpty())
        {
            outputArea.append("(Empty)\n");
        }
        else
        {
            outputArea.append(sortedList.toString());
        }

        outputArea.append("Total elements: " + sortedList.size() + "\n");
        outputArea.append("--------------------------------\n");
    }

    public static void main(String[] args)
    {
        new SortedListGUI();
    }
}