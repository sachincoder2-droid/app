package defpackage;

/* JADX INFO: renamed from: Vm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2234Vm0 {
    public final int a;

    public C2234Vm0(int i) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Provided count ", i, " should be larger than zero").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2234Vm0) {
            if (this.a == ((C2234Vm0) obj).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
