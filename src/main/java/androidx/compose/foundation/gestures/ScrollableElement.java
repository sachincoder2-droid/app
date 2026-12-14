package androidx.compose.foundation.gestures;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7055qD2;
import defpackage.C1703Qj1;
import defpackage.C6060mX;
import defpackage.C6194n12;
import defpackage.C7677sZ1;
import defpackage.C9141y12;
import defpackage.EnumC1855Rv1;
import defpackage.InterfaceC0820Hw1;
import defpackage.InterfaceC1425Ns;
import defpackage.InterfaceC6462o12;
import defpackage.WS;
import defpackage.Z02;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Lhi1;", "Ln12;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class ScrollableElement extends AbstractC4776hi1 {
    public final InterfaceC6462o12 b;
    public final EnumC1855Rv1 c;
    public final InterfaceC0820Hw1 d;
    public final boolean e;
    public final boolean f;
    public final C6060mX g;
    public final C1703Qj1 h;
    public final InterfaceC1425Ns i;

    public ScrollableElement(InterfaceC1425Ns interfaceC1425Ns, C6060mX c6060mX, C1703Qj1 c1703Qj1, EnumC1855Rv1 enumC1855Rv1, InterfaceC0820Hw1 interfaceC0820Hw1, InterfaceC6462o12 interfaceC6462o12, boolean z, boolean z2) {
        this.b = interfaceC6462o12;
        this.c = enumC1855Rv1;
        this.d = interfaceC0820Hw1;
        this.e = z;
        this.f = z2;
        this.g = c6060mX;
        this.h = c1703Qj1;
        this.i = interfaceC1425Ns;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return AbstractC2894ag3.b(this.b, scrollableElement.b) && this.c == scrollableElement.c && AbstractC2894ag3.b(this.d, scrollableElement.d) && this.e == scrollableElement.e && this.f == scrollableElement.f && AbstractC2894ag3.b(this.g, scrollableElement.g) && AbstractC2894ag3.b(this.h, scrollableElement.h) && AbstractC2894ag3.b(this.i, scrollableElement.i);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        InterfaceC0820Hw1 interfaceC0820Hw1 = this.d;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i((iHashCode + (interfaceC0820Hw1 != null ? interfaceC0820Hw1.hashCode() : 0)) * 31, 31, this.e), 31, this.f);
        C6060mX c6060mX = this.g;
        int iHashCode2 = (i + (c6060mX != null ? c6060mX.hashCode() : 0)) * 31;
        C1703Qj1 c1703Qj1 = this.h;
        int iHashCode3 = (iHashCode2 + (c1703Qj1 != null ? c1703Qj1.hashCode() : 0)) * 31;
        InterfaceC1425Ns interfaceC1425Ns = this.i;
        return iHashCode3 + (interfaceC1425Ns != null ? interfaceC1425Ns.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        boolean z = this.e;
        boolean z2 = this.f;
        InterfaceC6462o12 interfaceC6462o12 = this.b;
        InterfaceC0820Hw1 interfaceC0820Hw1 = this.d;
        C6060mX c6060mX = this.g;
        EnumC1855Rv1 enumC1855Rv1 = this.c;
        return new C6194n12(this.i, c6060mX, this.h, enumC1855Rv1, interfaceC0820Hw1, interfaceC6462o12, z, z2);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        boolean z;
        boolean z2;
        C6194n12 c6194n12 = (C6194n12) abstractC2902ai1;
        boolean z3 = c6194n12.f0;
        boolean z4 = this.e;
        boolean z5 = false;
        if (z3 != z4) {
            c6194n12.r0.P = z4;
            c6194n12.o0.b0 = z4;
            z = true;
        } else {
            z = false;
        }
        C6060mX c6060mX = this.g;
        C6060mX c6060mX2 = c6060mX == null ? c6194n12.p0 : c6060mX;
        C9141y12 c9141y12 = c6194n12.q0;
        InterfaceC6462o12 interfaceC6462o12 = c9141y12.a;
        InterfaceC6462o12 interfaceC6462o13 = this.b;
        if (!AbstractC2894ag3.b(interfaceC6462o12, interfaceC6462o13)) {
            c9141y12.a = interfaceC6462o13;
            z5 = true;
        }
        InterfaceC0820Hw1 interfaceC0820Hw1 = this.d;
        c9141y12.b = interfaceC0820Hw1;
        EnumC1855Rv1 enumC1855Rv1 = c9141y12.d;
        EnumC1855Rv1 enumC1855Rv2 = this.c;
        if (enumC1855Rv1 != enumC1855Rv2) {
            c9141y12.d = enumC1855Rv2;
            z5 = true;
        }
        boolean z6 = c9141y12.e;
        boolean z7 = this.f;
        if (z6 != z7) {
            c9141y12.e = z7;
            z2 = true;
        } else {
            z2 = z5;
        }
        c9141y12.c = c6060mX2;
        c9141y12.f = c6194n12.n0;
        WS ws = c6194n12.s0;
        ws.b0 = enumC1855Rv2;
        ws.d0 = z7;
        ws.e0 = this.i;
        c6194n12.l0 = interfaceC0820Hw1;
        c6194n12.m0 = c6060mX;
        Z02 z02 = a.a;
        C7677sZ1 c7677sZ1 = C7677sZ1.d0;
        EnumC1855Rv1 enumC1855Rv3 = c9141y12.d;
        EnumC1855Rv1 enumC1855Rv4 = EnumC1855Rv1.O;
        c6194n12.b1(c7677sZ1, z4, this.h, enumC1855Rv3 == enumC1855Rv4 ? enumC1855Rv4 : EnumC1855Rv1.P, z2);
        if (z) {
            c6194n12.t0 = null;
            c6194n12.u0 = null;
            AbstractC6820pM.g(c6194n12);
        }
    }
}
