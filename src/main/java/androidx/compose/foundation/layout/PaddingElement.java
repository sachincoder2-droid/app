package androidx.compose.foundation.layout;

import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1863Rx1;
import defpackage.K10;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Lhi1;", "LRx1;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class PaddingElement extends AbstractC4776hi1 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public PaddingElement(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        if ((f < 0.0f && !K10.a(f, Float.NaN)) || ((f2 < 0.0f && !K10.a(f2, Float.NaN)) || ((f3 < 0.0f && !K10.a(f3, Float.NaN)) || (f4 < 0.0f && !K10.a(f4, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && K10.a(this.b, paddingElement.b) && K10.a(this.c, paddingElement.c) && K10.a(this.d, paddingElement.d) && K10.a(this.e, paddingElement.e);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C1863Rx1 c1863Rx1 = new C1863Rx1();
        c1863Rx1.b0 = this.b;
        c1863Rx1.c0 = this.c;
        c1863Rx1.d0 = this.d;
        c1863Rx1.e0 = this.e;
        c1863Rx1.f0 = true;
        return c1863Rx1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C1863Rx1 c1863Rx1 = (C1863Rx1) abstractC2902ai1;
        c1863Rx1.b0 = this.b;
        c1863Rx1.c0 = this.c;
        c1863Rx1.d0 = this.d;
        c1863Rx1.e0 = this.e;
        c1863Rx1.f0 = true;
    }
}
