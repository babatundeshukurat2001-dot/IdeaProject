
public class GeopoliticalZoneFinder {

    public GeopoliticalZone findZone(String state) {

        if (state == null || state.trim().isEmpty()) {
            return null;
        }

        for (GeopoliticalZone zone : GeopoliticalZone.values()) {

            if (zone.containsState(state)) {
                return zone;
            }
        }

        return null;
    }
}
