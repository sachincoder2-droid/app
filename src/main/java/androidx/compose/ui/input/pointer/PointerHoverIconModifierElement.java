package androidx.compose.ui.input.pointer;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0524Fa1;
import defpackage.C2293Wb;
import defpackage.C5766lQ1;
import defpackage.C8417vJ1;
import defpackage.InterfaceC8685wJ1;
import defpackage.Wb3;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "Lhi1;", "LvJ1;", "ui_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class PointerHoverIconModifierElement extends AbstractC4776hi1 {
    public final InterfaceC8685wJ1 b;
    public final boolean c;

    public PointerHoverIconModifierElement(C2293Wb c2293Wb, boolean z) {
        this.b = c2293Wb;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return AbstractC2894ag3.b(this.b, pointerHoverIconModifierElement.b) && this.c == pointerHoverIconModifierElement.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (((C2293Wb) this.b).b * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        boolean z = this.c;
        C2293Wb c2293Wb = (C2293Wb) this.b;
        C8417vJ1 c8417vJ1 = new C8417vJ1();
        c8417vJ1.b0 = c2293Wb;
        c8417vJ1.c0 = z;
        return c8417vJ1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C8417vJ1 c8417vJ1 = (C8417vJ1) abstractC2902ai1;
        InterfaceC8685wJ1 interfaceC8685wJ1 = c8417vJ1.b0;
        InterfaceC8685wJ1 interfaceC8685wJ2 = this.b;
        if (!AbstractC2894ag3.b(interfaceC8685wJ1, interfaceC8685wJ2)) {
            c8417vJ1.b0 = interfaceC8685wJ2;
            if (c8417vJ1.d0) {
                c8417vJ1.R0();
            }
        }
        boolean z = c8417vJ1.c0;
        boolean z2 = this.c;
        if (z != z2) {
            c8417vJ1.c0 = z2;
            if (z2) {
                if (c8417vJ1.d0) {
                    c8417vJ1.Q0();
                    return;
                }
                return;
            }
            boolean z3 = c8417vJ1.d0;
            if (z3 && z3) {
                if (!z2) {
                    C5766lQ1 c5766lQ1 = new C5766lQ1();
                    Wb3.g(c8417vJ1, new C0524Fa1(c5766lQ1, 2));
                    C8417vJ1 c8417vJ2 = (C8417vJ1) c5766lQ1.O;
                    if (c8417vJ2 != null) {
                        c8417vJ1 = c8417vJ2;
                    }
                }
                c8417vJ1.Q0();
            }
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.b + ", overrideDescendants=" + this.c + ')';
    }
}
