package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.C6060mX;
import defpackage.V02;
import defpackage.X02;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollSemanticsElement;", "Lhi1;", "LV02;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class ScrollSemanticsElement extends AbstractC4776hi1 {
    public final X02 b;
    public final boolean c;
    public final C6060mX d;
    public final boolean e;
    public final boolean f;

    public ScrollSemanticsElement(X02 x02, boolean z, C6060mX c6060mX, boolean z2, boolean z3) {
        this.b = x02;
        this.c = z;
        this.d = c6060mX;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return AbstractC2894ag3.b(this.b, scrollSemanticsElement.b) && this.c == scrollSemanticsElement.c && AbstractC2894ag3.b(this.d, scrollSemanticsElement.d) && this.e == scrollSemanticsElement.e && this.f == scrollSemanticsElement.f;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(this.b.hashCode() * 31, 31, this.c);
        C6060mX c6060mX = this.d;
        return Boolean.hashCode(this.f) + AbstractC7055qD2.i((i + (c6060mX == null ? 0 : c6060mX.hashCode())) * 31, 31, this.e);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        V02 v02 = new V02();
        v02.b0 = this.b;
        v02.c0 = this.c;
        v02.d0 = this.f;
        return v02;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        V02 v02 = (V02) abstractC2902ai1;
        v02.b0 = this.b;
        v02.c0 = this.c;
        v02.d0 = this.f;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.b + ", reverseScrolling=" + this.c + ", flingBehavior=" + this.d + ", isScrollable=" + this.e + ", isVertical=" + this.f + ')';
    }
}
