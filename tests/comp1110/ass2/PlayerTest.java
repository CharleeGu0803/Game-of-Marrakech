package comp1110.ass2;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class GetPlayerInGameTest {
    String testString="Pc03014oPy03014iPp03015iPr03015rA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";
    @Test
    void firstPlayerOutTheGame() {
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("out",strings.get(0));
    }
    @Test
    void secondPlayerInTheGame() {
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("in",strings.get(1));
    }
    @Test
    void thirdPlayerInTheGame() {
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("in",strings.get(2));
    }
    @Test
    void forthPlayerDataError() {
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("error", strings.get(3));
    }
//    @Test
//    void forthPlayerInTheGame() {
//        Player player = new Player(testString);
//        ArrayList<String> strings = player.playInGames();
//        assertEquals("x",strings.get(3));
//    }

    }
