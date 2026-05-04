package cards;

import map.CityRepository;

import java.util.List;

public interface DestinationCardProvider {
    List<DestinationCard> create(CityRepository repo);
}