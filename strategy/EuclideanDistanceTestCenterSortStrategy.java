package covidtestingcenter.strategy;

import java.util.List;

import covidtestingcenter.models.Coordinates;
import covidtestingcenter.models.TestCenter;

public class EuclideanDistanceTestCenterSortStrategy implements TestCenterSortStrategy {
    private IDistanceCalculationStrategy distanceCalculationStrategy;

    public EuclideanDistanceTestCenterSortStrategy() {
        this.distanceCalculationStrategy = new EuclideanDistanceStrategy();
    }

    @Override
    public List<TestCenter> sort(Coordinates userLocation, List<TestCenter> testCenters) {
        testCenters.sort((testCenter1, testCenter2) -> {
            Double distance1 = distanceCalculationStrategy.calculateDistance(userLocation, testCenter1.getCoordinates());
            Double distance2 = distanceCalculationStrategy.calculateDistance(userLocation, testCenter2.getCoordinates());
            return distance1.compareTo(distance2);
        });
        return testCenters;
    }
}
