package androidx.compose.foundation.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1309Mp;
import defpackage.C8289uq0;
import defpackage.KK2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/VerticalAlignElement;", "Lhi1;", "LKK2;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
public final class VerticalAlignElement extends AbstractC4776hi1 {
    public final C1309Mp b = C8289uq0.Y;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        VerticalAlignElement verticalAlignElement = obj instanceof VerticalAlignElement ? (VerticalAlignElement) obj : null;
        if (verticalAlignElement == null) {
            return false;
        }
        return AbstractC2894ag3.b(this.b, verticalAlignElement.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        KK2 kk2 = new KK2();
        kk2.b0 = this.b;
        return kk2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((KK2) abstractC2902ai1).b0 = this.b;
    }
}
