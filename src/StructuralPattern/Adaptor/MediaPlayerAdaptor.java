package StructuralPattern.Adaptor;

public class MediaPlayerAdaptor implements  MediaPlayer{

    AdvanceMediaPlayer advanceMediaPlayer;

    AdvanceFormat advanceFormat;

    public MediaPlayerAdaptor(AdvanceFormat advanceFormat){
       advanceMediaPlayer = new AVIPlayer();
       this.advanceFormat = advanceFormat;
    }

    @Override
    public void play(String fileToPlay, String formatToPlay) {
         advanceFormat.setFormartToPlay(fileToPlay);
         advanceFormat.setFormartToPlay(formatToPlay);
         advanceMediaPlayer.playAdvanceFormat(advanceFormat);
    }
}
