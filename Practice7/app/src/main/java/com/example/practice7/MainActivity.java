package com.example.practice7;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnPlayPause , btnStop ;
    ImageView imgArtist ;
    TextView tvArtistName , tvSongName ;
    MediaPlayer mPlayer ;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState) ;
        setContentView(R.layout.activity_main);

        btnPlayPause = findViewById(R.id.btnPlay) ;
        btnStop = findViewById(R.id.btnStop) ;
        imgArtist = findViewById(R.id.imgArtist) ;
        tvArtistName = findViewById(R.id.tvArtistName) ;
        tvSongName = findViewById(R.id.tvSongName) ;

        mPlayer = MediaPlayer.create(this , R.raw.song1) ;

        btnPlayPause.setOnClickListener(v -> playPause());
        btnStop.setOnClickListener(v -> stopSong());
    }
    public void playPause() {
        //If it is already playing we need to pause it
        if(mPlayer.isPlaying()) {
            mPlayer.pause() ;
            btnPlayPause.setText("Play") ;
            Toast.makeText(this , "Paused !" , Toast.LENGTH_SHORT).show() ;
        } else {
            mPlayer.start() ;
            btnPlayPause.setText("Pause") ;
            Toast.makeText(this , "Playing" , Toast.LENGTH_SHORT).show() ;
        }
    }

    public void stopSong() {
        mPlayer.stop() ;
        mPlayer = MediaPlayer.create(this , R.raw.song1) ;
        btnPlayPause.setText("Play") ;
        Toast.makeText(this , "Stopped" , Toast.LENGTH_SHORT).show() ;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy() ;
        if(mPlayer != null) {
            mPlayer.release() ;
        }
        mPlayer = null ;
    }
}