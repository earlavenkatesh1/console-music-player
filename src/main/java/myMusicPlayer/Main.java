package myMusicPlayer;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        MusicPlayer player = new MusicPlayer();

        Song s1 = new Song(101, "Shape of You", "Ed Sheeran", 4.23);
        Song s2 = new Song(102, "Believer", "Imagine Dragons", 3.45);
        Song s3 = new Song(103, "Perfect", "Ed Sheeran", 4.40);
        Song s4 = new Song(104, "Blinding Lights", "The Weeknd", 3.20);
        Song s5 = new Song(105, "Levitating", "Dua Lipa", 3.35);
        Song s6 = new Song(106, "Hukum", "Anirudh Ravichander", 3.55);
        Song s7 = new Song(107, "Naatu Naatu", "Rahul Sipligunj", 4.10);
        Song s8 = new Song(108, "Kesariya", "Arijit Singh", 4.28);
        Song s9 = new Song(109, "Butta Bomma", "Armaan Malik", 3.50);
        Song s10 = new Song(110, "Samajavaragamana", "Sid Sriram", 4.05);


        player.addSong(s1);
        player.addSong(s2);
        player.addSong(s3);
        player.addSong(s4);
        player.addSong(s5);
        player.addSong(s6);
        player.addSong(s7);
        player.addSong(s8);
        player.addSong(s9);
        player.addSong(s10);

        player.createPlayList("Favorites");
        player.createPlayList("Workout");
        player.createPlayList("Melody");

        player.addSongToPlayList("Favorites", s1);
        player.addSongToPlayList("Favorites", s7);
        player.addSongToPlayList("Workout", s2);
        player.addSongToPlayList("Workout", s4);
        player.addSongToPlayList("Melody", s8);
        player.addSongToPlayList("Melody", s10);


        while (true) {
            System.out.println("===============MUSIC PLAYER===============");
            System.out.println("1.Add New Song");
            System.out.println("2.Update Existing Song");
            System.out.println("3.Delete Song");
            System.out.println("4.Display All Songs");
            System.out.println("5.Create New PlayList");
            System.out.println("6.Add song to PlayList");
            System.out.println("7.Display All PlayLists");
            System.out.println("8.Display Songs in PlayList");
            System.out.println("9.Play songs in PlayList");
            System.out.println("10.Pause song");
            System.out.println("11.Stop songs");
            System.out.println("12.Exit");
            System.out.println("Enter your choice: ");
            int x = sc.nextInt();

            switch (x) {
                case 1: {
                    System.out.println("enter song Id: ");
                    int songId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter song Name: ");
                    String sname = sc.nextLine();
                    System.out.println("Enter Artist Name: ");
                    String artist = sc.nextLine();
                    System.out.println("Enter song duration: ");
                    double d = sc.nextDouble();

                    player.addSong(new Song(songId, sname, artist, d));
                    System.out.println("Song added ");

                    break;
                }
                case 2: {
                    sc.nextLine();
                    System.out.println("Enter old Song title");
                    String title = sc.nextLine();
                    boolean t = false;
                    for (Song s : player.getAllSongs()) {
                        if (s.getTitle().equals(title)) {
                            t = true;
                            break;
                        }
                    }
                    if (t) {

                        System.out.println("Enter new song details to Update: ");

                        System.out.println("enter song Id: ");
                        int songId = sc.nextInt();
                        sc.nextLine();
                        System.out.println("enter song Name: ");
                        String sname = sc.nextLine();
                        System.out.println("Enter Artist Name: ");
                        String artist = sc.nextLine();
                        System.out.println("Enter song duration: ");
                        double d = sc.nextDouble();

                        Song s = new Song(songId, sname, artist, d);
                        player.updateSong(title, s);
                    } else {
                        System.out.println("Given song is not exist...");
                    }

                    break;

                }
                case 3: {
                    sc.nextLine();
                    System.out.println("Enter song title to delete: ");
                    String title = sc.nextLine();
                    boolean t = false;
                    for (Song s : player.getAllSongs()) {
                        if (s.getTitle().equals(title)) {
                            t = true;
                            break;
                        }
                    }
                    if (t)
                        player.deleteSong(title);
                    else System.out.println("given song details not exists.....");

                    break;
                }

                case 4: {
                    player.displayAllSongs();
                    break;
                }
                case 5: {
                    sc.nextLine();
                    System.out.println("Enter Name for PlayList: ");
                    String name = sc.nextLine();
                    player.createPlayList(name);
                    break;
                }
                case 6: {
                    sc.nextLine();
                    System.out.println("Enter Play List Name: ");
                    String playList = sc.nextLine();
                    boolean t = false;
                    for (PlayList p : player.getPlayLists()) {
                        if (p.getPlayListName().equals(playList)) {
                            t = true;
                            break;
                        }
                    }
                    if (t) {

                        System.out.println("Enter song title to add");
                        String title = sc.nextLine();
                        Song songToAdd = null;
                        boolean tt = false;
                        for (Song s : player.getAllSongs()) {
                            if (s.getTitle().equals(title)) {
                                tt = true;
                                songToAdd = s;
                                break;
                            }
                        }
                        if (tt) {
                            player.addSongToPlayList(playList, songToAdd);
                        } else {
                            System.out.println("Song is not exists.....");
                        }

                    } else System.out.println("PlayList is not exist..");
                    break;
                }
                case 7: {
                    player.displayAllPlayList();
                    break;
                }

                case 8: {
                    sc.nextLine();
                    System.out.println("Enter PlayList Name:  ");
                    String playListName = sc.nextLine();
                    boolean t = false;
                    for (PlayList p : player.getPlayLists()) {
                        if (p.getPlayListName().equals(playListName)) {
                            t = true;
                            break;
                        }
                    }
                    if (t)
                        player.displaySongsInPlayList(playListName);
                    else System.out.println("PlayList is not Exist....");
                    break;
                }
                case 9: {
                    sc.nextLine();
                    System.out.println("Enter PlayList Name: ");
                    String s = sc.nextLine();
                    boolean t = false;
                    for (PlayList p : player.getPlayLists()) {
                        if (p.getPlayListName().equals(s)) {
                            t = true;
                            break;
                        }
                    }
                    if (t)
                        player.playPlayList(s);
                    else System.out.println("PlayList not exist...");
                    break;
                }
                case 10: {
                    if (player.getActivePlayList() != null)
                        player.pauseSong();
                    else System.out.println("No song is playing");
                    break;
                }
                case 11: {
                    if (player.getActivePlayList() != null)
                        player.stopMusic();
                    else System.out.println("No song is playing");
                    break;
                }
                case 12:
                    System.exit(0);
            }

        }


    }
}
