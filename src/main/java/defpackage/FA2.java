package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FA2 {
    public final C0950Jd a;
    public final ZA2 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final GY g;
    public final EnumC8144uI0 h;
    public final InterfaceC7175qg0 i;
    public final long j;

    public FA2(C0950Jd c0950Jd, ZA2 za2, List list, int i, boolean z, int i2, GY gy, EnumC8144uI0 enumC8144uI0, InterfaceC7175qg0 interfaceC7175qg0, long j) {
        this.a = c0950Jd;
        this.b = za2;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = gy;
        this.h = enumC8144uI0;
        this.i = interfaceC7175qg0;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FA2)) {
            return false;
        }
        FA2 fa2 = (FA2) obj;
        return AbstractC2894ag3.b(this.a, fa2.a) && AbstractC2894ag3.b(this.b, fa2.b) && AbstractC2894ag3.b(this.c, fa2.c) && this.d == fa2.d && this.e == fa2.e && Ma3.m(this.f, fa2.f) && AbstractC2894ag3.b(this.g, fa2.g) && this.h == fa2.h && AbstractC2894ag3.b(this.i, fa2.i) && C5772lS.c(this.j, fa2.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + AbstractC0707Gu0.q(this.f, AbstractC7055qD2.i((AbstractC9355yo2.e(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + ((Object) Ma3.n(this.f)) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + ((Object) C5772lS.l(this.j)) + ')';
    }
}
