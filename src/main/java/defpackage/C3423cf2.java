package defpackage;

/* JADX INFO: renamed from: cf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3423cf2 {
    public final QX1 a;
    public final C4767hg2 b;

    public C3423cf2(QX1 qx1, C4767hg2 c4767hg2) {
        this.a = qx1;
        this.b = c4767hg2;
    }

    public static C3423cf2 a(C3423cf2 c3423cf2, QX1 qx1) {
        C4767hg2 c4767hg2 = c3423cf2.b;
        c3423cf2.getClass();
        return new C3423cf2(qx1, c4767hg2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3423cf2)) {
            return false;
        }
        C3423cf2 c3423cf2 = (C3423cf2) obj;
        return AbstractC2894ag3.b(this.a, c3423cf2.a) && AbstractC2894ag3.b(this.b, c3423cf2.b);
    }

    public final int hashCode() {
        QX1 qx1 = this.a;
        return this.b.hashCode() + ((qx1 == null ? 0 : qx1.hashCode()) * 31);
    }

    public final String toString() {
        return "SnakesData(current=" + this.a + ", stats=" + this.b + ")";
    }

    public /* synthetic */ C3423cf2() {
        this(null, new C4767hg2(0, 0));
    }
}
