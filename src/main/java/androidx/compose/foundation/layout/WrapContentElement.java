package androidx.compose.foundation.layout;

import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.HW2;
import defpackage.InterfaceC0555Fi0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Lhi1;", "LHW2;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class WrapContentElement extends AbstractC4776hi1 {
    public final int b;
    public final boolean c;
    public final InterfaceC0555Fi0 d;
    public final Object e;

    public WrapContentElement(int i, boolean z, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        this.b = i;
        this.c = z;
        this.d = interfaceC0555Fi0;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.b == wrapContentElement.b && this.c == wrapContentElement.c && AbstractC2894ag3.b(this.e, wrapContentElement.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC7055qD2.i(AbstractC0094Ax.C(this.b) * 31, 31, this.c);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        HW2 hw2 = new HW2();
        hw2.b0 = this.b;
        hw2.c0 = this.c;
        hw2.d0 = this.d;
        return hw2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        HW2 hw2 = (HW2) abstractC2902ai1;
        hw2.b0 = this.b;
        hw2.c0 = this.c;
        hw2.d0 = this.d;
    }
}
