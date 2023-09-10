package comp1110.ass2;

public class Player {
    private String name;//姓名
    private int id;//玩家id——1、2、3、4
    private char playColor;
    private int dirhams;
    private int num_Rug;
    private boolean isInGame;

    public Player() {
    }

    public Player(String name, int id, char playColor, int dirhams, int num_Rug, boolean isInGame) {
        this.name = name;
        this.id = id;
        this.playColor = playColor;
        this.dirhams = dirhams;
        this.num_Rug = num_Rug;
        this.isInGame = isInGame;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getPlayColor() {
        return playColor;
    }

    public void setPlayColor(char playColor) {
        this.playColor = playColor;
    }

    public int getDirhams() {
        return dirhams;
    }

    public void setDirhams(int dirhams) {
        this.dirhams = dirhams;
    }

    public int getNum_Rug() {
        return num_Rug;
    }

    public void setNum_Rug(int num_Rug) {
        this.num_Rug = num_Rug;
    }

    public boolean isInGame() {
        return isInGame;
    }

    public void setInGame(boolean inGame) {
        isInGame = inGame;
    }
}
