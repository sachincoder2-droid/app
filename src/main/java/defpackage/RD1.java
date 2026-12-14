package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RD1 implements SD1 {
    public final int a;
    public final long b;

    public RD1(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RD1)) {
            return false;
        }
        RD1 rd1 = (RD1) obj;
        return this.a == rd1.a && this.b == rd1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Wrong(freeLeft=");
        sb.append(this.a);
        sb.append(", waitMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
