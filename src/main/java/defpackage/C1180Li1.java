package defpackage;

/* JADX INFO: renamed from: Li1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1180Li1 extends AbstractC1283Mi1 {
    public final C0140Bi1 a;
    public final boolean b;

    public C1180Li1(C0140Bi1 c0140Bi1, boolean z) {
        this.a = c0140Bi1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1180Li1)) {
            return false;
        }
        C1180Li1 c1180Li1 = (C1180Li1) obj;
        return AbstractC2894ag3.b(this.a, c1180Li1.a) && this.b == c1180Li1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Lost(ev=" + this.a + ", started=" + this.b + ")";
    }
}
