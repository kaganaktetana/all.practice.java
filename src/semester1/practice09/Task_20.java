package semester1.practice09;

public class Task_20 {

    public static class AudioTrack {
        private final String title;
        private final String artist;
        private final int durationSeconds;

        public AudioTrack(String title, String artist,
                          int durationSeconds) {
            this.title = title;
            this.artist = artist;
            this.durationSeconds = Math.max(0, durationSeconds);
        }

        public int getDurationSeconds() {
            return durationSeconds;
        }

        public String formatTime() {
            int minutes = durationSeconds / 60;
            int seconds = durationSeconds % 60;

            return String.format("%02d:%02d", minutes, seconds);
        }

        @Override
        public String toString() {
            return title + " - " + artist +
                    " [" + formatTime() + "]";
        }
    }

    public static class Playlist {
        private String name;
        private final AudioTrack[] tracks;
        private int trackCount;

        public Playlist(String name, int capacity) {
            this.name = name;
            this.tracks = new AudioTrack[Math.max(0, capacity)];
            this.trackCount = 0;
        }

        public void addTrack(AudioTrack track) {
            if (track == null) {
                System.out.println("Track cannot be null!");
                return;
            }

            if (trackCount < tracks.length) {
                tracks[trackCount] = track;
                trackCount++;
            } else {
                System.out.println("Playlist is full!");
            }
        }

        public int getTotalDurationSeconds() {
            int total = 0;

            for (int i = 0; i < trackCount; i++) {
                total += tracks[i].getDurationSeconds();
            }

            return total;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder();

            result.append("===== PLAYLIST: ")
                    .append(name).append(" =====\n");

            for (int i = 0; i < trackCount; i++) {
                result.append(i + 1).append(". ")
                        .append(tracks[i]).append("\n");
            }

            int totalSeconds = getTotalDurationSeconds();

            result.append("-----------------------------\n");
            result.append("Total duration: ")
                    .append(totalSeconds / 60)
                    .append(" min ")
                    .append(totalSeconds % 60)
                    .append(" sec");

            return result.toString();
        }
    }

    public static void main(String[] args) {

        Playlist playlist = new Playlist("My Favorite Songs", 5);

        AudioTrack track1 = new AudioTrack(
                "Blinding Lights", "The Weeknd", 200
        );

        AudioTrack track2 = new AudioTrack(
                "Shape of You", "Ed Sheeran", 235
        );

        AudioTrack track3 = new AudioTrack(
                "Believer", "Imagine Dragons", 204
        );

        AudioTrack track4 = new AudioTrack(
                "Perfect", "Ed Sheeran", 263
        );

        playlist.addTrack(track1);
        playlist.addTrack(track2);
        playlist.addTrack(track3);
        playlist.addTrack(track4);

        System.out.println(playlist);
    }
}
