package androidx.compose.ui.draw;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.InterfaceC0139Bi0;
import defpackage.U20;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/DrawBehindElement;", "Lhi1;", "LU20;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class DrawBehindElement extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;

    public DrawBehindElement(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && AbstractC2894ag3.b(this.b, ((DrawBehindElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        U20 u20 = new U20();
        u20.b0 = this.b;
        return u20;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((U20) abstractC2902ai1).b0 = this.b;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.b + ')';
    }
}
