import java.util.*;

/**
 * Solitaire class creates a solitaire game.
 * @author Serena Chi
 * @version 20 October 2024
 */
public class Solitaire
{
    /**
     * Creates a new solitaire game.
     * @param args default param
     */
    public static void main(String[] args)
    {
        new Solitaire();
    }

    private Stack<Card> stock;
    private Stack<Card> waste;
    private Stack<Card>[] foundations;
    private Stack<Card>[] piles;
    private SolitaireDisplay display;

    /**
     * Constructs a solitaire game with empty stacks and a display.
     */
    public Solitaire()
    {
        foundations = new Stack[4];
        piles = new Stack[7];

        //INSERT CODE HERE
        stock = new Stack<Card>();
        waste = new Stack<Card>();

        display = new SolitaireDisplay(this);
        createStock();
        deal();
    }

    /**
     * Accesses the first card in the stock pile.
     * @return the first card if stock is not empty
     *         null if stock is empty
     */

    public Card getStockCard()
    {
        if (stock==null || stock.isEmpty())
        {
            return null;
        }
        return stock.peek();
    }

    /**
     * Accesses the card on top of the waste
     * @return the first card if waste is not empty
     *         null if waste is empty
     */
    public Card getWasteCard()
    {
        if (waste==null || waste.isEmpty())
        {
            return null;
        }
        return waste.peek();
    }

    /**
     * Returns the top card in a given foundation
     * @precondition  0 <= index < 4
     * @postcondition returns the card on top of the given foundation, or null if the foundation
     *                is empty
     * @param index the index of the desired foundation
     * @return card at top of foundation, null if empty
     */
    public Card getFoundationCard(int index)
    {
        if (foundations[index]==null || foundations[index].isEmpty())
        {
            return null;
        }
        return foundations[index].peek();
    }

    /**
     * Finds the pile given an index
     * @precondition  0 <= index < 7
     * @postcondition returns a reference to the given pile
     * @param index the index of the desired pile
     * @return reference to pile
     */
    public Stack<Card> getPile(int index)
    {
        return piles[index];
    }

    /**
     * Called when stock is clicked. Will reset stock if empty or deal three more card otherwise.
     */
    public void stockClicked()
    {
        System.out.println("stock clicked");
        if (!(display.isWasteSelected() || display.isPileSelected()))
        {
            if (stock.isEmpty())
            {
                resetStock();
            }
            else
            {
                dealThreeCards();
            }
        }
    }

    /**
     * Called when waste is clicked. Double click will add top card to foundation is possible.
     * Single click will toggle whether top card is selected or not.
     */
    public void wasteClicked()
    {
        System.out.println("waste clicked");

        if (display.isWasteSelected())
        {
            if (waste.isEmpty())
            {
                display.unselect();
            }
            else
            {
                for (int i = 0; i < 4; i++)
                {
                    if (canAddToFoundation(waste.peek(), i))
                    {
                        foundations[i].push(waste.pop());
                        break;
                    }
                }
            }
            display.unselect();
        }
        else
        {
            display.selectWaste();
        }
    }

    /**
     * Called when given foundation is clicked. If waste currently selected, will try to add card
     * to clicked foundation. If pile selected, will try to add card from pile to clicked
     * foundation. Otherwise, will unselect.
     * @precondition  0 <= index < 4
     * @param index the index of the clicked pile
     */
    public void foundationClicked(int index)
    {
        System.out.println("foundation #" + index + " clicked");

        if (display.isWasteSelected())
        {
            if (canAddToFoundation(waste.peek(), index))
            {
                foundations[index].push(waste.pop());
            }
        }
        else if (display.isPileSelected())
        {
            int num = display.selectedPile();

            if (canAddToFoundation(piles[num].peek(), index))
            {
                foundations[index].push(piles[num].pop());
            }
        }
        //Part of Extra Credit #2: Selects a foundation
        else if (!display.isFoundationSelected())
        {
            display.selectFoundation(index);
        }
        else
        {
            display.unselect();
        }

    }

