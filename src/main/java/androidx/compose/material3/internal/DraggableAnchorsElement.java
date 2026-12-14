package androidx.compose.material3.internal;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C9274yW2;
import defpackage.EnumC1855Rv1;
import defpackage.InterfaceC0555Fi0;
import defpackage.M20;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsElement;", "T", "Lhi1;", "LM20;", "material3_release"}, k = 1, mv = {1, 8, 0})
final class DraggableAnchorsElement<T> extends AbstractC4776hi1 {
    public final C9274yW2 b;
    public final InterfaceC0555Fi0 c;
    public final EnumC1855Rv1 d;

    public DraggableAnchorsElement(C9274yW2 c9274yW2, InterfaceC0555Fi0 interfaceC0555Fi0) {
        EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.O;
        this.b = c9274yW2;
        this.c = interfaceC0555Fi0;
        this.d = enumC1855Rv1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        return AbstractC2894ag3.b(this.b, draggableAnchorsElement.b) && this.c == draggableAnchorsElement.c && this.d == draggableAnchorsElement.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        M20 m20 = new M20();
        m20.b0 = this.b;
        m20.c0 = this.c;
        m20.d0 = this.d;
        return m20;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        M20 m20 = (M20) abstractC2902ai1;
        m20.b0 = this.b;
        m20.c0 = this.c;
        m20.d0 = this.d;
    }
}
