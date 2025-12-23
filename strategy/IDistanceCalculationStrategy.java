package covidtestingcenter.strategy;

import covidtestingcenter.models.Coordinates;

public interface IDistanceCalculationStrategy {
    Double calculateDistance(Coordinates coord1, Coordinates coord2);
}
