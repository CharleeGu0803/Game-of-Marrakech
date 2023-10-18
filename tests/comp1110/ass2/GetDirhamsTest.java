package comp1110.ass2;

import comp1110.ass2.discard.Player;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GetPlayerDirhamsTest {
    @Test
    void getFourZeroDirhams(){
        Player player = new Player("Pc00014iPy000140iPp00015iPr00015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00");
        ArrayList<Integer> Dirhams = player.playDirhams();
        int[] testDirhams = new int[Dirhams.size()];
        for (int i = 0; i < Dirhams.size(); i++) {//return Arraylist to an Array
            testDirhams[i] = Dirhams.get(i);
        }
        assertArrayEquals(new int[]{0,0,0,0},testDirhams);

    }

    @Test
    void getFourDifferentDirhams(){
        Player player = new Player("Pc03014iPy015140iPp10015iPr00715iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00");
        ArrayList<Integer> Dirhams = player.playDirhams();
        int[] testDirhams = new int[Dirhams.size()];
        for (int i = 0; i < Dirhams.size(); i++) {//return Arraylist to an Array
            testDirhams[i] = Dirhams.get(i);
        }
        assertArrayEquals(new int[]{30,15,100,7},testDirhams);

    }

    @Test
    void getThreeZerotDirhams(){
        Player player = new Player("Pc00014iPy000140iPp00015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00");
        ArrayList<Integer> Dirhams = player.playDirhams();
        int[] testDirhams = new int[Dirhams.size()];
        for (int i = 0; i < Dirhams.size(); i++) {//return Arraylist to an Array
            testDirhams[i] = Dirhams.get(i);
        }
        assertArrayEquals(new int[]{0,0,0},testDirhams);

    }

    @Test
    void getThreeDifferentDirhams(){
        Player player = new Player("Pc01714iPy111140iPp00615iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00");
        ArrayList<Integer> Dirhams = player.playDirhams();
        int[] testDirhams = new int[Dirhams.size()];
        for (int i = 0; i < Dirhams.size(); i++) {//return Arraylist to an Array
            testDirhams[i] = Dirhams.get(i);
        }
        assertArrayEquals(new int[]{17,111,6},testDirhams);
    }

    @Test
    void getTwoZeroDirhams(){
        Player player = new Player("Pc00014iPy000140iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00");
        ArrayList<Integer> Dirhams = player.playDirhams();
        int[] testDirhams = new int[Dirhams.size()];
        for (int i = 0; i < Dirhams.size(); i++) {//return Arraylist to an Array
            testDirhams[i] = Dirhams.get(i);
        }
        assertArrayEquals(new int[]{0,0},testDirhams);
    }

    @Test
    void getTwoDifferentDirhams(){
        Player player = new Player("Pc01314iPy122140iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00");
        ArrayList<Integer> Dirhams = player.playDirhams();
        int[] testDirhams = new int[Dirhams.size()];
        for (int i = 0; i < Dirhams.size(); i++) {//return Arraylist to an Array
            testDirhams[i] = Dirhams.get(i);
        }
        assertArrayEquals(new int[]{13,122},testDirhams);
    }


}