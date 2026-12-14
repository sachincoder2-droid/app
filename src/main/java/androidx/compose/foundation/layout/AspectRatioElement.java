package androidx.compose.foundation.layout;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0970Ji;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioElement;", "Lhi1;", "LJi;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class AspectRatioElement extends AbstractC4776hi1 {
    public final float b;
    public final boolean c;

    public AspectRatioElement(float f, boolean z) {
        this.b = f;
        this.c = z;
        if (f > 0.0f) {
            return;
        }
        throw new IllegalArgumentException(("aspectRatio " + f + " must be > 0").toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null) {
            return false;
        }
        if (this.b == aspectRatioElement.b) {
            if (this.c == ((AspectRatioElement) obj).c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C0970Ji c0970Ji = new C0970Ji();
        c0970Ji.b0 = this.b;
        c0970Ji.c0 = this.c;
        return c0970Ji;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C0970Ji c0970Ji = (C0970Ji) abstractC2902ai1;
        c0970Ji.b0 = this.b;
        c0970Ji.c0 = this.c;
    }
}
