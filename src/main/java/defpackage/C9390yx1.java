package defpackage;

/* JADX INFO: renamed from: yx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9390yx1 implements InterfaceC0096Ax1 {
    public final InterfaceC2043Tq1 a;

    public C9390yx1(InterfaceC2043Tq1 interfaceC2043Tq1) {
        this.a = interfaceC2043Tq1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9390yx1) && AbstractC2894ag3.b(this.a, ((C9390yx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Cannot(fault=" + this.a + ")";
    }
}
