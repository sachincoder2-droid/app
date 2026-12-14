package androidx.compose.foundation.lazy.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7055qD2;
import defpackage.C5205jK0;
import defpackage.EnumC1855Rv1;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC3867eK0;
import defpackage.ZE0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "Lhi1;", "LjK0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class LazyLayoutSemanticsModifier extends AbstractC4776hi1 {
    public final InterfaceC0035Ai0 b;
    public final InterfaceC3867eK0 c;
    public final EnumC1855Rv1 d;
    public final boolean e;
    public final boolean f;

    public LazyLayoutSemanticsModifier(ZE0 ze0, InterfaceC3867eK0 interfaceC3867eK0, EnumC1855Rv1 enumC1855Rv1, boolean z, boolean z2) {
        this.b = ze0;
        this.c = interfaceC3867eK0;
        this.d = enumC1855Rv1;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.b == lazyLayoutSemanticsModifier.b && AbstractC2894ag3.b(this.c, lazyLayoutSemanticsModifier.c) && this.d == lazyLayoutSemanticsModifier.d && this.e == lazyLayoutSemanticsModifier.e && this.f == lazyLayoutSemanticsModifier.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC7055qD2.i((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C5205jK0((ZE0) this.b, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C5205jK0 c5205jK0 = (C5205jK0) abstractC2902ai1;
        c5205jK0.b0 = this.b;
        c5205jK0.c0 = this.c;
        EnumC1855Rv1 enumC1855Rv1 = c5205jK0.d0;
        EnumC1855Rv1 enumC1855Rv2 = this.d;
        if (enumC1855Rv1 != enumC1855Rv2) {
            c5205jK0.d0 = enumC1855Rv2;
            AbstractC6820pM.g(c5205jK0);
        }
        boolean z = c5205jK0.e0;
        boolean z2 = this.e;
        boolean z3 = this.f;
        if (z == z2 && c5205jK0.f0 == z3) {
            return;
        }
        c5205jK0.e0 = z2;
        c5205jK0.f0 = z3;
        c5205jK0.Q0();
        AbstractC6820pM.g(c5205jK0);
    }
}
