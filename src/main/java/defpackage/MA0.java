package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class MA0 {
    public final KA0 a;

    public MA0(KA0 ka0) {
        this.a = ka0;
    }

    public static MA0 a(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new MA0(new LA0(obj)) : new MA0(new KA0(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MA0)) {
            return false;
        }
        return this.a.equals(((MA0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
