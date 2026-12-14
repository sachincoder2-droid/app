package defpackage;

/* JADX INFO: renamed from: gQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4427gQ0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;
    public final boolean b;

    public C4427gQ0(C1058Ke c1058Ke, boolean z) {
        this.a = c1058Ke;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4427gQ0)) {
            return false;
        }
        C4427gQ0 c4427gQ0 = (C4427gQ0) obj;
        return AbstractC2894ag3.b(this.a, c4427gQ0.a) && this.b == c4427gQ0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Notified(archive=" + this.a + ", reinstall=" + this.b + ")";
    }
}
