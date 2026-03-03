package myMusicPlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PlayList implements Playable {
    int playListId;
    private String playListName;

    private List<Song> playListSongs = new ArrayList<>();

    Song currentPlaying;

    public PlayList(String playListName) {
        this.playListName = playListName;
    }

    void addSong(Song s) {
        playListSongs.add(s);
    }

    void removeSong(String title) {
        playListSongs.removeIf(s -> s.getTitle().equals(title));

//        for(Song s:playListSongs)
//        {
//            if(s.getTitle().equals(title)) playListSongs.remove(s);
//        }
    }

    void removeSong(int songId) {
        playListSongs.removeIf(s -> s.getSongId() == songId);
    }

    void displayAllSOng() {
        playListSongs.forEach(System.out::println);
    }


    @Override
    public void play(String title) {

        Optional<Song> song = playListSongs.stream().filter(s -> s.getTitle().equals(title)).findFirst();
        if(song.isPresent())
        {
            System.out.println("song is playing" + song.get().getTitle());
            currentPlaying = song.get();

        }
    }

    @Override
    public void play(int songId) {

        Optional<Song> song = playListSongs.stream().filter(s -> s.getSongId() == songId).findFirst();
        if(song.isPresent())
        {
            System.out.println("song is playing" + song.get().getTitle());
            currentPlaying = song.get();

        }

    }

    @Override
    public void pause() {
        if(currentPlaying!=null)
            System.out.println("current playing song" + currentPlaying.getTitle() + " is passed");
    }


    @Override
    public void stop() {
        System.out.println("music player is stopped");
        currentPlaying = null;

    }

    public String getPlayListName() {
        return playListName;
    }

    public void setPlayListName(String playListName) {
        this.playListName = playListName;
    }

    public List<Song> getPlayListSongs() {
        return playListSongs;
    }

    public void setPlayListSongs(List<Song> playListSongs) {
        this.playListSongs = playListSongs;
    }
}
