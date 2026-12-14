package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OK {
    public final int a;
    public final long b;

    public /* synthetic */ OK(int i) {
        this(i, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OK)) {
            return false;
        }
        OK ok = (OK) obj;
        return this.a == ok.a && this.b == ok.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reason(kind=");
        sb.append(NK.m(this.a));
        sb.append(", resetsAtMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }

    public OK(int i, long j) {
        this.a = i;
        this.b = j;
    }
}
