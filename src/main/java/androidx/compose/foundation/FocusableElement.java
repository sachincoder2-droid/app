package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1478Of0;
import defpackage.C1703Qj1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/FocusableElement;", "Lhi1;", "LOf0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class FocusableElement extends AbstractC4776hi1 {
    public final C1703Qj1 b;

    public FocusableElement(C1703Qj1 c1703Qj1) {
        this.b = c1703Qj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return AbstractC2894ag3.b(this.b, ((FocusableElement) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        C1703Qj1 c1703Qj1 = this.b;
        if (c1703Qj1 != null) {
            return c1703Qj1.hashCode();
        }
        return 0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C1478Of0(this.b);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C1478Of0) abstractC2902ai1).T0(this.b);
    }
}
