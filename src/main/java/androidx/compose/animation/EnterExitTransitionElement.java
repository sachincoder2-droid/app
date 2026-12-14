package androidx.compose.animation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.B80;
import defpackage.C2742a70;
import defpackage.C4348g70;
import defpackage.C4616h70;
import defpackage.InterfaceC0035Ai0;
import defpackage.JE2;
import defpackage.OE2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "Lhi1;", "Lg70;", "animation_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class EnterExitTransitionElement extends AbstractC4776hi1 {
    public final OE2 b;
    public final JE2 c;
    public final JE2 d;
    public final JE2 e;
    public final C4616h70 f;
    public final B80 g;
    public final InterfaceC0035Ai0 h;
    public final C2742a70 i;

    public EnterExitTransitionElement(OE2 oe2, JE2 je2, JE2 je3, JE2 je4, C4616h70 c4616h70, B80 b80, InterfaceC0035Ai0 interfaceC0035Ai0, C2742a70 c2742a70) {
        this.b = oe2;
        this.c = je2;
        this.d = je3;
        this.e = je4;
        this.f = c4616h70;
        this.g = b80;
        this.h = interfaceC0035Ai0;
        this.i = c2742a70;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return AbstractC2894ag3.b(this.b, enterExitTransitionElement.b) && AbstractC2894ag3.b(this.c, enterExitTransitionElement.c) && AbstractC2894ag3.b(this.d, enterExitTransitionElement.d) && AbstractC2894ag3.b(this.e, enterExitTransitionElement.e) && AbstractC2894ag3.b(this.f, enterExitTransitionElement.f) && AbstractC2894ag3.b(this.g, enterExitTransitionElement.g) && AbstractC2894ag3.b(this.h, enterExitTransitionElement.h) && AbstractC2894ag3.b(this.i, enterExitTransitionElement.i);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        JE2 je2 = this.c;
        int iHashCode2 = (iHashCode + (je2 == null ? 0 : je2.hashCode())) * 31;
        JE2 je3 = this.d;
        int iHashCode3 = (iHashCode2 + (je3 == null ? 0 : je3.hashCode())) * 31;
        JE2 je4 = this.e;
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.a.hashCode() + ((this.f.a.hashCode() + ((iHashCode3 + (je4 != null ? je4.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C4348g70(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C4348g70 c4348g70 = (C4348g70) abstractC2902ai1;
        c4348g70.b0 = this.b;
        c4348g70.c0 = this.c;
        c4348g70.d0 = this.d;
        c4348g70.e0 = this.e;
        c4348g70.f0 = this.f;
        c4348g70.g0 = this.g;
        c4348g70.h0 = this.h;
        c4348g70.i0 = this.i;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.b + ", sizeAnimation=" + this.c + ", offsetAnimation=" + this.d + ", slideAnimation=" + this.e + ", enter=" + this.f + ", exit=" + this.g + ", isEnabled=" + this.h + ", graphicsLayerBlock=" + this.i + ')';
    }
}
