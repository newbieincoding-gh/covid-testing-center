package covidtestingcenter.strategy;

import covidtestingcenter.models.Coordinates;

public class EuclideanDistanceStrategy implements IDistanceCalculationStrategy {
    @Override
    public Double calculateDistance(Coordinates coord1, Coordinates coord2) {
        return Math.sqrt(Math.pow(coord1.getX() - coord2.getX(), 2) + Math.pow(coord1.getY() - coord2.getY(), 2));
    }
}
