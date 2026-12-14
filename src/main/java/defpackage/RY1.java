package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RY1 extends AbstractC5575kh3 {
    public final String a;
    public final long b;

    public RY1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RY1)) {
            return false;
        }
        RY1 ry1 = (RY1) obj;
        return AbstractC2894ag3.b(this.a, ry1.a) && this.b == ry1.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Long.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OtherApp(label=");
        sb.append(this.a);
        sb.append(", triggerAt=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
