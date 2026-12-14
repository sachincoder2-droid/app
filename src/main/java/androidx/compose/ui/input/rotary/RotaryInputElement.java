package androidx.compose.ui.input.rotary;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.G1;
import defpackage.InterfaceC0139Bi0;
import defpackage.NW1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "Lhi1;", "LNW1;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class RotaryInputElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b = G1.o0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return AbstractC2894ag3.b(this.b, ((RotaryInputElement) obj).b) && AbstractC2894ag3.b(null, null);
        }
        return false;
    }

    public final int hashCode() {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
        return (interfaceC0139Bi0 == null ? 0 : interfaceC0139Bi0.hashCode()) * 31;
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        NW1 nw1 = new NW1();
        nw1.b0 = this.b;
        nw1.c0 = null;
        return nw1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        NW1 nw1 = (NW1) abstractC2902ai1;
        nw1.b0 = this.b;
        nw1.c0 = null;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.b + ", onPreRotaryScrollEvent=null)";
    }
}
