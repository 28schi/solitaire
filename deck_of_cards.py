def deck_of_cards():
    deck = {}

    suits = [{"name": "Hearts"}, {"name": "Diamonds"}, {"name": "Clubs"}, {"name": "Spades"}]

    numbers = [{"name": "2"}, {"name": "3"}, {"name": "4"}, {"name": "5"}, {"name": "6"}, {"name": "7"}, {"name": "8"}, {"name": "9"}, {"name": "10"}, {"name": "Jack"}, {"name": "Queen"}, {"name": "King"}, {"name": "Ace"}]

    for each in suits:
        deck["suits"] = each["name"]

    for each in numbers:
        deck["values"] = each["name"]

    print(deck)
