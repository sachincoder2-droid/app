package androidx.compose.foundation.selection;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7055qD2;
import defpackage.C1703Qj1;
import defpackage.C6058mW1;
import defpackage.C6259nF2;
import defpackage.EnumC2767aC2;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC3292cA0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/TriStateToggleableElement;", "Lhi1;", "LnF2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class TriStateToggleableElement extends AbstractC4776hi1 {
    public final EnumC2767aC2 b;
    public final C1703Qj1 c;
    public final InterfaceC3292cA0 d;
    public final boolean e;
    public final C6058mW1 f;
    public final InterfaceC0035Ai0 g;

    public TriStateToggleableElement(EnumC2767aC2 enumC2767aC2, C1703Qj1 c1703Qj1, InterfaceC3292cA0 interfaceC3292cA0, boolean z, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.b = enumC2767aC2;
        this.c = c1703Qj1;
        this.d = interfaceC3292cA0;
        this.e = z;
        this.f = c6058mW1;
        this.g = interfaceC0035Ai0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TriStateToggleableElement.class != obj.getClass()) {
            return false;
        }
        TriStateToggleableElement triStateToggleableElement = (TriStateToggleableElement) obj;
        return this.b == triStateToggleableElement.b && AbstractC2894ag3.b(this.c, triStateToggleableElement.c) && AbstractC2894ag3.b(this.d, triStateToggleableElement.d) && this.e == triStateToggleableElement.e && AbstractC2894ag3.b(this.f, triStateToggleableElement.f) && this.g == triStateToggleableElement.g;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        C1703Qj1 c1703Qj1 = this.c;
        int iHashCode2 = (iHashCode + (c1703Qj1 != null ? c1703Qj1.hashCode() : 0)) * 31;
        InterfaceC3292cA0 interfaceC3292cA0 = this.d;
        int i = AbstractC7055qD2.i((iHashCode2 + (interfaceC3292cA0 != null ? interfaceC3292cA0.hashCode() : 0)) * 31, 31, this.e);
        C6058mW1 c6058mW1 = this.f;
        return this.g.hashCode() + ((i + (c6058mW1 != null ? Integer.hashCode(c6058mW1.a) : 0)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C6259nF2 c6259nF2 = new C6259nF2(this.c, this.d, this.e, null, this.f, this.g);
        c6259nF2.v0 = this.b;
        return c6259nF2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C6259nF2 c6259nF2 = (C6259nF2) abstractC2902ai1;
        EnumC2767aC2 enumC2767aC2 = c6259nF2.v0;
        EnumC2767aC2 enumC2767aC3 = this.b;
        if (enumC2767aC2 != enumC2767aC3) {
            c6259nF2.v0 = enumC2767aC3;
            AbstractC6820pM.g(c6259nF2);
        }
        c6259nF2.X0(this.c, this.d, this.e, null, this.f, this.g);
    }
}
