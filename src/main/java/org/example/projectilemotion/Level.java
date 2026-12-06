package org.example.projectilemotion;

public class Level {

    /**
     * Creates the cups required for the selected level.
     * Each level contains a predefined number of cups
     * positioned at different horizontal and vertical coordinates.
     *
     * @param levelNumber the selected level number from 1 to 10
     * @return an array containing the cups for the selected level
     * @throws IllegalArgumentException if the level number is invalid
     */
    public Cup[] createLevel(int levelNumber) {

        switch (levelNumber) {

            case 1:
                return new Cup[]{
                        new Cup(380, 400)
                };

            case 2:
                return new Cup[]{
                        new Cup(570, 400)
                };

            case 3:
                return new Cup[]{
                        new Cup(450, 260)
                };

            case 4:
                return new Cup[]{
                        new Cup(350, 400),
                        new Cup(550, 400)
                };

            case 5:
                return new Cup[]{
                        new Cup(340, 440),
                        new Cup(540, 300)
                };

            case 6:
                return new Cup[]{
                        new Cup(340, 300),
                        new Cup(540, 440)
                };

            case 7:
                return new Cup[]{
                        new Cup(300, 440),
                        new Cup(440, 440),
                        new Cup(580, 440)
                };

            case 8:
                return new Cup[]{
                        new Cup(300, 440),
                        new Cup(440, 330),
                        new Cup(580, 220)
                };

            case 9:
                return new Cup[]{
                        new Cup(300, 250),
                        new Cup(440, 440),
                        new Cup(580, 250)
                };

            case 10:
                return new Cup[]{
                        new Cup(220, 450),
                        new Cup(340, 320),
                        new Cup(460, 400),
                        new Cup(580, 200)
                };

            default:
                throw new IllegalArgumentException(
                        "Invalid level number"
                );
        }
    }

    /**
     * Determines the maximum number of attempts allowed
     * for the selected level.
     *
     * The number of attempts increases as the number
     * of cups increases throughout the game.
     *
     * @param levelNumber the selected level number from 1 to 10
     * @return the maximum number of attempts allowed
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
}
