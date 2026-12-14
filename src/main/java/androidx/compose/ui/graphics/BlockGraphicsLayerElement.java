package androidx.compose.ui.graphics;

import defpackage.AbstractC0472En1;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1210Lq;
import defpackage.InterfaceC0139Bi0;
import defpackage.S03;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;", "Lhi1;", "LLq;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class BlockGraphicsLayerElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;

    public BlockGraphicsLayerElement(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && AbstractC2894ag3.b(this.b, ((BlockGraphicsLayerElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C1210Lq(this.b);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C1210Lq c1210Lq = (C1210Lq) abstractC2902ai1;
        c1210Lq.b0 = this.b;
        AbstractC0472En1 abstractC0472En1 = S03.f(c1210Lq, 2).b0;
        if (abstractC0472En1 != null) {
            abstractC0472En1.v1(c1210Lq.b0, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.b + ')';
    }
}
