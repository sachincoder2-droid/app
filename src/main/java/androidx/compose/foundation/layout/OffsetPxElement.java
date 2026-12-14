package androidx.compose.foundation.layout;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C2559Yp1;
import defpackage.InterfaceC0139Bi0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/OffsetPxElement;", "Lhi1;", "LYp1;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class OffsetPxElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;

    public OffsetPxElement(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && this.b == offsetPxElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C2559Yp1 c2559Yp1 = new C2559Yp1();
        c2559Yp1.b0 = this.b;
        c2559Yp1.c0 = true;
        return c2559Yp1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C2559Yp1 c2559Yp1 = (C2559Yp1) abstractC2902ai1;
        c2559Yp1.b0 = this.b;
        c2559Yp1.c0 = true;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.b + ", rtlAware=true)";
    }
}
