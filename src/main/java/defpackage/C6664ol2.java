package defpackage;

/* JADX INFO: renamed from: ol2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6664ol2 {
    public final double a;
    public final long b;

    public C6664ol2(double d, long j) {
        this.a = d;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6664ol2)) {
            return false;
        }
        C6664ol2 c6664ol2 = (C6664ol2) obj;
        return Double.compare(this.a, c6664ol2.a) == 0 && this.b == c6664ol2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pace(workPerSpeech=");
        sb.append(this.a);
        sb.append(", loadMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
