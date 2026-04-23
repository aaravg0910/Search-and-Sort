/*
 * Project 4.1.5
 */
import java.util.ArrayList;
import java.io.FileNotFoundException;

public class SearchAndSortAnalysis
{
  public static void main(String[] args) throws FileNotFoundException
  {
    AnalysisTools.load();

    ArrayList<Book> books = Data.getBooks();
    ArrayList<Sentiment> sentiments = Data.getSentiments();

    double startTime;
    double execTime;

    System.out.println("BOOK SORT ANALYSIS");
    System.out.println();

    ArrayList<Book> books1 = AnalysisTools.copyBooks(books);
    startTime = System.nanoTime();
    AnalysisTools.selectionSortBooks(books1);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Selection sort books time: " + execTime + " seconds");

    ArrayList<Book> books2 = AnalysisTools.copyBooks(books);
    startTime = System.nanoTime();
    AnalysisTools.insertionSortBooks(books2);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Insertion sort books time: " + execTime + " seconds");

    ArrayList<Book> books3 = AnalysisTools.copyBooks(books);
    startTime = System.nanoTime();
    AnalysisTools.mergeSortBooks(books3);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Merge sort books time: " + execTime + " seconds");

    System.out.println();
    System.out.println("WORD SORT ANALYSIS");
    System.out.println();

    ArrayList<Sentiment> words1 = AnalysisTools.copySentiments(sentiments);
    startTime = System.nanoTime();
    AnalysisTools.selectionSortSentiments(words1);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Selection sort sentiments time: " + execTime + " seconds");

    ArrayList<Sentiment> words2 = AnalysisTools.copySentiments(sentiments);
    startTime = System.nanoTime();
    AnalysisTools.insertionSortSentiments(words2);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Insertion sort sentiments time: " + execTime + " seconds");

    ArrayList<Sentiment> words3 = AnalysisTools.copySentiments(sentiments);
    startTime = System.nanoTime();
    AnalysisTools.mergeSortSentiments(words3);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Merge sort sentiments time: " + execTime + " seconds");

    System.out.println();
    System.out.println("SEARCH ANALYSIS");
    System.out.println();

    String target = "beautiful";

    ArrayList<Sentiment> searchList = AnalysisTools.copySentiments(sentiments);

    startTime = System.nanoTime();
    int linearResult = AnalysisTools.linearSearchSentiments(searchList, target);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Linear search time: " + execTime + " seconds");
    System.out.println("Linear search result index: " + linearResult);

    AnalysisTools.mergeSortSentiments(searchList);

    startTime = System.nanoTime();
    int iterativeResult = AnalysisTools.iterativeBinarySearchSentiments(searchList, target);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Iterative binary search time: " + execTime + " seconds");
    System.out.println("Iterative binary search result index: " + iterativeResult);

    startTime = System.nanoTime();
    int recursiveResult = AnalysisTools.recursiveBinarySearchSentiments(searchList, target, 0, searchList.size() - 1);
    execTime = (System.nanoTime() - startTime) / 1e9;
    System.out.println("Recursive binary search time: " + execTime + " seconds");
    System.out.println("Recursive binary search result index: " + recursiveResult);
  }
}