package defpackage;

/* JADX INFO: renamed from: pA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6775pA2 {
    public final C0950Jd a;
    public final long b;
    public final SA2 c;

    static {
        YJ1 yj1 = AbstractC3389cY1.a;
    }

    public C6775pA2(C0950Jd c0950Jd, long j, SA2 sa2) {
        this.a = c0950Jd;
        this.b = Pa3.d(c0950Jd.O.length(), j);
        this.c = sa2 != null ? new SA2(Pa3.d(c0950Jd.O.length(), sa2.a)) : null;
    }

    public static C6775pA2 a(C6775pA2 c6775pA2, C0950Jd c0950Jd, long j, int i) {
        if ((i & 1) != 0) {
            c0950Jd = c6775pA2.a;
        }
        if ((i & 2) != 0) {
            j = c6775pA2.b;
        }
        SA2 sa2 = (i & 4) != 0 ? c6775pA2.c : null;
        c6775pA2.getClass();
        return new C6775pA2(c0950Jd, j, sa2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6775pA2)) {
            return false;
        }
        C6775pA2 c6775pA2 = (C6775pA2) obj;
        return SA2.a(this.b, c6775pA2.b) && AbstractC2894ag3.b(this.c, c6775pA2.c) && AbstractC2894ag3.b(this.a, c6775pA2.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = SA2.c;
        int iB = PU1.b(this.b, iHashCode, 31);
        SA2 sa2 = this.c;
        return iB + (sa2 != null ? Long.hashCode(sa2.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) SA2.g(this.b)) + ", composition=" + this.c + ')';
    }

    public C6775pA2(long j, int i, String str) {
        this(new C0950Jd(6, (i & 1) != 0 ? "" : str, null), (i & 2) != 0 ? SA2.b : j, (SA2) null);
    }
}
