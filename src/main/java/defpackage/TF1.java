package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TF1 {
    public final Qg3 a;
    public final FW1 b;

    public TF1(FW1 fw1, Qg3 qg3) {
        this.a = qg3;
        this.b = fw1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TF1)) {
            return false;
        }
        TF1 tf1 = (TF1) obj;
        return AbstractC2894ag3.b(this.a, tf1.a) && AbstractC2894ag3.b(this.b, tf1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        FW1 fw1 = this.b;
        return iHashCode + (fw1 == null ? 0 : fw1.hashCode());
    }

    public final String toString() {
        return "RoomEvent(outcome=" + this.a + ", room=" + this.b + ")";
    }
}
