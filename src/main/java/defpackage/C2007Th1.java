package defpackage;

/* JADX INFO: renamed from: Th1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2007Th1 {
    public final int a;
    public final long b;
    public final int c;

    public /* synthetic */ C2007Th1(int i, int i2, int i3, long j) {
        this((i2 & 2) != 0 ? 0L : j, (i2 & 1) != 0 ? 0 : i, 2);
    }

    public static C2007Th1 a(C2007Th1 c2007Th1, int i, long j, int i2) {
        if ((i2 & 1) != 0) {
            i = c2007Th1.a;
        }
        return new C2007Th1(j, i, c2007Th1.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2007Th1)) {
            return false;
        }
        C2007Th1 c2007Th1 = (C2007Th1) obj;
        return this.a == c2007Th1.a && this.b == c2007Th1.b && this.c == c2007Th1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + PU1.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(stage=");
        sb.append(this.a);
        sb.append(", handledMs=");
        sb.append(this.b);
        sb.append(", generation=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }

    public C2007Th1(long j, int i, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
