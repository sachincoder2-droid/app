package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RF2 implements T30 {
    public final int a;
    public final int b;
    public final InterfaceC5939m40 c;

    public RF2(int i, InterfaceC5939m40 interfaceC5939m40, int i2) {
        this((i2 & 1) != 0 ? 300 : i, 0, (i2 & 4) != 0 ? AbstractC6207n40.a : interfaceC5939m40);
    }

    @Override // defpackage.InterfaceC9302yd
    public final InterfaceC4137fK2 a(UF2 uf2) {
        return new C2305We(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RF2)) {
            return false;
        }
        RF2 rf2 = (RF2) obj;
        return rf2.a == this.a && rf2.b == this.b && AbstractC2894ag3.b(rf2.c, this.c);
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.T30, defpackage.InterfaceC9302yd
    public final InterfaceC4405gK2 a(UF2 uf2) {
        return new C2305We(this.a, this.b, this.c);
    }

    public RF2(int i, int i2, InterfaceC5939m40 interfaceC5939m40) {
        this.a = i;
        this.b = i2;
        this.c = interfaceC5939m40;
    }
}
