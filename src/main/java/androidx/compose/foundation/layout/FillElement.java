package androidx.compose.foundation.layout;

import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C7160qd0;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Lhi1;", "Lqd0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
public final class FillElement extends AbstractC4776hi1 {
    public final int b;
    public final float c;

    public FillElement(float f, int i) {
        this.b = i;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.b == fillElement.b && this.c == fillElement.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (AbstractC0094Ax.C(this.b) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C7160qd0 c7160qd0 = new C7160qd0();
        c7160qd0.b0 = this.b;
        c7160qd0.c0 = this.c;
        return c7160qd0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C7160qd0 c7160qd0 = (C7160qd0) abstractC2902ai1;
        c7160qd0.b0 = this.b;
        c7160qd0.c0 = this.c;
    }
}
