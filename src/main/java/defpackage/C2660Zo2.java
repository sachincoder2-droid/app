package defpackage;

/* JADX INFO: renamed from: Zo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2660Zo2 extends U63 {
    public final String c;
    public final int d;
    public final boolean e;
    public final String f;
    public final EnumC2433Xk g;
    public final EnumC2348Wo2 h;
    public final String i;

    public C2660Zo2(String str, int i, boolean z, String str2, EnumC2433Xk enumC2433Xk, EnumC2348Wo2 enumC2348Wo2, String str3) {
        this.c = str;
        this.d = i;
        this.e = z;
        this.f = str2;
        this.g = enumC2433Xk;
        this.h = enumC2348Wo2;
        this.i = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2660Zo2)) {
            return false;
        }
        C2660Zo2 c2660Zo2 = (C2660Zo2) obj;
        return AbstractC2894ag3.b(this.c, c2660Zo2.c) && this.d == c2660Zo2.d && this.e == c2660Zo2.e && AbstractC2894ag3.b(this.f, c2660Zo2.f) && this.g == c2660Zo2.g && this.h == c2660Zo2.h && AbstractC2894ag3.b(this.i, c2660Zo2.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC0707Gu0.j(this.d, this.c.hashCode() * 31, 31), 31, this.e), this.f, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Send(text=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(AbstractC9355yo2.q(this.d));
        sb.append(", owner=");
        sb.append(this.e);
        sb.append(", note=");
        sb.append(this.f);
        sb.append(", by=");
        sb.append(this.g);
        sb.append(", image=");
        sb.append(this.h);
        sb.append(", sign=");
        return NK.h(sb, this.i, ")");
    }
}
