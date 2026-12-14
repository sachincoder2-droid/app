package defpackage;

/* JADX INFO: renamed from: mV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6052mV {
    public final boolean a;
    public final long b;
    public final long c;

    public C6052mV(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6052mV)) {
            return false;
        }
        C6052mV c6052mV = (C6052mV) obj;
        return this.a == c6052mV.a && this.b == c6052mV.b && this.c == c6052mV.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(looping=");
        sb.append(this.a);
        sb.append(", spanMs=");
        sb.append(this.b);
        sb.append(", ageMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
