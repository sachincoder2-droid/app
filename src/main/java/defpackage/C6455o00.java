package defpackage;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6455o00 {
    public final DisplayCutout a;

    public C6455o00(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6455o00.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((C6455o00) obj).a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
