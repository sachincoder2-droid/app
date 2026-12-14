package defpackage;

import android.view.Surface;

/* JADX INFO: renamed from: Bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0154Bm {
    public final int a;
    public final Surface b;

    public C0154Bm(int i, Surface surface) {
        this.a = i;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.b = surface;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0154Bm)) {
            return false;
        }
        C0154Bm c0154Bm = (C0154Bm) obj;
        return this.a == c0154Bm.a && this.b.equals(c0154Bm.b);
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Result{resultCode=" + this.a + ", surface=" + this.b + "}";
    }
}
