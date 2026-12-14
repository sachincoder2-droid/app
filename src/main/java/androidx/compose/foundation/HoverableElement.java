package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1703Qj1;
import defpackage.C9101xs0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/HoverableElement;", "Lhi1;", "Lxs0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class HoverableElement extends AbstractC4776hi1 {
    public final C1703Qj1 b;

    public HoverableElement(C1703Qj1 c1703Qj1) {
        this.b = c1703Qj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && AbstractC2894ag3.b(((HoverableElement) obj).b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() * 31;
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C9101xs0 c9101xs0 = new C9101xs0();
        c9101xs0.b0 = this.b;
        return c9101xs0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C9101xs0 c9101xs0 = (C9101xs0) abstractC2902ai1;
        C1703Qj1 c1703Qj1 = c9101xs0.b0;
        C1703Qj1 c1703Qj2 = this.b;
        if (AbstractC2894ag3.b(c1703Qj1, c1703Qj2)) {
            return;
        }
        c9101xs0.S0();
        c9101xs0.b0 = c1703Qj2;
    }
}
