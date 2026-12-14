package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EH1 extends AbstractC3944ec3 {
    public final FW1 a;

    public EH1(FW1 fw1) {
        this.a = fw1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EH1) && AbstractC2894ag3.b(this.a, ((EH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RoomState(room=" + this.a + ")";
    }
}
