package defpackage;

/* JADX INFO: renamed from: ev2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4026ev2 extends AbstractC6168mv2 {
    public final C0584Fp1 a;

    public C4026ev2(C0584Fp1 c0584Fp1) {
        this.a = c0584Fp1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4026ev2) && AbstractC2894ag3.b(this.a, ((C4026ev2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Connecting(offer=" + this.a + ")";
    }
}
