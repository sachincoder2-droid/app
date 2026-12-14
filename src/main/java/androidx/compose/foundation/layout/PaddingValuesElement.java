package androidx.compose.foundation.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C2383Wx1;
import defpackage.InterfaceC1967Sx1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesElement;", "Lhi1;", "LWx1;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class PaddingValuesElement extends AbstractC4776hi1 {
    public final InterfaceC1967Sx1 b;

    public PaddingValuesElement(InterfaceC1967Sx1 interfaceC1967Sx1) {
        this.b = interfaceC1967Sx1;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return AbstractC2894ag3.b(this.b, paddingValuesElement.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C2383Wx1 c2383Wx1 = new C2383Wx1();
        c2383Wx1.b0 = this.b;
        return c2383Wx1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C2383Wx1) abstractC2902ai1).b0 = this.b;
    }
}
