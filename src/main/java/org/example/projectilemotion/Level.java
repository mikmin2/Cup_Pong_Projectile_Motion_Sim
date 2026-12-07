package org.example.projectilemotion;

public class Level {
    private int remainingUnscoredCups;
    private Cup[] cups;
    private int attemptsRemaining;
    private static int maxAttempts;
    

    /**
     * Creates the cups required for the selected level.
     * Each level contains a predefined number of cups
     * positioned at different horizontal and vertical coordinates.
     *
     * @param levelNumber the selected level number from 1 to 10
     * @return an array containing the cups for the selected level
     * @throws IllegalArgumentException if the level number is invalid
     */
    public void createLevel(int levelNumber) {

        cups = switch (levelNumber) {

            case 1 -> new Cup[]{
                    new Cup(380, 400, this)
            };

            case 2 -> new Cup[]{
                    new Cup(570, 400, this)
            };

            case 3 -> new Cup[]{
                    new Cup(450, 260, this)
            };

            case 4 -> new Cup[]{
                    new Cup(350, 400, this),
                    new Cup(550, 400, this)
            };

            case 5 -> new Cup[]{
                    new Cup(340, 440, this),
                    new Cup(540, 300, this)
            };

            case 6 -> new Cup[]{
                    new Cup(340, 300, this),
                    new Cup(540, 440, this)
            };

            case 7 -> new Cup[]{
                    new Cup(300, 440, this),
                    new Cup(440, 440, this),
                    new Cup(580, 440, this)
            };

            case 8 -> new Cup[]{
                    new Cup(300, 440, this),
                    new Cup(440, 330, this),
                    new Cup(580, 220, this)
            };

            case 9 -> new Cup[]{
                    new Cup(300, 250, this),
                    new Cup(440, 440, this),
                    new Cup(580, 250, this)
            };

            case 10 -> new Cup[]{
                    new Cup(220, 450, this),
                    new Cup(340, 320, this),
                    new Cup(460, 400, this),
                    new Cup(580, 200, this)
            };

            default -> throw new IllegalArgumentException(
                    "Invalid level number"
            );
        };
        remainingUnscoredCups = cups.length;
        maxAttempts = switch(levelNumber) {
            case 1, 2, 3 -> 3;
            case 4,5,6 -> 4;
            case 7,8,9 -> 5;
            case 10 -> 6;
            default -> 0;
        };
        attemptsRemaining = maxAttempts;
    }

    /**
     * decreases the scored value by one, eventually will also detect if a level has been won
     */
    public void cupWasScored() {
        if (this.remainingUnscoredCups > 0) {
            this.remainingUnscoredCups = this.remainingUnscoredCups - 1;
        }
        if (this.remainingUnscoredCups == 0) {
            System.out.println("you won!!!!");
        }
    }

    /**
     * resets the levels state to its initial state
     */
    public void resetLevel(){
        attemptsRemaining = maxAttempts;
        // runs a method in all the children cups to reset their scoring status and re-enable their scoring hitbox
        for (Cup cup : cups) {
            cup.resetScored();
        }
        remainingUnscoredCups = cups.length;
    }

    public int getAttemptsRemaining() {
        return attemptsRemaining;
    }

    public static int getMaxAttempts() {
        return maxAttempts;
    }

    /**
     * ran when a ball is shot, lowers the remaining attempt count and if there are no attempts remaining, returns true in order to trigger a separate game over method
     * @return if there are no attempts remaining
     */
    public boolean attemptMade(){
        attemptsRemaining--;
        return attemptsRemaining == 0;
    }

    /**
     * Retrieves the name associated with the selected level.
     * Each level has a unique name representing its
     * cup arrangement or challenge.
     *
     * @param levelNumber the selected level number from 1 to 10
     * @return the name of the selected level
     */
    public String getLevelName(int levelNumber) {

        String[] names = {
                "First Shot",
                "Long Distance",
                "Elevated Shot",
                "Double Target",
                "Ascending Targets",
                "Descending Targets",
                "Triple Target",
                "Staircase",
                "The Valley",
                "Final Challenge"
        };

        return names[levelNumber - 1];
    }

    public int getRemainingUnscoredCups() {
        return remainingUnscoredCups;
    }

    public Cup[] getCups() {
        return cups;
    }
}
