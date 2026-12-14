package defpackage;

/* JADX INFO: renamed from: kl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5591kl1 extends AbstractC9167y63 {
    public final boolean b;
    public final boolean c;

    public C5591kl1(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5591kl1)) {
            return false;
        }
        C5591kl1 c5591kl1 = (C5591kl1) obj;
        return this.b == c5591kl1.b && this.c == c5591kl1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TurnedOff(wasOn=");
        sb.append(this.b);
        sb.append(", wasOpen=");
        return PU1.e(sb, this.c, ")");
    }
}
