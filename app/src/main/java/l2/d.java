package l2;

import android.content.Context;
import android.view.View;

public interface d<V extends View> {
    V a(Context context);

    default float b() {
        return 0.0f;
    }

    default float c() {
        return 0.0f;
    }

    default int d() {
        return 0;
    }

    default int e() {
        return 17;
    }

    default int f() {
        return 0;
    }
}
