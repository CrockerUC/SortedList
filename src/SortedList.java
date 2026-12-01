public class SortedList
{
    private String[] elements;
    private int size;

    public SortedList()
    {
        elements = new String[10];
        size = 0;
    }

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public String get(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        return elements[index];
    }

    public void add(String value)
    {
        if (value == null)
        {
            throw new IllegalArgumentException("Value cannot be null.");
        }

        int position = binarySearch(value);

        ensureCapacity();

        for (int i = size; i > position; i--)
        {
            elements[i] = elements[i - 1];
        }

        elements[position] = value;
        size++;
    }

    public int binarySearch(String value)
    {
        int low = 0;
        int high = size - 1;

        while (low <= high)
        {
            int mid = (low + high) / 2;

            int comparison = elements[mid].compareTo(value);

            if (comparison < 0)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }

        return low;
    }

    private void ensureCapacity()
    {
        if (size == elements.length)
        {
            String[] newElements = new String[elements.length * 2];

            for (int i = 0; i < size; i++)
            {
                newElements[i] = elements[i];
            }

            elements = newElements;
        }
    }

    @Override
    public String toString()
    {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < size; i++)
        {
            result.append(i).append(": ").append(elements[i]).append("\n");
        }

        return result.toString();
    }
}