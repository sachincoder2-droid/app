package defpackage;

/* JADX INFO: renamed from: pz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6987pz1 extends AbstractC8058tz1 {
    public final C9185yA1 a;

    public C6987pz1(C9185yA1 c9185yA1) {
        this.a = c9185yA1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6987pz1) && AbstractC2894ag3.b(this.a, ((C6987pz1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Repeat(job=" + this.a + ")";
    }
}
