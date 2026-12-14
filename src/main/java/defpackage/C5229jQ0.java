package defpackage;

/* JADX INFO: renamed from: jQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5229jQ0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;
    public final boolean b;

    public C5229jQ0(C1058Ke c1058Ke, boolean z) {
        this.a = c1058Ke;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5229jQ0)) {
            return false;
        }
        C5229jQ0 c5229jQ0 = (C5229jQ0) obj;
        return AbstractC2894ag3.b(this.a, c5229jQ0.a) && this.b == c5229jQ0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StillOpen(archive=" + this.a + ", notified=" + this.b + ")";
    }
}
