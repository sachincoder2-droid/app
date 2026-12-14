package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Q7 extends S7 {
    public final EnumC6297nP0 a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final Bb3 f;

    public Q7(EnumC6297nP0 enumC6297nP0, String str, String str2, int i, String str3, Bb3 bb3, int i2) {
        str2 = (i2 & 4) != 0 ? "" : str2;
        i = (i2 & 8) != 0 ? 0 : i;
        str3 = (i2 & 16) != 0 ? "" : str3;
        bb3 = (i2 & 32) != 0 ? null : bb3;
        this.a = enumC6297nP0;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = bb3;
    }

    public final EnumC6297nP0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q7)) {
            return false;
        }
        Q7 q7 = (Q7) obj;
        return this.a == q7.a && AbstractC2894ag3.b(this.b, q7.b) && AbstractC2894ag3.b(this.c, q7.c) && this.d == q7.d && AbstractC2894ag3.b(this.e, q7.e) && AbstractC2894ag3.b(this.f, q7.f);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31);
        Bb3 bb3 = this.f;
        return iD + (bb3 == null ? 0 : bb3.hashCode());
    }

    public final String toString() {
        return "Failed(fault=" + this.a + ", detail=" + this.b + ", partial=" + this.c + ", status=" + this.d + ", raw=" + this.e + ", plan=" + this.f + ")";
    }
}
