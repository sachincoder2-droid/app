package androidx.compose.foundation.layout;

import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C2351Wp1;
import defpackage.K10;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/OffsetElement;", "Lhi1;", "LWp1;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class OffsetElement extends AbstractC4776hi1 {
    public final float b;
    public final float c;

    public OffsetElement(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        if (offsetElement == null) {
            return false;
        }
        return K10.a(this.b, offsetElement.b) && K10.a(this.c, offsetElement.c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC1258Mc0.g(this.c, Float.hashCode(this.b) * 31, 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C2351Wp1 c2351Wp1 = new C2351Wp1();
        c2351Wp1.b0 = this.b;
        c2351Wp1.c0 = this.c;
        c2351Wp1.d0 = true;
        return c2351Wp1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C2351Wp1 c2351Wp1 = (C2351Wp1) abstractC2902ai1;
        c2351Wp1.b0 = this.b;
        c2351Wp1.c0 = this.c;
        c2351Wp1.d0 = true;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) K10.b(this.b)) + ", y=" + ((Object) K10.b(this.c)) + ", rtlAware=true)";
    }
}
