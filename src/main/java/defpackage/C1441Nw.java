package defpackage;

/* JADX INFO: renamed from: Nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1441Nw {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public C1441Nw(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public static C1441Nw a(C1441Nw c1441Nw, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = c1441Nw.a;
        }
        if ((i & 2) != 0) {
            z2 = c1441Nw.b;
        }
        if ((i & 4) != 0) {
            z3 = c1441Nw.c;
        }
        c1441Nw.getClass();
        return new C1441Nw(z, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1441Nw)) {
            return false;
        }
        C1441Nw c1441Nw = (C1441Nw) obj;
        return this.a == c1441Nw.a && this.b == c1441Nw.b && this.c == c1441Nw.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Track(announced=");
        sb.append(this.a);
        sb.append(", placed=");
        sb.append(this.b);
        sb.append(", connected=");
        return PU1.e(sb, this.c, ")");
    }
}
