package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UO2 extends VO2 {
    public final C5706lB1 a;

    public UO2(C5706lB1 c5706lB1) {
        this.a = c5706lB1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UO2) && AbstractC2894ag3.b(this.a, ((UO2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Waiting(pending=" + this.a + ")";
    }
}
