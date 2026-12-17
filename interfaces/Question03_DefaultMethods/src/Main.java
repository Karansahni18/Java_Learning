import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Playable musicPlayer = new Playable.MusicPlayer();
        Playable videoPlayer = new Playable.VideoPlayer();
        Playable game = new Playable.Game();

        List<Playable> playables = new ArrayList<>();
        playables.add(musicPlayer);
        playables.add(videoPlayer);
        playables.add(game);

        for(Playable playable : playables) {

            playable.play();
            playable.stop();
        }
    }
}
