package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PZ1 {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;

    public PZ1(int i, int i2, int i3, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PZ1)) {
            return false;
        }
        PZ1 pz1 = (PZ1) obj;
        return this.a == pz1.a && this.b == pz1.b && this.c == pz1.c && this.d == pz1.d && this.e == pz1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + PU1.b(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Report(sent=");
        sb.append(this.a);
        sb.append(", replaced=");
        sb.append(this.b);
        sb.append(", queueWaits=");
        sb.append(this.c);
        sb.append(", avgBytes=");
        sb.append(this.d);
        sb.append(", ageMaxMs=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
