import java.util.*;
import java.util.stream.Collectors;

public class Delivery {
    private final Map<String, Parcel> parcels = new HashMap<>();

    public void add(Parcel x) {
        if (parcels.containsKey(x.getTrackNumber())) {
            throw new IllegalArgumentException("Посылка с трек-номером " + x.getTrackNumber() + " уже существует");
        }
        parcels.put(x.getTrackNumber(), x);
    }

    public Optional<Parcel> findByTrackNumber(String trackNumber) {
        return Optional.ofNullable(parcels.get(trackNumber));
    }

    public boolean remove(String trackNumber) {
        return parcels.remove(trackNumber) != null;
    }

    public List<Parcel> getAll() {
        return new ArrayList<>(parcels.values());
    }

    public List<String> undeliveredTo(String city) {
        return parcels.values().stream()
                .filter(p -> !p.isDelivered() && p.getCity().equals(city))
                .sorted(Comparator.comparingInt(Parcel::getWeightGrams).reversed())
                .map(Parcel::getTrackNumber)
                .collect(Collectors.toList());
    }

    public Map<String, List<Parcel>> groupByCity() {
        return parcels.values().stream()
                .collect(Collectors.groupingBy(Parcel::getCity));
    }
}