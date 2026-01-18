package LLDParkingLot.factories;

import LLDParkingLot.Models.Enums.SpotAssignmentStrategyType;
import LLDParkingLot.Repositories.ParkingLotRepository;
import LLDParkingLot.Strategies.CheapestSpotAssignmentStrategy;
import LLDParkingLot.Strategies.RandomSpotAssignmentStrategy;
import LLDParkingLot.Strategies.SpotAssignmentStrategy;

public class SpotAssignmentStrategyFactory {
    //This is the factory to create the right Strategy for the user.

    public static SpotAssignmentStrategy getSpotAssignmentStrategy(
            SpotAssignmentStrategyType spotAssigmentStrategyType, ParkingLotRepository parkingLotRepository) {
        if (spotAssigmentStrategyType.equals(SpotAssignmentStrategyType.RANDOM)) {
            return new RandomSpotAssignmentStrategy(parkingLotRepository);
        } else if (spotAssigmentStrategyType.equals(SpotAssignmentStrategyType.CHEAPEST)) {
            return new CheapestSpotAssignmentStrategy();
        }
        return null;
    }
}
