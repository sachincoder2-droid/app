package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YV1 {
    public final long a = C8427vM.h;
    public final OV1 b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YV1)) {
            return false;
        }
        YV1 yv1 = (YV1) obj;
        return C8427vM.c(this.a, yv1.a) && AbstractC2894ag3.b(this.b, yv1.b);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        int iHashCode = Long.hashCode(this.a) * 31;
        OV1 ov1 = this.b;
        return iHashCode + (ov1 != null ? ov1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        AbstractC2951au1.h(this.a, ", rippleAlpha=", sb);
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
