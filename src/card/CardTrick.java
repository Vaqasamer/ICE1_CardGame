package card;

import java.util.Scanner;

/**
 * ICE1 Card Trick
 * Modified by: Vaqas Amer
 */
public class CardTrick {

    public static void main(String[] args) {

        Card[] magicHand = new Card[7];

        for (int i = 0; i < magicHand.length; i++) {
            int value = (int) (Math.random() * 13) + 1;  
            int suitIndex = (int) (Math.random() * 4);   

            Card c = new Card();
            c.setValue(value);
            c.setSuit(Card.SUITS[suitIndex]); 
            magicHand[i] = c;
        }

        for (Card c : magicHand) {
            System.out.println(c.getSuit() + " " + c.getValue());
        }

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a card value (1-13): ");
        int userValue = input.nextInt();

        System.out.print("Enter a suit (0=Hearts, 1=Diamonds, 2=Spades, 3=Clubs): ");
        int userSuitIndex = input.nextInt();

        Card userCard = new Card();
        userCard.setValue(userValue);
        userCard.setSuit(Card.SUITS[userSuitIndex]);

        boolean found = false;
        for (Card c : magicHand) {
            if (c.getValue() == userCard.getValue() &&
                c.getSuit().equals(userCard.getSuit())) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Your card IS in the magic hand!");
        } else {
            System.out.println("Sorry, your card is not in the magic hand.");
        }
    }
}
