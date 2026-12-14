package defpackage;

/* JADX INFO: renamed from: wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8808wm {
    public final int a;
    public final int b;

    public C8808wm(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8808wm)) {
            return false;
        }
        C8808wm c8808wm = (C8808wm) obj;
        return this.a == c8808wm.a && this.b == c8808wm.b;
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureSettings{cameraMode=");
        sb.append(this.a);
        sb.append(", requiredMaxBitDepth=");
        return AbstractC3708dj.l(sb, this.b, "}");
    }
}
