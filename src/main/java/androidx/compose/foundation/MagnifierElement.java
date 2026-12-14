package androidx.compose.foundation;

import android.view.View;
import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC5781lU0;
import defpackage.AbstractC7055qD2;
import defpackage.C5513kU0;
import defpackage.C8352v42;
import defpackage.GY;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC4116fF1;
import defpackage.K10;
import defpackage.PU1;
import defpackage.S03;
import defpackage.T03;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Lhi1;", "LkU0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final class MagnifierElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0139Bi0 d;
    public final float e;
    public final boolean f;
    public final long g;
    public final float h;
    public final float i;
    public final boolean j;
    public final InterfaceC4116fF1 k;

    public MagnifierElement(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, float f, boolean z, long j, float f2, float f3, boolean z2, InterfaceC4116fF1 interfaceC4116fF1) {
        this.b = interfaceC0139Bi0;
        this.c = interfaceC0139Bi1;
        this.d = interfaceC0139Bi2;
        this.e = f;
        this.f = z;
        this.g = j;
        this.h = f2;
        this.i = f3;
        this.j = z2;
        this.k = interfaceC4116fF1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.b == magnifierElement.b && this.c == magnifierElement.c && this.e == magnifierElement.e && this.f == magnifierElement.f && this.g == magnifierElement.g && K10.a(this.h, magnifierElement.h) && K10.a(this.i, magnifierElement.i) && this.j == magnifierElement.j && this.d == magnifierElement.d && AbstractC2894ag3.b(this.k, magnifierElement.k);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.c;
        int i = AbstractC7055qD2.i(AbstractC1258Mc0.g(this.i, AbstractC1258Mc0.g(this.h, PU1.b(this.g, AbstractC7055qD2.i(AbstractC1258Mc0.g(this.e, (iHashCode + (interfaceC0139Bi0 != null ? interfaceC0139Bi0.hashCode() : 0)) * 31, 31), 31, this.f), 31), 31), 31), 31, this.j);
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.d;
        return this.k.hashCode() + ((i + (interfaceC0139Bi1 != null ? interfaceC0139Bi1.hashCode() : 0)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C5513kU0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C5513kU0 c5513kU0 = (C5513kU0) abstractC2902ai1;
        float f = c5513kU0.e0;
        long j = c5513kU0.g0;
        float f2 = c5513kU0.h0;
        boolean z = c5513kU0.f0;
        float f3 = c5513kU0.i0;
        boolean z2 = c5513kU0.j0;
        InterfaceC4116fF1 interfaceC4116fF1 = c5513kU0.k0;
        View view = c5513kU0.l0;
        GY gy = c5513kU0.m0;
        c5513kU0.b0 = this.b;
        c5513kU0.c0 = this.c;
        float f4 = this.e;
        c5513kU0.e0 = f4;
        boolean z3 = this.f;
        c5513kU0.f0 = z3;
        long j2 = this.g;
        c5513kU0.g0 = j2;
        float f5 = this.h;
        c5513kU0.h0 = f5;
        float f6 = this.i;
        c5513kU0.i0 = f6;
        boolean z4 = this.j;
        c5513kU0.j0 = z4;
        c5513kU0.d0 = this.d;
        InterfaceC4116fF1 interfaceC4116fF2 = this.k;
        c5513kU0.k0 = interfaceC4116fF2;
        View viewP = T03.p(c5513kU0);
        GY gy2 = S03.h(c5513kU0).f0;
        if (c5513kU0.n0 != null) {
            C8352v42 c8352v42 = AbstractC5781lU0.a;
            if (((!Float.isNaN(f4) || !Float.isNaN(f)) && f4 != f && !interfaceC4116fF2.a()) || j2 != j || !K10.a(f5, f2) || !K10.a(f6, f3) || z3 != z || z4 != z2 || !AbstractC2894ag3.b(interfaceC4116fF2, interfaceC4116fF1) || !viewP.equals(view) || !AbstractC2894ag3.b(gy2, gy)) {
                c5513kU0.R0();
            }
        }
        c5513kU0.S0();
    }
}
