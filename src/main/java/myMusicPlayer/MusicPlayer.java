package myMusicPlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MusicPlayer {

    private List<Song> allSongs = new ArrayList<>();
    private List<PlayList> playLists = new ArrayList<>();

    public List<Song> getAllSongs() {
        return allSongs;
    }

    public List<PlayList> getPlayLists() {
        return playLists;
    }

    private PlayList activePlayList;

    public PlayList getActivePlayList() {
        return activePlayList;
    }

    void addSong(Song s) {
        allSongs.add(s);
    }

    void updateSong(String title, Song song) {
        for (int i = 0; i < allSongs.size(); i++) {
            if (allSongs.get(i).getTitle().equals(title)) {
                allSongs.set(i, song);
                break;
            }
        }
    }

    void deleteSong(String title) {
        Optional<Song> first = allSongs.stream().filter(s -> s.getTitle().equals(title)).findFirst();
        first.ifPresent(song -> allSongs.remove(song));
    }

    void displayAllSongs() {
        allSongs.forEach(s -> System.out.println(s.getTitle()));
    }

    void createPlayList(String name) {
        PlayList newList = new PlayList(name);

        playLists.add(newList);
    }

    void addSongToPlayList(String playListName, Song s) {
        for (PlayList p : playLists) {
            if (p.getPlayListName().equals(playListName)) {
                p.getPlayListSongs().add(s);
                break;
            }
        }
    }

    void deletePlayList(String playListName) {
        playLists.removeIf(p->p.getPlayListName().equals(playListName));
    }

    void playPlayList(String playListName) {
        for (PlayList p : playLists) {
            if (p.getPlayListName().equals(playListName)) {
                activePlayList = p;
                for (Song s : p.getPlayListSongs()) {
                    String t = s.getTitle();
                    p.play(t);
                }
                break;
            }
        }
    }


    void displaySongsInPlayList(String playListName)
    {
        for(PlayList p:playLists)
        {
            if(p.getPlayListName().equals(playListName))
            {
                p.getPlayListSongs().forEach(pp-> System.out.println(pp.getTitle()));
            }
        }
    }

    void displayAllPlayList() {
        playLists.forEach(p -> System.out.println(p.getPlayListName()));
    }

    void pauseSong()
    {
        if(activePlayList!=null)
            activePlayList.pause();
        else System.out.println("No song is playing");
    }

    void stopMusic()
    {
        if(activePlayList!=null)
            activePlayList.stop();
        else System.out.println("No song is playing");
    }


}
