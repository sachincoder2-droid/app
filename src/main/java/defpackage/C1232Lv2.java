package defpackage;

/* JADX INFO: renamed from: Lv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1232Lv2 extends AbstractC1336Mv2 {
    public final AbstractC0493Es2 a;
    public final int b;

    public C1232Lv2(AbstractC0493Es2 abstractC0493Es2, int i) {
        this.a = abstractC0493Es2;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1232Lv2)) {
            return false;
        }
        C1232Lv2 c1232Lv2 = (C1232Lv2) obj;
        return AbstractC2894ag3.b(this.a, c1232Lv2.a) && this.b == c1232Lv2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Failed(reason=" + this.a + ", count=" + this.b + ")";
    }
}
