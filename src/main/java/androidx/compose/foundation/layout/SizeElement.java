package androidx.compose.foundation.layout;

import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C2192Vb2;
import defpackage.K10;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Lhi1;", "LVb2;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class SizeElement extends AbstractC4776hi1 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;

    public SizeElement(float f, float f2, float f3, float f4, boolean z) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return K10.a(this.b, sizeElement.b) && K10.a(this.c, sizeElement.c) && K10.a(this.d, sizeElement.d) && K10.a(this.e, sizeElement.e) && this.f == sizeElement.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C2192Vb2 c2192Vb2 = new C2192Vb2();
        c2192Vb2.b0 = this.b;
        c2192Vb2.c0 = this.c;
        c2192Vb2.d0 = this.d;
        c2192Vb2.e0 = this.e;
        c2192Vb2.f0 = this.f;
        return c2192Vb2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C2192Vb2 c2192Vb2 = (C2192Vb2) abstractC2902ai1;
        c2192Vb2.b0 = this.b;
        c2192Vb2.c0 = this.c;
        c2192Vb2.d0 = this.d;
        c2192Vb2.e0 = this.e;
        c2192Vb2.f0 = this.f;
    }

    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, true);
    }
}
