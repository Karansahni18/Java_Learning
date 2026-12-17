public interface Playable {

    void play();

    default void stop() {
        System.out.println("Stopped Playing...");
    }

    class MusicPlayer implements Playable {

        @Override
        public void play() {
            System.out.println("Playing Music...");
        }

        @Override
        public void stop() {
            Playable.super.stop();
        }
    }

    class VideoPlayer implements Playable {

        @Override
        public void play() {
            System.out.println("Playing Video...");
        }

        @Override
        public void stop() {
            Playable.super.stop();
        }
    }

    class Game implements Playable {

        @Override
        public void play() {
            System.out.println("Playing Game...");
        }

        @Override
        public void stop() {
            System.out.println("Game stopped");
        }
    }
}
