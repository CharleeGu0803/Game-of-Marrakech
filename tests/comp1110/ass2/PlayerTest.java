package comp1110.ass2;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    @Test
    void firstPlayerOutTheGame() {
        String testString="Pc03014oPy03014iPp03015iPr03015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("out",strings.get(0));
    }

    @Test
    void secondPlayerInTheGame() {
        String testString="Pc03014oPy03014iPp03015iPr03015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("in",strings.get(1));
    }
    @Test
    void thirdPlayerInTheGame() {
        String testString="Pc03014oPy03014iPp03015iPr03015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
        assertEquals("in",strings.get(2));
    }
    @Test
    void forthPlayerInTheGame() {
        String testString="Pc03014oPy03014iPp03015iPr03015rA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";
        assertThrows(IllegalArgumentException.class, () -> {
        Player player = new Player(testString);
        ArrayList<String> strings = player.playInGames();
    });
    }}

//    @Test
//    void forthPlayerInTheGame() {
//        Player player = new Player(testString);
//        ArrayList<String> strings = player.playInGames();
//        assertEquals("x",strings.get(3));
//    }
