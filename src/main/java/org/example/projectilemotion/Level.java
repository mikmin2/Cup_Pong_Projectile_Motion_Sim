package org.example.projectilemotion;

public class Level {
    private int remainingUnscoredCups;
    private Cup[] cups;

    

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

            case 1:
                yield new Cup[]{
                        new Cup(380, 400,this)
                };

            case 2:
                yield new Cup[]{
                        new Cup(570, 400,this)
                };

            case 3:
                yield new Cup[]{
                        new Cup(450, 260,this)
                };

            case 4:
                yield new Cup[]{
                        new Cup(350, 400,this),
                        new Cup(550, 400,this)
                };

            case 5:
                yield new Cup[]{
                        new Cup(340, 440,this),
                        new Cup(540, 300,this)
                };

            case 6:
                yield  new Cup[]{
                        new Cup(340, 300,this),
                        new Cup(540, 440,this)
                };

            case 7:
                yield new Cup[]{
                        new Cup(300, 440,this),
                        new Cup(440, 440,this),
                        new Cup(580, 440,this)
                };

            case 8:
                yield new Cup[]{
                        new Cup(300, 440,this),
                        new Cup(440, 330,this),
                        new Cup(580, 220,this)
                };

            case 9:
                yield new Cup[]{
                        new Cup(300, 250,this),
                        new Cup(440, 440,this),
                        new Cup(580, 250,this)
                };

            case 10:
                yield new Cup[]{
                        new Cup(220, 450,this),
                        new Cup(340, 320,this),
                        new Cup(460, 400,this),
                        new Cup(580, 200,this)
                };

            default:
                throw new IllegalArgumentException(
                        "Invalid level number"
                );
        };
        remainingUnscoredCups = cups.length;
    }

    /**
     * decreases the scored value by one
     */
    public void cupWasScored() {
        if (this.remainingUnscoredCups > 0) {
            this.remainingUnscoredCups = this.remainingUnscoredCups - 1;
        }
    }

    /**
     * Determines the maximum number of remainingUnscoredCups allowed
     * for the selected level.
     *
     * The number of remainingUnscoredCups increases as the number
     * of cups increases throughout the game.
     *
     * @param levelNumber the selected level number from 1 to 10
     * @return the maximum number of remainingUnscoredCups allowed
     * @throws IllegalArgumentException if the level number is invalid
     */
    public int getMaxAttempts(int levelNumber) {

        if (levelNumber < 1 || levelNumber > 10) {

            throw new IllegalArgumentException(
                    "Invalid level number"
            );
        }
        if (levelNumber <= 3) {
            return 3;
        } else if (levelNumber <= 6) {
            return 4;
        } else if (levelNumber <= 9) {
            return 5;
        } else {
            return 6;
        }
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
