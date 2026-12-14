package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.C7265r12;
import defpackage.X02;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "Lhi1;", "Lr12;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final class ScrollingLayoutElement extends AbstractC4776hi1 {
    public final X02 b;
    public final boolean c;
    public final boolean d;

    public ScrollingLayoutElement(X02 x02, boolean z, boolean z2) {
        this.b = x02;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return AbstractC2894ag3.b(this.b, scrollingLayoutElement.b) && this.c == scrollingLayoutElement.c && this.d == scrollingLayoutElement.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC7055qD2.i(this.b.hashCode() * 31, 31, this.c);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C7265r12 c7265r12 = new C7265r12();
        c7265r12.b0 = this.b;
        c7265r12.c0 = this.c;
        c7265r12.d0 = this.d;
        return c7265r12;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C7265r12 c7265r12 = (C7265r12) abstractC2902ai1;
        c7265r12.b0 = this.b;
        c7265r12.c0 = this.c;
        c7265r12.d0 = this.d;
    }
}
