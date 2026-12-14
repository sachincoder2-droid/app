package defpackage;

/* JADX INFO: renamed from: sr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7758sr1 implements InterfaceC8830wr1 {
    public final String a;
    public final InterfaceC2043Tq1 b;

    public C7758sr1(String str, InterfaceC2043Tq1 interfaceC2043Tq1) {
        this.a = str;
        this.b = interfaceC2043Tq1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7758sr1)) {
            return false;
        }
        C7758sr1 c7758sr1 = (C7758sr1) obj;
        return AbstractC2894ag3.b(this.a, c7758sr1.a) && AbstractC2894ag3.b(this.b, c7758sr1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        InterfaceC2043Tq1 interfaceC2043Tq1 = this.b;
        return iHashCode + (interfaceC2043Tq1 == null ? 0 : interfaceC2043Tq1.hashCode());
    }

    public final String toString() {
        return "Failed(why=" + this.a + ", fault=" + this.b + ")";
    }
}
