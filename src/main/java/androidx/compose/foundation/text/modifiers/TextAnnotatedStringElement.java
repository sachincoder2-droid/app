package androidx.compose.foundation.text.modifiers;

import defpackage.AbstractC0707Gu0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.C0313Cz2;
import defpackage.C0950Jd;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC7175qg0;
import defpackage.InterfaceC9499zM;
import defpackage.Ma3;
import defpackage.ZA2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Lhi1;", "LCz2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final class TextAnnotatedStringElement extends AbstractC4776hi1 {
    public final C0950Jd b;
    public final ZA2 c;
    public final InterfaceC7175qg0 d;
    public final InterfaceC0139Bi0 e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final List j;
    public final InterfaceC0139Bi0 k;
    public final InterfaceC9499zM l;
    public final InterfaceC0139Bi0 m;

    public TextAnnotatedStringElement(C0950Jd c0950Jd, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, List list, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC9499zM interfaceC9499zM, InterfaceC0139Bi0 interfaceC0139Bi2) {
        this.b = c0950Jd;
        this.c = za2;
        this.d = interfaceC7175qg0;
        this.e = interfaceC0139Bi0;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = list;
        this.k = interfaceC0139Bi1;
        this.l = interfaceC9499zM;
        this.m = interfaceC0139Bi2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return AbstractC2894ag3.b(this.l, textAnnotatedStringElement.l) && AbstractC2894ag3.b(this.b, textAnnotatedStringElement.b) && AbstractC2894ag3.b(this.c, textAnnotatedStringElement.c) && AbstractC2894ag3.b(this.j, textAnnotatedStringElement.j) && AbstractC2894ag3.b(this.d, textAnnotatedStringElement.d) && this.e == textAnnotatedStringElement.e && this.m == textAnnotatedStringElement.m && Ma3.m(this.f, textAnnotatedStringElement.f) && this.g == textAnnotatedStringElement.g && this.h == textAnnotatedStringElement.h && this.i == textAnnotatedStringElement.i && this.k == textAnnotatedStringElement.k && AbstractC2894ag3.b(null, null);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.e;
        int i = (((AbstractC7055qD2.i(AbstractC0707Gu0.q(this.f, (iHashCode + (interfaceC0139Bi0 != null ? interfaceC0139Bi0.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int iHashCode2 = (i + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.k;
        int iHashCode3 = (iHashCode2 + (interfaceC0139Bi1 != null ? interfaceC0139Bi1.hashCode() : 0)) * 961;
        InterfaceC9499zM interfaceC9499zM = this.l;
        int iHashCode4 = (iHashCode3 + (interfaceC9499zM != null ? interfaceC9499zM.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi2 = this.m;
        return iHashCode4 + (interfaceC0139Bi2 != null ? interfaceC0139Bi2.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C0313Cz2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, null, this.l, this.m);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C0313Cz2 c0313Cz2 = (C0313Cz2) abstractC2902ai1;
        InterfaceC9499zM interfaceC9499zM = c0313Cz2.m0;
        InterfaceC9499zM interfaceC9499zM2 = this.l;
        boolean z = true;
        boolean z2 = !AbstractC2894ag3.b(interfaceC9499zM2, interfaceC9499zM);
        c0313Cz2.m0 = interfaceC9499zM2;
        if (!z2) {
            ZA2 za2 = c0313Cz2.c0;
            ZA2 za3 = this.c;
            if (za3 == za2) {
                za3.getClass();
            } else if (za3.a.b(za2.a)) {
            }
            z = false;
        }
        c0313Cz2.Q0(z, c0313Cz2.V0(this.b), c0313Cz2.U0(this.c, this.j, this.i, this.h, this.g, this.d, this.f), c0313Cz2.T0(this.e, this.k, null, this.m));
    }
}
