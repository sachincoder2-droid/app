package androidx.compose.foundation.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0070Ar;
import defpackage.C1413Np;
import defpackage.X8;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/BoxChildDataElement;", "Lhi1;", "LAr;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class BoxChildDataElement extends AbstractC4776hi1 {
    public final X8 b;
    public final boolean c;

    public BoxChildDataElement(C1413Np c1413Np, boolean z) {
        this.b = c1413Np;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return AbstractC2894ag3.b(this.b, boxChildDataElement.b) && this.c == boxChildDataElement.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C0070Ar c0070Ar = new C0070Ar();
        c0070Ar.b0 = this.b;
        c0070Ar.c0 = this.c;
        return c0070Ar;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C0070Ar c0070Ar = (C0070Ar) abstractC2902ai1;
        c0070Ar.b0 = this.b;
        c0070Ar.c0 = this.c;
    }
}
