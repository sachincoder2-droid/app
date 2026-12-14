package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IH2 extends KH2 {
    public final int a;
    public final String b;
    public final long c;

    public IH2(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IH2)) {
            return false;
        }
        IH2 ih2 = (IH2) obj;
        return this.a == ih2.a && AbstractC2894ag3.b(this.b, ih2.b) && this.c == ih2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(reason=");
        sb.append(AbstractC7055qD2.x(this.a));
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", serverTimeMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }

    public /* synthetic */ IH2(int i, String str) {
        this(0L, i, str);
    }
}
