package defpackage;

/* JADX INFO: renamed from: hl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4789hl1 extends AbstractC9167y63 {
    public final boolean b;
    public final boolean c;

    public C4789hl1(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4789hl1)) {
            return false;
        }
        C4789hl1 c4789hl1 = (C4789hl1) obj;
        return this.b == c4789hl1.b && this.c == c4789hl1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Name(wasOpen=");
        sb.append(this.b);
        sb.append(", turnedOn=");
        return PU1.e(sb, this.c, ")");
    }
}
