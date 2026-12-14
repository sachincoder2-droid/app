package defpackage;

/* JADX INFO: renamed from: Nl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1398Nl0 extends Ma3 {
    public final C1087Kl0 a;

    public C1398Nl0(C1087Kl0 c1087Kl0) {
        this.a = c1087Kl0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1398Nl0) && AbstractC2894ag3.b(this.a, ((C1398Nl0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "HasLocalChanges(changes=" + this.a + ")";
    }
}
