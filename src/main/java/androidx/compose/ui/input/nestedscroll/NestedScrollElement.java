package androidx.compose.ui.input.nestedscroll;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1923Sm1;
import defpackage.C2235Vm1;
import defpackage.InterfaceC1611Pm1;
import defpackage.QA0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "Lhi1;", "LVm1;", "ui_release"}, k = 1, mv = {1, 8, 0})
final class NestedScrollElement extends AbstractC4776hi1 {
    public final InterfaceC1611Pm1 b;
    public final C1923Sm1 c;

    public NestedScrollElement(InterfaceC1611Pm1 interfaceC1611Pm1, C1923Sm1 c1923Sm1) {
        this.b = interfaceC1611Pm1;
        this.c = c1923Sm1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return AbstractC2894ag3.b(nestedScrollElement.b, this.b) && AbstractC2894ag3.b(nestedScrollElement.c, this.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        C1923Sm1 c1923Sm1 = this.c;
        return iHashCode + (c1923Sm1 != null ? c1923Sm1.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C2235Vm1(this.b, this.c);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C2235Vm1 c2235Vm1 = (C2235Vm1) abstractC2902ai1;
        c2235Vm1.b0 = this.b;
        C1923Sm1 c1923Sm1 = c2235Vm1.c0;
        if (c1923Sm1.a == c2235Vm1) {
            c1923Sm1.a = null;
        }
        C1923Sm1 c1923Sm2 = this.c;
        if (c1923Sm2 == null) {
            c2235Vm1.c0 = new C1923Sm1();
        } else if (!c1923Sm2.equals(c1923Sm1)) {
            c2235Vm1.c0 = c1923Sm2;
        }
        if (c2235Vm1.a0) {
            C1923Sm1 c1923Sm3 = c2235Vm1.c0;
            c1923Sm3.a = c2235Vm1;
            c1923Sm3.b = new QA0(c2235Vm1, 19);
            c1923Sm3.c = c2235Vm1.E0();
        }
    }
}
