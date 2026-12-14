package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ME1 {
    public final String a;
    public final boolean b;
    public final long c;

    public ME1(long j, String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ME1)) {
            return false;
        }
        ME1 me1 = (ME1) obj;
        return AbstractC2894ag3.b(this.a, me1.a) && this.b == me1.b && this.c == me1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(model=");
        sb.append(this.a);
        sb.append(", sees=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
