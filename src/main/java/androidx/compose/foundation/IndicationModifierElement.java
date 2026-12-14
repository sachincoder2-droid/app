package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1703Qj1;
import defpackage.C3025bA0;
import defpackage.InterfaceC3292cA0;
import defpackage.InterfaceC4458gY;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "Lhi1;", "LbA0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class IndicationModifierElement extends AbstractC4776hi1 {
    public final C1703Qj1 b;
    public final InterfaceC3292cA0 c;

    public IndicationModifierElement(C1703Qj1 c1703Qj1, InterfaceC3292cA0 interfaceC3292cA0) {
        this.b = c1703Qj1;
        this.c = interfaceC3292cA0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return AbstractC2894ag3.b(this.b, indicationModifierElement.b) && AbstractC2894ag3.b(this.c, indicationModifierElement.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        InterfaceC4458gY interfaceC4458gYB = this.c.b(this.b);
        C3025bA0 c3025bA0 = new C3025bA0();
        c3025bA0.d0 = interfaceC4458gYB;
        c3025bA0.Q0(interfaceC4458gYB);
        return c3025bA0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C3025bA0 c3025bA0 = (C3025bA0) abstractC2902ai1;
        InterfaceC4458gY interfaceC4458gYB = this.c.b(this.b);
        c3025bA0.R0(c3025bA0.d0);
        c3025bA0.d0 = interfaceC4458gYB;
        c3025bA0.Q0(interfaceC4458gYB);
    }
}
