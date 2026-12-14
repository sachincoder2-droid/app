package androidx.compose.foundation.layout;

import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.LC0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicWidthElement;", "Lhi1;", "LLC0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class IntrinsicWidthElement extends AbstractC4776hi1 {
    public final int b = 2;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        return intrinsicWidthElement != null && this.b == intrinsicWidthElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC0094Ax.C(this.b) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        LC0 lc0 = new LC0();
        lc0.b0 = this.b;
        lc0.c0 = true;
        return lc0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        LC0 lc0 = (LC0) abstractC2902ai1;
        lc0.b0 = this.b;
        lc0.c0 = true;
    }
}
