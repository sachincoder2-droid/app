package defpackage;

/* JADX INFO: renamed from: Xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2421Xh extends AbstractC2525Yh {
    public final C0854If a;
    public final String b;

    public C2421Xh(C0854If c0854If, String str) {
        this.a = c0854If;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2421Xh)) {
            return false;
        }
        C2421Xh c2421Xh = (C2421Xh) obj;
        return AbstractC2894ag3.b(this.a, c2421Xh.a) && AbstractC2894ag3.b(this.b, c2421Xh.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Redirect(entry=" + this.a + ", said=" + this.b + ")";
    }
}
