package defpackage;

/* JADX INFO: renamed from: rH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7337rH1 extends AbstractC3944ec3 {
    public final C1662Pz0 a;

    public C7337rH1(C1662Pz0 c1662Pz0) {
        this.a = c1662Pz0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7337rH1) && AbstractC2894ag3.b(this.a, ((C7337rH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InviteIncoming(invite=" + this.a + ")";
    }
}
