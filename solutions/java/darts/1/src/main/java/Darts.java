class Darts {
    int score(double xOfDart, double yOfDart) {
        double radius= Math.pow(xOfDart* xOfDart + yOfDart*yOfDart, 0.5);
        if(radius>10)
            return 0;
        else if(radius >5)
            return 1;
        else if (radius >1)
            return 5;
        else
            return 10;
    }
}
