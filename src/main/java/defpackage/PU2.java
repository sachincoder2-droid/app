package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PU2 implements InterfaceC8510vf1 {
    public final W8 a;
    public final int b;

    public PU2(C0998Jp c0998Jp, int i) {
        this.a = c0998Jp;
        this.b = i;
    }

    @Override // defpackage.InterfaceC8510vf1
    public final int a(C2765aC0 c2765aC0, long j, int i, EnumC8144uI0 enumC8144uI0) {
        int i2 = (int) (j >> 32);
        int i3 = this.b;
        if (i >= i2 - (i3 * 2)) {
            return Math.round((1 + (enumC8144uI0 != EnumC8144uI0.O ? 0.0f * (-1) : 0.0f)) * ((i2 - i) / 2.0f));
        }
        return AbstractC9316yf3.i(this.a.a(i, i2, enumC8144uI0), i3, (i2 - i3) - i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PU2)) {
            return false;
        }
        PU2 pu2 = (PU2) obj;
        return AbstractC2894ag3.b(this.a, pu2.a) && this.b == pu2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(alignment=");
        sb.append(this.a);
        sb.append(", margin=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
