package view;

import cards.CardType;

import java.awt.Color;

public class CardTypeColorMapper {

    public static Color toColor(CardType type) {
        return switch (type) {
            case RED        -> new Color(200, 50,  50);
            case BLUE       -> new Color(50,  100, 200);
            case GREEN      -> new Color(50,  180, 50);
            case YELLOW     -> new Color(220, 200, 50);
            case BLACK      -> new Color(60,  60,  60);
            case WHITE      -> new Color(200, 200, 200);
            case ORANGE     -> new Color(230, 140, 50);
            case PINK       -> new Color(220, 130, 180);
            case LOCOMOTIVE -> new Color(180, 140, 20);
        };
    }
}