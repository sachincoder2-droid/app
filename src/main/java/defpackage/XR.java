package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XR {
    public final UR a;
    public final boolean b;
    public final long c;

    public XR(UR ur, boolean z, long j) {
        this.a = ur;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR)) {
            return false;
        }
        XR xr = (XR) obj;
        return AbstractC2894ag3.b(this.a, xr.a) && this.b == xr.b && this.c == xr.c;
    }

    public final int hashCode() {
        UR ur = this.a;
        return Long.hashCode(this.c) + AbstractC7055qD2.i((ur == null ? 0 : ur.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentState(optIn=");
        sb.append(this.a);
        sb.append(", held=");
        sb.append(this.b);
        sb.append(", heldSince=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
