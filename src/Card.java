import java.util.Objects;

/**
 * Card Class creates a card in a regular poker deck.
 * @author Serena Chi
 * @version October 11, 2024
 */
public class Card
{
    private int rank;
    private String suit;
    private boolean isFaceUp;

    /**
     * Constructs a card with a given suit and rank
     * @param r the rank of the card
     * @param s the suit of the card
     */
    public Card(int r, String s)
    {
        rank = r;
        suit = s;
        isFaceUp = false;
    }

    /**
     * Accessor for the rank field
     * @return rank field
     */
    public int getRank()
    {
        return rank;
    }

    /**
     * Accessor for the suit field
     * @return suit field
     */
    public String getSuit()
    {
        return suit;
    }

    /**
     * Returns whether the card is from a  red suit
     * @return true if suit is hearts or diamonds
     *         false if suit is clubs or spades
     */
    public boolean isRed()
    {
        return suit.equals("h") || suit.equals("d");
    }

    /**
     * Checks whether the card is face up.
     * @return isFaceUp
     */
    public boolean isFaceUp()
    {
        return isFaceUp;
    }

    /**
     * Turns the card upwards by updating isFaceUp.
     */
    public void turnUp()
    {
        isFaceUp = true;
    }

    /**
     * Turns the card downward by updating isFaceUp.
     */
    public void turnDown()
    {
        isFaceUp = false;
    }

    /**
     * Returns the file name of the card from the folder cards
     * @return "cards/" with the rank followed by the suit of type gif if it's face up
     *         "cards/backapcsds.gif" if card is face down.
     */
    public String getFileName()
    {
        String head = "/Users/serenac/Documents/code/Solitaire/src/";
        if (isFaceUp)
        {
            if (rank == 1)
            {
                return head+"cards/" + "a" + suit + ".gif";
            }
            else if (rank == 10)
            {
                return head+"cards/" + "t" + suit + ".gif";
            }
            else if (rank == 11)
            {
                return head+"cards/" + "j" + suit + ".gif";
            }
            else if (rank == 12)
            {
                return head+"cards/" + "q" + suit + ".gif";
            }
            else if (rank == 13)
            {
                return head+"cards/" + "k" + suit + ".gif";
            }
            return head+"cards/" + rank + suit + ".gif";
        }
        else
        {
            return head+"cards/backapcsds.gif";
        }
    }
}
