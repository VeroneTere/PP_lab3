package Droids;

import java.util.List;

public class GuardianDroid extends Droid {
    public GuardianDroid(String name) {
        super(name, 130, 25, 17, 0);
    }
    public boolean isGuardian() {
        return true;
    }
}
