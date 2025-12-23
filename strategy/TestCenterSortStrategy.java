package covidtestingcenter.strategy;

import java.util.List;

import covidtestingcenter.models.Coordinates;
import covidtestingcenter.models.TestCenter;

public interface TestCenterSortStrategy {
    List<TestCenter> sort(Coordinates userLocation, List<TestCenter> testCenters);
}
