package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PT {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public PT(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PT)) {
            return false;
        }
        PT pt = (PT) obj;
        return C8427vM.c(this.a, pt.a) && C8427vM.c(this.b, pt.b) && C8427vM.c(this.c, pt.c) && C8427vM.c(this.d, pt.d) && C8427vM.c(this.e, pt.e);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC2951au1.h(this.a, ", textColor=", sb);
        AbstractC2951au1.h(this.b, ", iconColor=", sb);
        AbstractC2951au1.h(this.c, ", disabledTextColor=", sb);
        AbstractC2951au1.h(this.d, ", disabledIconColor=", sb);
        sb.append((Object) C8427vM.i(this.e));
        sb.append(')');
        return sb.toString();
    }
}
