package defpackage;

/* JADX INFO: renamed from: hQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4695hQ0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;
    public final boolean b;

    public C4695hQ0(C1058Ke c1058Ke, boolean z) {
        this.a = c1058Ke;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4695hQ0)) {
            return false;
        }
        C4695hQ0 c4695hQ0 = (C4695hQ0) obj;
        return AbstractC2894ag3.b(this.a, c4695hQ0.a) && this.b == c4695hQ0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Opened(archive=" + this.a + ", reinstall=" + this.b + ")";
    }
}
