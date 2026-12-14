package defpackage;

/* JADX INFO: renamed from: gu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4558gu2 extends Y73 {
    public final AbstractC0493Es2 a;
    public final int b;

    public C4558gu2(AbstractC0493Es2 abstractC0493Es2, int i) {
        this.a = abstractC0493Es2;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4558gu2)) {
            return false;
        }
        C4558gu2 c4558gu2 = (C4558gu2) obj;
        return AbstractC2894ag3.b(this.a, c4558gu2.a) && this.b == c4558gu2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Fail(reason=" + this.a + ", saved=" + this.b + ")";
    }
}
