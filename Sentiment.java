public class Sentiment
{
  private String phrase;
  private double value;

  public Sentiment(String phrase, double value)
  {
    this.phrase = phrase;
    this.value = value;
  }

  public String getPhrase()
  {
    return phrase;
  }

  public double getValue()
  {
    return value;
  }
}