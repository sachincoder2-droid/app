package androidx.compose.foundation.layout;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.K10;
import defpackage.ZH2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsElement;", "Lhi1;", "LZH2;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
final class UnspecifiedConstraintsElement extends AbstractC4776hi1 {
    public final float b;
    public final float c;

    public UnspecifiedConstraintsElement(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return K10.a(this.b, unspecifiedConstraintsElement.b) && K10.a(this.c, unspecifiedConstraintsElement.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        ZH2 zh2 = new ZH2();
        zh2.b0 = this.b;
        zh2.c0 = this.c;
        return zh2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ZH2 zh2 = (ZH2) abstractC2902ai1;
        zh2.b0 = this.b;
        zh2.c0 = this.c;
    }
}
