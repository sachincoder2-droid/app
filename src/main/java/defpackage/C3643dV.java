package defpackage;

/* JADX INFO: renamed from: dV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3643dV {
    public final String a;
    public final int b;
    public final ZW c;

    public C3643dV(String str, int i, ZW zw) {
        this.a = str;
        this.b = i;
        this.c = zw;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3643dV)) {
            return false;
        }
        C3643dV c3643dV = (C3643dV) obj;
        return AbstractC2894ag3.b(this.a, c3643dV.a) && this.b == c3643dV.b && AbstractC2894ag3.b(this.c, c3643dV.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(0L, PU1.b(0L, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Row(file=" + this.a + ", index=" + this.b + ", startMs=0, endMs=0, record=" + this.c + ")";
    }
}
