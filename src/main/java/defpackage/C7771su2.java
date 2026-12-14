package defpackage;

/* JADX INFO: renamed from: su2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7771su2 extends AbstractC8575vu2 {
    public final C0584Fp1 a;

    public C7771su2(C0584Fp1 c0584Fp1) {
        this.a = c0584Fp1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7771su2) && AbstractC2894ag3.b(this.a, ((C7771su2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Preparing(offer=" + this.a + ")";
    }
}
