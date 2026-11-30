enum GameType {
    action, sports, racing
}

interface Game {
    void play();
}

public class Gameprogram implements Game {

    String player;
    GameType type;

    GameProgram(String player, GameType type) {
        this.player = player;
        this.type = type;
    }

    // Method Overloading
    void showGame(String player) {
        System.out.println("Player: " + player);
    }

    void showGame(String player, GameType type) {
        System.out.println("Player: " + player);
        System.out.println("Game Type: " + type);
    }

    // Interface Method
    public void play() {
        System.out.println(player + " is playing a " + type + " game.");
    }

    public static void main(String[] args) {

        GameProgram game = new GameProgram("Alex", GameType.sports);

        game.showGame("Alex");
        game.showGame("Alex", GameType.sports);

        game.play();
    }
}