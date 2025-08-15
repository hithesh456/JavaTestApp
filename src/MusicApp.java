public class MusicApp {
    public static void main(String[] args) {
        MusicPlayer player1 = new Spotify();
        player1.play();
        player1.pause();
        player1.stop();

        MusicPlayer player2 = new AmazonMusic();
        player2.play();
        player2.pause();
        player2.stop();
    }
}
