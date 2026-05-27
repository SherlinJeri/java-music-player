package music;

import java.io.File;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MusicPlayer extends Application {

    private MediaPlayer mediaPlayer;
    private boolean isPlaying = false;

    @Override
    public void start(Stage stage) {

        // 🎵 Load music file (CHANGE PATH)
    	File file = new File("src/music/the_mountain-happy-birthday-508020.mp3");
    	Media media = new Media(file.toURI().toString());
    	mediaPlayer = new MediaPlayer(media);

        // 🎨 Album Art
        //ImageView album = new ImageView(new Image("https://i.imgur.com/8Km9tLL.jpg"));
    	ImageView album = new ImageView(new Image(new File("src/music/bday.png").toURI().toString()));
        album.setFitWidth(200);
        album.setFitHeight(200);

        // 🔄 Rotation Animation
        RotateTransition rotate = new RotateTransition(Duration.seconds(10), album);
        rotate.setByAngle(360);
        rotate.setCycleCount(Animation.INDEFINITE);
        rotate.setInterpolator(Interpolator.LINEAR);

        // ▶️ Play Button
        Button playBtn = new Button("Play");
        playBtn.setStyle("-fx-font-size:16; -fx-background-radius:20;");

        // ⏸️ Play/Pause Logic
        playBtn.setOnAction(e -> {
            if (!isPlaying) {
                mediaPlayer.play();
                rotate.play();
                playBtn.setText("Pause");
                isPlaying = true;
            } else {
                mediaPlayer.pause();
                rotate.pause();
                playBtn.setText("Play");
                isPlaying = false;
            }
        });

        // 🎚️ Slider (Progress)
        Slider slider = new Slider();
        slider.setPrefWidth(250);

        mediaPlayer.currentTimeProperty().addListener((obs, oldTime, newTime) -> {
            slider.setValue(newTime.toSeconds());
        });

        mediaPlayer.setOnReady(() -> {
            slider.setMax(mediaPlayer.getTotalDuration().toSeconds());
        });

        slider.setOnMousePressed(e -> mediaPlayer.pause());

        slider.setOnMouseReleased(e -> {
            mediaPlayer.seek(Duration.seconds(slider.getValue()));
            mediaPlayer.play();
        });

        // 🌫️ Fade Animation (on start)
        FadeTransition fade = new FadeTransition(Duration.seconds(2), album);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        // 📋 Song List (Simple)
        ListView<String> list = new ListView<>();
        list.getItems().addAll("Song 1 - Happy Birthday", "Song 2 - Travel ", "Song 3 - Motivation");

        // 🎨 Layout
        VBox root = new VBox(20, album, slider, playBtn, list);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5e6ca; -fx-padding:20;");

        Scene scene = new Scene(root, 400, 500);
        stage.setTitle("🎧 Chill Music Player");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}