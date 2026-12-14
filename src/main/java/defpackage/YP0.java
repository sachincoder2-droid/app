package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YP0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;
    public final boolean b;

    public YP0(C1058Ke c1058Ke, boolean z) {
        this.a = c1058Ke;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YP0)) {
            return false;
        }
        YP0 yp0 = (YP0) obj;
        return AbstractC2894ag3.b(this.a, yp0.a) && this.b == yp0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BackedOut(archive=" + this.a + ", notified=" + this.b + ")";
    }
}
