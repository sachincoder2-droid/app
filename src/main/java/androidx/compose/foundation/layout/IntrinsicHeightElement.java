package androidx.compose.foundation.layout;

import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.IC0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicHeightElement;", "Lhi1;", "LIC0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class IntrinsicHeightElement extends AbstractC4776hi1 {
    public final int b = 1;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicHeightElement intrinsicHeightElement = obj instanceof IntrinsicHeightElement ? (IntrinsicHeightElement) obj : null;
        return intrinsicHeightElement != null && this.b == intrinsicHeightElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC0094Ax.C(this.b) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        IC0 ic0 = new IC0();
        ic0.b0 = this.b;
        ic0.c0 = true;
        return ic0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        IC0 ic0 = (IC0) abstractC2902ai1;
        ic0.b0 = this.b;
        ic0.c0 = true;
    }
}
