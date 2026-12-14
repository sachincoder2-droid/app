package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.C1703Qj1;
import defpackage.C4126fI;
import defpackage.C6058mW1;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC3292cA0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Lhi1;", "LfI;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class ClickableElement extends AbstractC4776hi1 {
    public final C1703Qj1 b;
    public final InterfaceC3292cA0 c;
    public final boolean d;
    public final String e;
    public final C6058mW1 f;
    public final InterfaceC0035Ai0 g;

    public ClickableElement(C1703Qj1 c1703Qj1, InterfaceC3292cA0 interfaceC3292cA0, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.b = c1703Qj1;
        this.c = interfaceC3292cA0;
        this.d = z;
        this.e = str;
        this.f = c6058mW1;
        this.g = interfaceC0035Ai0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return AbstractC2894ag3.b(this.b, clickableElement.b) && AbstractC2894ag3.b(this.c, clickableElement.c) && this.d == clickableElement.d && AbstractC2894ag3.b(this.e, clickableElement.e) && AbstractC2894ag3.b(this.f, clickableElement.f) && this.g == clickableElement.g;
    }

    public final int hashCode() {
        C1703Qj1 c1703Qj1 = this.b;
        int iHashCode = (c1703Qj1 != null ? c1703Qj1.hashCode() : 0) * 31;
        InterfaceC3292cA0 interfaceC3292cA0 = this.c;
        int i = AbstractC7055qD2.i((iHashCode + (interfaceC3292cA0 != null ? interfaceC3292cA0.hashCode() : 0)) * 31, 31, this.d);
        String str = this.e;
        int iHashCode2 = (i + (str != null ? str.hashCode() : 0)) * 31;
        C6058mW1 c6058mW1 = this.f;
        return this.g.hashCode() + ((iHashCode2 + (c6058mW1 != null ? Integer.hashCode(c6058mW1.a) : 0)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C4126fI(this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C4126fI) abstractC2902ai1).X0(this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
