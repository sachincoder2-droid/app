package defpackage;

/* JADX INFO: renamed from: m9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5963m9 implements InterfaceC8510vf1 {
    public final W8 a;
    public final W8 b;
    public final int c;

    public C5963m9(C1206Lp c1206Lp, C1206Lp c1206Lp2, int i) {
        this.a = c1206Lp;
        this.b = c1206Lp2;
        this.c = i;
    }

    @Override // defpackage.InterfaceC8510vf1
    public final int a(C2765aC0 c2765aC0, long j, int i, EnumC8144uI0 enumC8144uI0) {
        int i2 = c2765aC0.c;
        int i3 = c2765aC0.a;
        int iA = this.b.a(0, i2 - i3, enumC8144uI0);
        int i4 = -this.a.a(0, i, enumC8144uI0);
        EnumC8144uI0 enumC8144uI1 = EnumC8144uI0.O;
        int i5 = this.c;
        if (enumC8144uI0 != enumC8144uI1) {
            i5 = -i5;
        }
        return i3 + iA + i4 + i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5963m9)) {
            return false;
        }
        C5963m9 c5963m9 = (C5963m9) obj;
        return AbstractC2894ag3.b(this.a, c5963m9.a) && AbstractC2894ag3.b(this.b, c5963m9.b) && this.c == c5963m9.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return AbstractC3708dj.k(sb, this.c, ')');
    }
}
