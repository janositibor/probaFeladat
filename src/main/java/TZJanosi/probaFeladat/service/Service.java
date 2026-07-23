package TZJanosi.probaFeladat.service;

import TZJanosi.probaFeladat.model.Restaurant;
import TZJanosi.probaFeladat.repository.RestaurantRepository;
import org.modelmapper.ModelMapper;

import java.util.List;

public class Service {
    private ModelMapper modelMapper;
    private RestaurantRepository restaurantRepository;

    public Service(ModelMapper modelMapper, RestaurantRepository restaurantRepository) {
        this.modelMapper = modelMapper;
        this.restaurantRepository = restaurantRepository;
    }

    public List<String> findAllRestaurants() {
        List<Restaurant> restaurants=restaurantRepository.findAll();

        return restaurants.stream().map(Restaurant::getName).toList();

    }
}
