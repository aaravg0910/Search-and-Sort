import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

public class Data
{
  public static ArrayList<Book> getBooks()
  {
    ArrayList<Book> books = new ArrayList<Book>();

    try
    {
      Scanner sc = new Scanner(new File("books.csv"));
      while (sc.hasNextLine())
      {
        String line = sc.nextLine();
        String[] tokens = line.split(", ");
        books.add(new Book(tokens[0]));
      }
      sc.close();
    }
    catch (Exception e)
    {
      System.out.println("Error reading books.csv");
    }

    return books;
  }

  public static ArrayList<Sentiment> getSentiments()
  {
    ArrayList<Sentiment> sentiments = new ArrayList<Sentiment>();

    try
    {
      Scanner sc = new Scanner(new File("sentiments.csv"));
      while (sc.hasNextLine())
      {
        String line = sc.nextLine();
        String[] tokens = line.split(",");
        sentiments.add(new Sentiment(tokens[0], Double.parseDouble(tokens[1])));
      }
      sc.close();
    }
    catch (Exception e)
    {
      System.out.println("Error reading sentiments.csv");
    }

    return sentiments;
  }
}