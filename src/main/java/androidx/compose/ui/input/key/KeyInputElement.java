package androidx.compose.ui.input.key;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.InterfaceC0139Bi0;
import defpackage.PF0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/key/KeyInputElement;", "Lhi1;", "LPF0;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class KeyInputElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0139Bi0 c;

    public KeyInputElement(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        this.b = interfaceC0139Bi0;
        this.c = interfaceC0139Bi1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return AbstractC2894ag3.b(this.b, keyInputElement.b) && AbstractC2894ag3.b(this.c, keyInputElement.c);
    }

    public final int hashCode() {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
        int iHashCode = (interfaceC0139Bi0 == null ? 0 : interfaceC0139Bi0.hashCode()) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.c;
        return iHashCode + (interfaceC0139Bi1 != null ? interfaceC0139Bi1.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        PF0 pf0 = new PF0();
        pf0.b0 = this.b;
        pf0.c0 = this.c;
        return pf0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        PF0 pf0 = (PF0) abstractC2902ai1;
        pf0.b0 = this.b;
        pf0.c0 = this.c;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.b + ", onPreKeyEvent=" + this.c + ')';
    }
}
