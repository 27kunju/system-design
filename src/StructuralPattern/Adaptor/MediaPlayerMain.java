package StructuralPattern.Adaptor;

public class MediaPlayerMain {
    public static void main(String[] args) {
       MediaPlayer mediaPlayer = new MediaPlayerImpl();
       mediaPlayer.play("mySong", "mp3");
       mediaPlayer.play("newFormat", "avi");
    }
}
