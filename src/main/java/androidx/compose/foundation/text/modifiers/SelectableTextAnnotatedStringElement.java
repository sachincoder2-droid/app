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
import defpackage.P22;
import defpackage.Ug3;
import defpackage.Z22;
import defpackage.ZA2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Lhi1;", "LP22;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class SelectableTextAnnotatedStringElement extends AbstractC4776hi1 {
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
    public final Z22 l;
    public final InterfaceC9499zM m;

    public SelectableTextAnnotatedStringElement(C0950Jd c0950Jd, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, List list, InterfaceC0139Bi0 interfaceC0139Bi1, Z22 z22, InterfaceC9499zM interfaceC9499zM) {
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
        this.l = z22;
        this.m = interfaceC9499zM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return AbstractC2894ag3.b(this.m, selectableTextAnnotatedStringElement.m) && AbstractC2894ag3.b(this.b, selectableTextAnnotatedStringElement.b) && AbstractC2894ag3.b(this.c, selectableTextAnnotatedStringElement.c) && AbstractC2894ag3.b(this.j, selectableTextAnnotatedStringElement.j) && AbstractC2894ag3.b(this.d, selectableTextAnnotatedStringElement.d) && this.e == selectableTextAnnotatedStringElement.e && Ma3.m(this.f, selectableTextAnnotatedStringElement.f) && this.g == selectableTextAnnotatedStringElement.g && this.h == selectableTextAnnotatedStringElement.h && this.i == selectableTextAnnotatedStringElement.i && this.k == selectableTextAnnotatedStringElement.k && AbstractC2894ag3.b(this.l, selectableTextAnnotatedStringElement.l);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.e;
        int i = (((AbstractC7055qD2.i(AbstractC0707Gu0.q(this.f, (iHashCode + (interfaceC0139Bi0 != null ? interfaceC0139Bi0.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int iHashCode2 = (i + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.k;
        int iHashCode3 = (iHashCode2 + (interfaceC0139Bi1 != null ? interfaceC0139Bi1.hashCode() : 0)) * 31;
        Z22 z22 = this.l;
        int iHashCode4 = (iHashCode3 + (z22 != null ? z22.hashCode() : 0)) * 31;
        InterfaceC9499zM interfaceC9499zM = this.m;
        return iHashCode4 + (interfaceC9499zM != null ? interfaceC9499zM.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new P22(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        P22 p22 = (P22) abstractC2902ai1;
        C0313Cz2 c0313Cz2 = p22.f0;
        InterfaceC9499zM interfaceC9499zM = c0313Cz2.m0;
        InterfaceC9499zM interfaceC9499zM2 = this.m;
        boolean z = true;
        boolean z2 = !AbstractC2894ag3.b(interfaceC9499zM2, interfaceC9499zM);
        c0313Cz2.m0 = interfaceC9499zM2;
        ZA2 za2 = this.c;
        if (!z2) {
            ZA2 za3 = c0313Cz2.c0;
            if (za2 == za3) {
                za2.getClass();
            } else if (za2.a.b(za3.a)) {
            }
            z = false;
        }
        boolean zV0 = c0313Cz2.V0(this.b);
        boolean zU0 = p22.f0.U0(za2, this.j, this.i, this.h, this.g, this.d, this.f);
        InterfaceC0139Bi0 interfaceC0139Bi0 = p22.e0;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.e;
        InterfaceC0139Bi0 interfaceC0139Bi2 = this.k;
        Z22 z22 = this.l;
        c0313Cz2.Q0(z, zV0, zU0, c0313Cz2.T0(interfaceC0139Bi1, interfaceC0139Bi2, z22, interfaceC0139Bi0));
        p22.d0 = z22;
        Ug3.d(p22);
    }

    public final String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.b) + ", style=" + this.c + ", fontFamilyResolver=" + this.d + ", onTextLayout=" + this.e + ", overflow=" + ((Object) Ma3.n(this.f)) + ", softWrap=" + this.g + ", maxLines=" + this.h + ", minLines=" + this.i + ", placeholders=" + this.j + ", onPlaceholderLayout=" + this.k + ", selectionController=" + this.l + ", color=" + this.m + ')';
    }
}
