import java.util.ArrayList;

public class AnalysisTools
{
  public static void load()
  {
    System.out.println("AnalysisTools loaded");
  }

  public static ArrayList<Book> copyBooks(ArrayList<Book> original)
  {
    ArrayList<Book> copy = new ArrayList<Book>();
    for (Book b : original)
    {
      copy.add(b);
    }
    return copy;
  }

  public static ArrayList<Sentiment> copySentiments(ArrayList<Sentiment> original)
  {
    ArrayList<Sentiment> copy = new ArrayList<Sentiment>();
    for (Sentiment s : original)
    {
      copy.add(s);
    }
    return copy;
  }

  public static void selectionSortBooks(ArrayList<Book> list)
  {
    for (int i = 0; i < list.size() - 1; i++)
    {
      int minIndex = i;

      for (int j = i + 1; j < list.size(); j++)
      {
        if (list.get(j).getTitle().compareToIgnoreCase(list.get(minIndex).getTitle()) < 0)
        {
          minIndex = j;
        }
      }

      Book temp = list.get(i);
      list.set(i, list.get(minIndex));
      list.set(minIndex, temp);
    }
  }

  public static void insertionSortBooks(ArrayList<Book> list)
  {
    for (int i = 1; i < list.size(); i++)
    {
      Book current = list.get(i);
      int j = i - 1;

      while (j >= 0 && list.get(j).getTitle().compareToIgnoreCase(current.getTitle()) > 0)
      {
        list.set(j + 1, list.get(j));
        j--;
      }

      list.set(j + 1, current);
    }
  }

  public static void mergeSortBooks(ArrayList<Book> list)
  {
    if (list.size() <= 1)
    {
      return;
    }

    int mid = list.size() / 2;
    ArrayList<Book> left = new ArrayList<Book>();
    ArrayList<Book> right = new ArrayList<Book>();

    for (int i = 0; i < mid; i++)
    {
      left.add(list.get(i));
    }

    for (int i = mid; i < list.size(); i++)
    {
      right.add(list.get(i));
    }

    mergeSortBooks(left);
    mergeSortBooks(right);
    mergeBooks(list, left, right);
  }

  private static void mergeBooks(ArrayList<Book> list, ArrayList<Book> left, ArrayList<Book> right)
  {
    int i = 0;
    int j = 0;
    int k = 0;

    while (i < left.size() && j < right.size())
    {
      if (left.get(i).getTitle().compareToIgnoreCase(right.get(j).getTitle()) <= 0)
      {
        list.set(k, left.get(i));
        i++;
      }
      else
      {
        list.set(k, right.get(j));
        j++;
      }
      k++;
    }

    while (i < left.size())
    {
      list.set(k, left.get(i));
      i++;
      k++;
    }

    while (j < right.size())
    {
      list.set(k, right.get(j));
      j++;
      k++;
    }
  }

  public static void selectionSortSentiments(ArrayList<Sentiment> list)
  {
    for (int i = 0; i < list.size() - 1; i++)
    {
      int minIndex = i;

      for (int j = i + 1; j < list.size(); j++)
      {
        if (list.get(j).getPhrase().compareToIgnoreCase(list.get(minIndex).getPhrase()) < 0)
        {
          minIndex = j;
        }
      }

      Sentiment temp = list.get(i);
      list.set(i, list.get(minIndex));
      list.set(minIndex, temp);
    }
  }

  public static void insertionSortSentiments(ArrayList<Sentiment> list)
  {
    for (int i = 1; i < list.size(); i++)
    {
      Sentiment current = list.get(i);
      int j = i - 1;

      while (j >= 0 && list.get(j).getPhrase().compareToIgnoreCase(current.getPhrase()) > 0)
      {
        list.set(j + 1, list.get(j));
        j--;
      }

      list.set(j + 1, current);
    }
  }

  public static void mergeSortSentiments(ArrayList<Sentiment> list)
  {
    if (list.size() <= 1)
    {
      return;
    }

    int mid = list.size() / 2;
    ArrayList<Sentiment> left = new ArrayList<Sentiment>();
    ArrayList<Sentiment> right = new ArrayList<Sentiment>();

    for (int i = 0; i < mid; i++)
    {
      left.add(list.get(i));
    }

    for (int i = mid; i < list.size(); i++)
    {
      right.add(list.get(i));
    }

    mergeSortSentiments(left);
    mergeSortSentiments(right);
    mergeSentiments(list, left, right);
  }

  private static void mergeSentiments(ArrayList<Sentiment> list, ArrayList<Sentiment> left, ArrayList<Sentiment> right)
  {
    int i = 0;
    int j = 0;
    int k = 0;

    while (i < left.size() && j < right.size())
    {
      if (left.get(i).getPhrase().compareToIgnoreCase(right.get(j).getPhrase()) <= 0)
      {
        list.set(k, left.get(i));
        i++;
      }
      else
      {
        list.set(k, right.get(j));
        j++;
      }
      k++;
    }

    while (i < left.size())
    {
      list.set(k, left.get(i));
      i++;
      k++;
    }

    while (j < right.size())
    {
      list.set(k, right.get(j));
      j++;
      k++;
    }
  }

  public static int linearSearchSentiments(ArrayList<Sentiment> list, String target)
  {
    for (int i = 0; i < list.size(); i++)
    {
      if (list.get(i).getPhrase().equalsIgnoreCase(target))
      {
        return i;
      }
    }
    return -1;
  }

  public static int iterativeBinarySearchSentiments(ArrayList<Sentiment> list, String target)
  {
    int low = 0;
    int high = list.size() - 1;

    while (low <= high)
    {
      int mid = (low + high) / 2;
      int compare = list.get(mid).getPhrase().compareToIgnoreCase(target);

      if (compare == 0)
      {
        return mid;
      }
      else if (compare < 0)
      {
        low = mid + 1;
      }
      else
      {
        high = mid - 1;
      }
    }

    return -1;
  }

  public static int recursiveBinarySearchSentiments(ArrayList<Sentiment> list, String target, int low, int high)
  {
    if (low > high)
    {
      return -1;
    }

    int mid = (low + high) / 2;
    int compare = list.get(mid).getPhrase().compareToIgnoreCase(target);

    if (compare == 0)
    {
      return mid;
    }
    else if (compare < 0)
    {
      return recursiveBinarySearchSentiments(list, target, mid + 1, high);
    }
    else
    {
      return recursiveBinarySearchSentiments(list, target, low, mid - 1);
    }
  }
}