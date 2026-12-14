package defpackage;

/* JADX INFO: renamed from: Bf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0129Bf2 {
    public final boolean a;
    public final AbstractC6726p03 b;
    public final long c;

    public C0129Bf2(boolean z, AbstractC6726p03 abstractC6726p03, long j) {
        this.a = z;
        this.b = abstractC6726p03;
        this.c = j;
    }

    public static C0129Bf2 a(C0129Bf2 c0129Bf2, boolean z, AbstractC6726p03 abstractC6726p03, long j, int i) {
        if ((i & 1) != 0) {
            z = c0129Bf2.a;
        }
        if ((i & 2) != 0) {
            abstractC6726p03 = c0129Bf2.b;
        }
        if ((i & 4) != 0) {
            j = c0129Bf2.c;
        }
        c0129Bf2.getClass();
        return new C0129Bf2(z, abstractC6726p03, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0129Bf2)) {
            return false;
        }
        C0129Bf2 c0129Bf2 = (C0129Bf2) obj;
        return this.a == c0129Bf2.a && AbstractC2894ag3.b(this.b, c0129Bf2.b) && this.c == c0129Bf2.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        AbstractC6726p03 abstractC6726p03 = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (abstractC6726p03 == null ? 0 : abstractC6726p03.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ui(rolling=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", errorAt=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
