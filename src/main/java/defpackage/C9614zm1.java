package defpackage;

/* JADX INFO: renamed from: zm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9614zm1 extends AbstractC0260Cm1 {
    public final AbstractC0493Es2 a;

    public C9614zm1(AbstractC0493Es2 abstractC0493Es2) {
        this.a = abstractC0493Es2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9614zm1) && AbstractC2894ag3.b(this.a, ((C9614zm1) obj).a);
    }

    public final int hashCode() {
        AbstractC0493Es2 abstractC0493Es2 = this.a;
        if (abstractC0493Es2 == null) {
            return 0;
        }
        return abstractC0493Es2.hashCode();
    }

    public final String toString() {
        return "OpenTap(fix=" + this.a + ")";
    }
}
