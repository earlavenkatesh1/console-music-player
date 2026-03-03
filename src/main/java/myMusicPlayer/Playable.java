package myMusicPlayer;

public interface Playable {
    void play(String title);

    void play(int songId);

    void pause();

    void stop();
}
