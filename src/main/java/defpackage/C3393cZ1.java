package defpackage;

/* JADX INFO: renamed from: cZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3393cZ1 extends AbstractC6379nh3 {
    public final C7409rZ1 a;
    public final String b;
    public final int c;

    public C3393cZ1(C7409rZ1 c7409rZ1, String str, int i) {
        this.a = c7409rZ1;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3393cZ1)) {
            return false;
        }
        C3393cZ1 c3393cZ1 = (C3393cZ1) obj;
        return AbstractC2894ag3.b(this.a, c3393cZ1.a) && AbstractC2894ag3.b(this.b, c3393cZ1.b) && this.c == c3393cZ1.c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Retire(task=" + this.a + ", outcome=" + this.b + ", notice=" + PU1.n(this.c) + ")";
    }
}
