package androidx.compose.foundation.gestures;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.C1703Qj1;
import defpackage.C5120j10;
import defpackage.EnumC1855Rv1;
import defpackage.InterfaceC0659Gi0;
import defpackage.S20;
import defpackage.T20;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Lhi1;", "LS20;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final class DraggableElement extends AbstractC4776hi1 {
    public final T20 b;
    public final EnumC1855Rv1 c;
    public final boolean d;
    public final C1703Qj1 e;
    public final boolean f;
    public final InterfaceC0659Gi0 g;
    public final InterfaceC0659Gi0 h;
    public final boolean i;

    public DraggableElement(T20 t20, EnumC1855Rv1 enumC1855Rv1, boolean z, C1703Qj1 c1703Qj1, boolean z2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, boolean z3) {
        this.b = t20;
        this.c = enumC1855Rv1;
        this.d = z;
        this.e = c1703Qj1;
        this.f = z2;
        this.g = interfaceC0659Gi0;
        this.h = interfaceC0659Gi1;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return AbstractC2894ag3.b(this.b, draggableElement.b) && this.c == draggableElement.c && this.d == draggableElement.d && AbstractC2894ag3.b(this.e, draggableElement.e) && this.f == draggableElement.f && AbstractC2894ag3.b(this.g, draggableElement.g) && AbstractC2894ag3.b(this.h, draggableElement.h) && this.i == draggableElement.i;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d);
        C1703Qj1 c1703Qj1 = this.e;
        return Boolean.hashCode(this.i) + ((this.h.hashCode() + ((this.g.hashCode() + AbstractC7055qD2.i((i + (c1703Qj1 != null ? c1703Qj1.hashCode() : 0)) * 31, 31, this.f)) * 31)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C5120j10 c5120j10 = C5120j10.W;
        boolean z = this.d;
        C1703Qj1 c1703Qj1 = this.e;
        EnumC1855Rv1 enumC1855Rv1 = this.c;
        S20 s20 = new S20(c5120j10, z, c1703Qj1, enumC1855Rv1);
        s20.l0 = this.b;
        s20.m0 = enumC1855Rv1;
        s20.n0 = this.f;
        s20.o0 = this.g;
        s20.p0 = this.h;
        s20.q0 = this.i;
        return s20;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        boolean z;
        boolean z2;
        S20 s20 = (S20) abstractC2902ai1;
        C5120j10 c5120j10 = C5120j10.W;
        T20 t20 = s20.l0;
        T20 t21 = this.b;
        if (AbstractC2894ag3.b(t20, t21)) {
            z = false;
        } else {
            s20.l0 = t21;
            z = true;
        }
        EnumC1855Rv1 enumC1855Rv1 = s20.m0;
        EnumC1855Rv1 enumC1855Rv2 = this.c;
        if (enumC1855Rv1 != enumC1855Rv2) {
            s20.m0 = enumC1855Rv2;
            z = true;
        }
        boolean z3 = s20.q0;
        boolean z4 = this.i;
        if (z3 != z4) {
            s20.q0 = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        s20.o0 = this.g;
        s20.p0 = this.h;
        s20.n0 = this.f;
        s20.b1(c5120j10, this.d, this.e, enumC1855Rv2, z2);
    }
}
