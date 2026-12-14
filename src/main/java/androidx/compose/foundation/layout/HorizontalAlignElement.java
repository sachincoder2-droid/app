package androidx.compose.foundation.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1206Lp;
import defpackage.C3744ds0;
import defpackage.W8;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/HorizontalAlignElement;", "Lhi1;", "Lds0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
public final class HorizontalAlignElement extends AbstractC4776hi1 {
    public final W8 b;

    public HorizontalAlignElement(C1206Lp c1206Lp) {
        this.b = c1206Lp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return AbstractC2894ag3.b(this.b, horizontalAlignElement.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C3744ds0 c3744ds0 = new C3744ds0();
        c3744ds0.b0 = this.b;
        return c3744ds0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C3744ds0) abstractC2902ai1).b0 = this.b;
    }
}
