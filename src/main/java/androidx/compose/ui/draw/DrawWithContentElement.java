package androidx.compose.ui.draw;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C4060f30;
import defpackage.InterfaceC0139Bi0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/DrawWithContentElement;", "Lhi1;", "Lf30;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class DrawWithContentElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;

    public DrawWithContentElement(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && AbstractC2894ag3.b(this.b, ((DrawWithContentElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C4060f30 c4060f30 = new C4060f30();
        c4060f30.b0 = this.b;
        return c4060f30;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C4060f30) abstractC2902ai1).b0 = this.b;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.b + ')';
    }
}
