package defpackage;

/* JADX INFO: renamed from: sK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7617sK1 extends Ve3 {
    public final C7082qK1 a;

    public C7617sK1(C7082qK1 c7082qK1) {
        this.a = c7082qK1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7617sK1) && AbstractC2894ag3.b(this.a, ((C7617sK1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Go(offer=" + this.a + ")";
    }
}
