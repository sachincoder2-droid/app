package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7055qD2;
import defpackage.C1703Qj1;
import defpackage.C3738dq2;
import defpackage.C6058mW1;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC3292cA0;
import defpackage.TM;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Lhi1;", "LTM;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class CombinedClickableElement extends AbstractC4776hi1 {
    public final C1703Qj1 b;
    public final InterfaceC3292cA0 c = null;
    public final boolean d;
    public final String e;
    public final C6058mW1 f;
    public final InterfaceC0035Ai0 g;
    public final String h;
    public final InterfaceC0035Ai0 i;
    public final InterfaceC0035Ai0 j;

    public CombinedClickableElement(C1703Qj1 c1703Qj1, boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2) {
        this.b = c1703Qj1;
        this.d = z;
        this.e = str;
        this.f = c6058mW1;
        this.g = interfaceC0035Ai0;
        this.h = str2;
        this.i = interfaceC0035Ai1;
        this.j = interfaceC0035Ai2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return AbstractC2894ag3.b(this.b, combinedClickableElement.b) && AbstractC2894ag3.b(this.c, combinedClickableElement.c) && this.d == combinedClickableElement.d && AbstractC2894ag3.b(this.e, combinedClickableElement.e) && AbstractC2894ag3.b(this.f, combinedClickableElement.f) && this.g == combinedClickableElement.g && AbstractC2894ag3.b(this.h, combinedClickableElement.h) && this.i == combinedClickableElement.i && this.j == combinedClickableElement.j;
    }

    public final int hashCode() {
        C1703Qj1 c1703Qj1 = this.b;
        int iHashCode = (c1703Qj1 != null ? c1703Qj1.hashCode() : 0) * 31;
        InterfaceC3292cA0 interfaceC3292cA0 = this.c;
        int i = AbstractC7055qD2.i((iHashCode + (interfaceC3292cA0 != null ? interfaceC3292cA0.hashCode() : 0)) * 31, 31, this.d);
        String str = this.e;
        int iHashCode2 = (i + (str != null ? str.hashCode() : 0)) * 31;
        C6058mW1 c6058mW1 = this.f;
        int iHashCode3 = (this.g.hashCode() + ((iHashCode2 + (c6058mW1 != null ? Integer.hashCode(c6058mW1.a) : 0)) * 31)) * 31;
        String str2 = this.h;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.i;
        int iHashCode5 = (iHashCode4 + (interfaceC0035Ai0 != null ? interfaceC0035Ai0.hashCode() : 0)) * 31;
        InterfaceC0035Ai0 interfaceC0035Ai1 = this.j;
        return iHashCode5 + (interfaceC0035Ai1 != null ? interfaceC0035Ai1.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        TM tm = new TM(this.b, this.c, this.d, this.e, this.f, this.g);
        tm.v0 = this.h;
        tm.w0 = this.i;
        tm.x0 = this.j;
        return tm;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        boolean z;
        C3738dq2 c3738dq2;
        TM tm = (TM) abstractC2902ai1;
        String str = tm.v0;
        String str2 = this.h;
        if (!AbstractC2894ag3.b(str, str2)) {
            tm.v0 = str2;
            AbstractC6820pM.g(tm);
        }
        boolean z2 = tm.w0 == null;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.i;
        if (z2 != (interfaceC0035Ai0 == null)) {
            tm.V0();
            AbstractC6820pM.g(tm);
            z = true;
        } else {
            z = false;
        }
        tm.w0 = interfaceC0035Ai0;
        boolean z3 = tm.x0 == null;
        InterfaceC0035Ai0 interfaceC0035Ai1 = this.j;
        if (z3 != (interfaceC0035Ai1 == null)) {
            z = true;
        }
        tm.x0 = interfaceC0035Ai1;
        boolean z4 = tm.h0;
        boolean z5 = this.d;
        boolean z6 = z4 != z5 ? true : z;
        tm.X0(this.b, this.c, z5, this.e, this.f, this.g);
        if (!z6 || (c3738dq2 = tm.l0) == null) {
            return;
        }
        c3738dq2.S0();
    }
}
