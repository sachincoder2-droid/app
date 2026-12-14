package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RO2 extends VO2 {
    public final C5706lB1 a;

    public RO2(C5706lB1 c5706lB1) {
        this.a = c5706lB1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RO2) && AbstractC2894ag3.b(this.a, ((RO2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(pending=" + this.a + ")";
    }
}
