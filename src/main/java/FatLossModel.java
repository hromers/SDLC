import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class FatLossModel {
    private int lastAge = 30;
    private int lastRestingPulse = 60;
    private Equipment lastEquipment = Equipment.BIKE;
    private int startPulse;
    private int targetPulse;

    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public enum Equipment {
        BIKE("Велотренажер", 0),
        STEP("Степ-тренажер", 1),
        ROWING("Гребной тренажер", 2),
        ELLIPTICAL("Эллипсоид", 3);

        private final String name;
        private final int intensityAdjustmentPoints;

        Equipment(String name, int intensityAdjustmentPoints) {
            this.name = name;
            this.intensityAdjustmentPoints = intensityAdjustmentPoints;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void calculateAndSave(int age, int restingPulse, Equipment equipment) {
        lastAge = age;
        lastRestingPulse = restingPulse;
        lastEquipment = equipment;

        int maximumPulse = 220 - age;
        int reserve = maximumPulse - restingPulse;
        int adjustment = equipment.intensityAdjustmentPoints;
        startPulse = (int) Math.round(restingPulse + reserve * (50 + adjustment) / 100.0);
        targetPulse = (int) Math.round(restingPulse + reserve * (70 + adjustment) / 100.0);

        support.firePropertyChange(
            "calculationResult",
            null,
            startPulse + ":" + targetPulse
        );
    }

    public int getLastAge() {
        return lastAge;
    }

    public int getLastRestingPulse() {
        return lastRestingPulse;
    }

    public Equipment getLastEquipment() {
        return lastEquipment;
    }

    public int getStartPulse() {
        return startPulse;
    }

    public int getTargetPulse() {
        return targetPulse;
    }

}
