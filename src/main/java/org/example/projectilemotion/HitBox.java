package org.example.projectilemotion;

public class HitBox {
    private double Xposition;
    private double Yposition;
    private double[] Xrange;
    private double[] Yrange;
    private boolean scoring;
    // private Rectangle visualRectangle;
    // for testing purposes ^
    private Cup cup;

    public HitBox(int xposition, Cup cup, boolean scoring, double[] yrange, int yposition, double[] xrange) {
        Xposition = xposition;
        this.cup = null;
        this.scoring = false;
        Yrange = yrange;
        Yposition = yposition;
        Xrange = xrange;

        //visualRectangle = new Rectangle(xposition + Xrange[0],yposition+ Yrange[0], Math.abs(Xrange[1] - Xrange[0]),Math.abs(Yrange[1] - Yrange[0]) );

    }

    public HitBox(double xposition, double yposition, double[] xrange, double[] yrange, boolean scoring, Cup cup) {
        Xposition = xposition;
        Yposition = yposition;
        Xrange = xrange;
        Yrange = yrange;
        this.scoring = scoring;
        this.cup = cup;
       // visualRectangle = new Rectangle(xposition + Xrange[0],yposition+ Yrange[0], Math.abs(Xrange[1] - Xrange[0]),Math.abs(Yrange[1] - Yrange[0]));
    }


    public boolean IsColliding(double ballFinalX, double ballFinalY, double radius){
        double left = Xposition + Xrange[0];
        double right = Xposition + Xrange[1];

        double top = Yposition + Xrange[0];
        double bottom = Yposition + Yrange[1];

        double closestX = Math.max(left, Math.min(ballFinalX, right));

        double closestY = Math.max(top, Math.min(ballFinalY, bottom));

        double distanceX = ballFinalX - closestX;
        double distanceY = ballFinalY - closestY;

        boolean isColliding = distanceX * distanceX + distanceY * distanceY <= radius * radius;

        if (isColliding && isScoring()) {
            cup.setScored(true);
            System.out.println("this cup was Scored");
        }

        return isColliding;
    }

    public boolean isScoring(){
        return scoring;
    }

    public void setScoring(boolean scoring) {
        this.scoring = scoring;
    }

//    public Rectangle getVisualRectangle() {
//        return visualRectangle;
//    }

    public Cup getCup() {
        return cup;
    }
}
