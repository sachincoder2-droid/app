package defpackage;

/* JADX INFO: renamed from: dg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3694dg0 implements InterfaceC4497gg0 {
    public final C5567kg0 a;

    public C3694dg0(C5567kg0 c5567kg0) {
        this.a = c5567kg0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3694dg0) && AbstractC2894ag3.b(this.a, ((C3694dg0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Busy(running=" + this.a + ")";
    }
}
