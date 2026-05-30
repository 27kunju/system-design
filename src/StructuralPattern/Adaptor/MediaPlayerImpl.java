package StructuralPattern.Adaptor;

public class MediaPlayerImpl implements  MediaPlayer{

    MediaPlayerAdaptor mediaPlayerAdaptor;
    MediaPlayer mediaPlayer;


    @Override
    public void play(String fileToPlay, String formatToPlay) {
        if(formatToPlay.equals("mp3")){
            mediaPlayer = new DefaultMediaPlayer();
            mediaPlayer.play(fileToPlay, formatToPlay);
        }else{
            AdvanceFormat advanceFormat = new AdvanceFormat();
            advanceFormat.setResolution("720");
            mediaPlayerAdaptor = new MediaPlayerAdaptor(advanceFormat);
            mediaPlayerAdaptor.play(fileToPlay, formatToPlay);
        }

    }
}
