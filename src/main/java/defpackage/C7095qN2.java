package defpackage;

/* JADX INFO: renamed from: qN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7095qN2 {
    public final int a;
    public final String b;
    public final long c;

    public /* synthetic */ C7095qN2(int i, String str) {
        this(0L, i, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7095qN2)) {
            return false;
        }
        C7095qN2 c7095qN2 = (C7095qN2) obj;
        return this.a == c7095qN2.a && AbstractC2894ag3.b(this.b, c7095qN2.b) && this.c == c7095qN2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceFault(kind=");
        sb.append(AbstractC7055qD2.u(this.a));
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", blockMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }

    public C7095qN2(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }
}
