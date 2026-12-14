package androidx.compose.ui.draw;

import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC5375jy1;
import defpackage.AbstractC7055qD2;
import defpackage.B53;
import defpackage.C0482Eq;
import defpackage.C2088Ub2;
import defpackage.C5643ky1;
import defpackage.InterfaceC6312nT;
import defpackage.Ug3;
import defpackage.X8;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Lhi1;", "Lky1;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class PainterElement extends AbstractC4776hi1 {
    public final AbstractC5375jy1 b;
    public final boolean c;
    public final X8 d;
    public final InterfaceC6312nT e;
    public final float f;
    public final C0482Eq g;

    public PainterElement(AbstractC5375jy1 abstractC5375jy1, boolean z, X8 x8, InterfaceC6312nT interfaceC6312nT, float f, C0482Eq c0482Eq) {
        this.b = abstractC5375jy1;
        this.c = z;
        this.d = x8;
        this.e = interfaceC6312nT;
        this.f = f;
        this.g = c0482Eq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return AbstractC2894ag3.b(this.b, painterElement.b) && this.c == painterElement.c && AbstractC2894ag3.b(this.d, painterElement.d) && AbstractC2894ag3.b(this.e, painterElement.e) && Float.compare(this.f, painterElement.f) == 0 && AbstractC2894ag3.b(this.g, painterElement.g);
    }

    public final int hashCode() {
        int iG = AbstractC1258Mc0.g(this.f, (this.e.hashCode() + ((this.d.hashCode() + AbstractC7055qD2.i(this.b.hashCode() * 31, 31, this.c)) * 31)) * 31, 31);
        C0482Eq c0482Eq = this.g;
        return iG + (c0482Eq == null ? 0 : c0482Eq.hashCode());
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C5643ky1 c5643ky1 = new C5643ky1();
        c5643ky1.b0 = this.b;
        c5643ky1.c0 = this.c;
        c5643ky1.d0 = this.d;
        c5643ky1.e0 = this.e;
        c5643ky1.f0 = this.f;
        c5643ky1.g0 = this.g;
        return c5643ky1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C5643ky1 c5643ky1 = (C5643ky1) abstractC2902ai1;
        boolean z = c5643ky1.c0;
        AbstractC5375jy1 abstractC5375jy1 = this.b;
        boolean z2 = this.c;
        boolean z3 = z != z2 || (z2 && !C2088Ub2.a(c5643ky1.b0.d(), abstractC5375jy1.d()));
        c5643ky1.b0 = abstractC5375jy1;
        c5643ky1.c0 = z2;
        c5643ky1.d0 = this.d;
        c5643ky1.e0 = this.e;
        c5643ky1.f0 = this.f;
        c5643ky1.g0 = this.g;
        if (z3) {
            Ug3.d(c5643ky1);
        }
        B53.a(c5643ky1);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.b + ", sizeToIntrinsics=" + this.c + ", alignment=" + this.d + ", contentScale=" + this.e + ", alpha=" + this.f + ", colorFilter=" + this.g + ')';
    }
}
