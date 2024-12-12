package Droids;

import java.util.List;

public class MedicDroid extends Droid {
    public MedicDroid(String name) {
        super(name, 120, 10, 10, 0);

    }

    public boolean isMedic() {
        return true;
    }
}
