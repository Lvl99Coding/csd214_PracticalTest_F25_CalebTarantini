package repos;

import com.test.entities.VehicleEntity;

import java.util.*;

public class InMemoryVehicleRepository implements Repository{

    private final Map<Long, VehicleEntity> vehicles = new HashMap<>();
    Long nextId = 1L;

    @Override
    public Optional<VehicleEntity> findById(Long id) {
        return Optional.ofNullable(vehicles.get(id));
    }

    @Override
    public List<VehicleEntity> findAll() {
        return new ArrayList<>(vehicles.values());
    }

    @Override
    public VehicleEntity save(VehicleEntity entity) {
        if (entity.getId() == null || entity.getId() == 0L) {
            entity.setId(nextId++);
        }

        vehicles.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        vehicles.remove(id);
    }

}

