package Droids;

import java.util.List;

public class SpyDroid extends Droid {
    public SpyDroid(String name) {
        super(name, 70, 10, 25, 0.35);
    }
    public boolean isSpy() {
        return true;
    }
}
