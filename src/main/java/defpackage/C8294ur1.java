package defpackage;

/* JADX INFO: renamed from: ur1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8294ur1 implements InterfaceC8830wr1 {
    public final double a;
    public final long b;
    public final long c;

    public /* synthetic */ C8294ur1(double d, long j) {
        this(d, j, -1L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8294ur1)) {
            return false;
        }
        C8294ur1 c8294ur1 = (C8294ur1) obj;
        return Double.compare(this.a, c8294ur1.a) == 0 && this.b == c8294ur1.b && this.c == c8294ur1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooSlow(rtf=");
        sb.append(this.a);
        sb.append(", firstAudioMs=");
        sb.append(this.b);
        sb.append(", loadMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }

    public C8294ur1(double d, long j, long j2) {
        this.a = d;
        this.b = j;
        this.c = j2;
    }
}
