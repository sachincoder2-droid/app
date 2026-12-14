package defpackage;

/* JADX INFO: renamed from: xW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9005xW1 extends Qg3 {
    public final String a;
    public final int b;
    public final int c;

    public C9005xW1(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9005xW1)) {
            return false;
        }
        C9005xW1 c9005xW1 = (C9005xW1) obj;
        return AbstractC2894ag3.b(this.a, c9005xW1.a) && this.b == c9005xW1.b && this.c == c9005xW1.c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Dispute(room=" + this.a + ", seq=" + this.b + ", why=" + PU1.m(this.c) + ")";
    }
}