    /**
     * Called when given pile is clicked. Will try to add first card in waste, flip face down card
     * up, move cards from one pile to another, unselect pile, and select pile (tests in this order)
     *
     * Also includes the two extra credit .
     * @precondition:  0 <= index < 7
     * @param index the index of the pile that was clicked
     */
    public void pileClicked(int index)
    {
        System.out.println("pile #" + index + " clicked");

        //Moves from waste to selected pile
        if (display.isWasteSelected() && canAddToPile(waste.peek(), index))
        {
            display.selectPile(index);
            piles[display.selectedPile()].push(waste.pop());
            display.unselect();
        }
        //Extra Credit #2: Moves from foundation to pile
        else if (display.isFoundationSelected())
        {
            int fnum = display.selectedFoundation();
            if (canAddToPile(foundations[fnum].peek(), index))
            {
                piles[index].push(foundations[fnum].pop());
            }
            display.unselect();
        }

        //Moves from one pile to another
        else if (display.isPileSelected() && display.selectedPile()!=index)
        {
            Stack<Card> added = removeFaceUpCards(display.selectedPile());
            if (canAddToPile(added.peek(), index))
            {
                addToPile(added, index);
                display.unselect();
            }
            else
            {
                addToPile(added, display.selectedPile());
                display.unselect();
            }
        }

        //Turns a face down card face up if it's the top card in a pile
        else if (!(display.isPileSelected() || display.isWasteSelected()) &&
            !piles[index].peek().isFaceUp())
        {
            piles[index].peek().turnUp();
        }

        //Extra Credit #1: Double-click on a card to move it to Foundations
        else if (display.isPileSelected() && display.selectedPile()==index)
        {
            Stack<Card> cards = getPile(index);
            for (int i=0; i<4; i++)
            {
                if (canAddToFoundation(cards.peek(), i))
                {
                    foundations[i].push(cards.pop());
                    break;
                }
            }
            display.unselect();
        }

        //Selects pile or unselects it
        else
        {
            if (display.selectedPile()==index)

            {
                display.unselect();
            }
            else
            {
                display.selectPile(index);
            }
        }
    }

    /**
     * Creates an ArrayList containing each of the 52 cards in a standard deck and then shuffles it
     * and adds each card to deck.
     */
    public void createStock()
    {
        ArrayList<Card> deck = new ArrayList<>();
        for (int i=1; i<=13; i++)
        {
            deck.add(new Card(i, "d"));
            deck.add(new Card(i, "h"));
            deck.add(new Card(i, "c"));
            deck.add(new Card(i, "s"));
        }
        while (!deck.isEmpty())
        {
            int ind = (int) (Math.random()*deck.size());
            stock.push(deck.get(ind));
            deck.remove(ind);
        }
    }

    /**
     * Sets up the piles for a new Solitaire game
     */
    public void deal()
    {
        for (int i=0; i<7; i++)
        {
            piles[i] = new Stack<Card>();
            for (int j=0; j<i+1;j++)
            {
                piles[i].push(stock.pop());
            }
            Card top = piles[i].peek();
            top.turnUp();
        }
    }

    /**
     * Moves three cards from stock to waste if possible. If stock is empty, moves all cards from
     * waste back into stock. Otherwises, deals remaining cards in stock.
     */
    public void dealThreeCards()
    {
        /*if (stock.size()<3)
        {
            for (int i=0; i<stock.size();i++)
            {
                waste.push(stock.pop());
                waste.peek().turnUp();
            }
        }
        else
        {
            for (int i=0; i<3; i++)
            {
                waste.push(stock.pop());
                waste.peek().turnUp();
            }
        }*/
        waste.push(stock.pop());
        waste.peek().turnUp();
    }

    /**
     * Moves all cards from waste back into stock.
     */
    public void resetStock()
    {
        while (!waste.isEmpty())
        {
            stock.push(waste.pop());
            stock.peek().turnDown();
        }
    }

    /**
     * Returns true if the given card can be legally moved to the top of the given pile
     * @precondition: 0 <= index < 7
     *
     * @param card the
     * @param index index of the pile that was clicked
     * @return true if card can legally be moved, false otherwise
     */
    private boolean canAddToPile(Card card, int index)
    {
        if (piles[index].isEmpty())
        {
            return card.getRank()==13;
        }
        Card curr = piles[index].peek();
        if (card.getRank() == curr.getRank()-1)
        {
            return (curr.isRed() && (!card.isRed())) || (!curr.isRed() && card.isRed());
        }
        return false;
    }

    /**
     * Removes all face-up cards on the top of the given pile; returns a stack
     * containing these cards
     * @precondition 0 <= index < 7
     * @param index the pile from which the cards will be removed
     * @return stack with removed cards
     */
    //
    private Stack<Card> removeFaceUpCards(int index)
    {
        Stack<Card> removed = new Stack<Card>();
        Stack<Card> selected = getPile(index);
        while (!selected.isEmpty() && selected.peek().isFaceUp())
        {
            removed.push(selected.pop());
        }
        return removed;
    }

    /**
     * Adds the cards from provided stack into the pile at position index
     * @precondition: 0 <= index < 7
     * @postcondition: Removes elements from cards, and adds them to the given pile
     * @param cards the stack of cards to be added
     * @param index the index of the pile
     */
    private void addToPile(Stack<Card> cards, int index)
    {
        int s = cards.size();
        for (int i=0; i<s;i++)
        {
            piles[index].push(cards.pop());
        }
    }

    /**
     * Returns true if the given card can be legally moved to the top of the given foundation
     * @precondition 0 <= index < 4
     * @param card the card to be added
     * @param index the index of the clicked foundation
     * @return true if can be legally moved, false otherwise
     */
    private boolean canAddToFoundation(Card card, int index)
    {
        if (foundations[index]==null)
        {
            foundations[index] = new Stack<Card>();
        }
        if (foundations[index].isEmpty())
        {
            return card.getRank()==1;
        }
        return card.getSuit().equals(foundations[index].peek().getSuit()) &&
            card.getRank()==foundations[index].peek().getRank()+1;
    }
}