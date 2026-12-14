package defpackage;

/* JADX INFO: renamed from: lb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5811lb1 extends G03 {
    public final boolean b;
    public final boolean c;

    public C5811lb1(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5811lb1)) {
            return false;
        }
        C5811lb1 c5811lb1 = (C5811lb1) obj;
        return this.b == c5811lb1.b && this.c == c5811lb1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StricterOnly(stricter=");
        sb.append(this.b);
        sb.append(", owner=");
        return PU1.e(sb, this.c, ")");
    }

    public /* synthetic */ C5811lb1(boolean z) {
        this(z, false);
    }
}
