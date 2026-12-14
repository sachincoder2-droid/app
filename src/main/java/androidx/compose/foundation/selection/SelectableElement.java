package androidx.compose.foundation.selection;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7055qD2;
import defpackage.C1703Qj1;
import defpackage.C6058mW1;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC3292cA0;
import defpackage.O22;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/SelectableElement;", "Lhi1;", "LO22;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class SelectableElement extends AbstractC4776hi1 {
    public final boolean b;
    public final C1703Qj1 c;
    public final InterfaceC3292cA0 d;
    public final boolean e;
    public final C6058mW1 f;
    public final InterfaceC0035Ai0 g;

    public SelectableElement(boolean z, C1703Qj1 c1703Qj1, InterfaceC3292cA0 interfaceC3292cA0, boolean z2, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.b = z;
        this.c = c1703Qj1;
        this.d = interfaceC3292cA0;
        this.e = z2;
        this.f = c6058mW1;
        this.g = interfaceC0035Ai0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.b == selectableElement.b && AbstractC2894ag3.b(this.c, selectableElement.c) && AbstractC2894ag3.b(this.d, selectableElement.d) && this.e == selectableElement.e && AbstractC2894ag3.b(this.f, selectableElement.f) && this.g == selectableElement.g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        C1703Qj1 c1703Qj1 = this.c;
        int iHashCode2 = (iHashCode + (c1703Qj1 != null ? c1703Qj1.hashCode() : 0)) * 31;
        InterfaceC3292cA0 interfaceC3292cA0 = this.d;
        int i = AbstractC7055qD2.i((iHashCode2 + (interfaceC3292cA0 != null ? interfaceC3292cA0.hashCode() : 0)) * 31, 31, this.e);
        C6058mW1 c6058mW1 = this.f;
        return this.g.hashCode() + ((i + (c6058mW1 != null ? Integer.hashCode(c6058mW1.a) : 0)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        O22 o22 = new O22(this.c, this.d, this.e, null, this.f, this.g);
        o22.v0 = this.b;
        return o22;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        O22 o22 = (O22) abstractC2902ai1;
        boolean z = o22.v0;
        boolean z2 = this.b;
        if (z != z2) {
            o22.v0 = z2;
            AbstractC6820pM.g(o22);
        }
        o22.X0(this.c, this.d, this.e, null, this.f, this.g);
    }
}
