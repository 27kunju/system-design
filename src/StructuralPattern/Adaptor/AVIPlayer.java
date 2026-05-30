package StructuralPattern.Adaptor;

public class AVIPlayer implements  AdvanceMediaPlayer{
    @Override
    public void playAdvanceFormat(AdvanceFormat advanceFormat) {
        System.out.println("playing using Advance media player" + advanceFormat.getFileToPlay() + "."+ advanceFormat.getFormartToPlay() + " in resolution" + advanceFormat.getResolution());
    }
}
