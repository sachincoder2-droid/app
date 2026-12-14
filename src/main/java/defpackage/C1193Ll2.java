package defpackage;

/* JADX INFO: renamed from: Ll2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1193Ll2 implements InterfaceC9302yd {
    public final InterfaceC9302yd a;
    public final long b;

    public C1193Ll2(InterfaceC1262Md0 interfaceC1262Md0, long j) {
        this.a = interfaceC1262Md0;
        this.b = j;
    }

    @Override // defpackage.InterfaceC9302yd
    public final InterfaceC4137fK2 a(UF2 uf2) {
        return new C1296Ml2(this.a.a(uf2), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1193Ll2)) {
            return false;
        }
        C1193Ll2 c1193Ll2 = (C1193Ll2) obj;
        return c1193Ll2.b == this.b && AbstractC2894ag3.b(c1193Ll2.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
