package androidx.compose.foundation.text.modifiers;

import defpackage.AbstractC0707Gu0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC5848li3;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7055qD2;
import defpackage.B53;
import defpackage.C7251qy1;
import defpackage.InterfaceC7175qg0;
import defpackage.InterfaceC9499zM;
import defpackage.Ma3;
import defpackage.Mf3;
import defpackage.Ug3;
import defpackage.YA2;
import defpackage.ZA2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Lhi1;", "LYA2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final class TextStringSimpleElement extends AbstractC4776hi1 {
    public final String b;
    public final ZA2 c;
    public final InterfaceC7175qg0 d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;
    public final InterfaceC9499zM i;

    public TextStringSimpleElement(String str, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, int i, boolean z, int i2, int i3, InterfaceC9499zM interfaceC9499zM) {
        this.b = str;
        this.c = za2;
        this.d = interfaceC7175qg0;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
        this.i = interfaceC9499zM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return AbstractC2894ag3.b(this.i, textStringSimpleElement.i) && AbstractC2894ag3.b(this.b, textStringSimpleElement.b) && AbstractC2894ag3.b(this.c, textStringSimpleElement.c) && AbstractC2894ag3.b(this.d, textStringSimpleElement.d) && Ma3.m(this.e, textStringSimpleElement.e) && this.f == textStringSimpleElement.f && this.g == textStringSimpleElement.g && this.h == textStringSimpleElement.h;
    }

    public final int hashCode() {
        int i = (((AbstractC7055qD2.i(AbstractC0707Gu0.q(this.e, (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 31;
        InterfaceC9499zM interfaceC9499zM = this.i;
        return i + (interfaceC9499zM != null ? interfaceC9499zM.hashCode() : 0);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        YA2 ya2 = new YA2();
        ya2.b0 = this.b;
        ya2.c0 = this.c;
        ya2.d0 = this.d;
        ya2.e0 = this.e;
        ya2.f0 = this.f;
        ya2.g0 = this.g;
        ya2.h0 = this.h;
        ya2.i0 = this.i;
        return ya2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        boolean z;
        boolean z2;
        YA2 ya2 = (YA2) abstractC2902ai1;
        InterfaceC9499zM interfaceC9499zM = ya2.i0;
        InterfaceC9499zM interfaceC9499zM2 = this.i;
        boolean z3 = true;
        boolean z4 = !AbstractC2894ag3.b(interfaceC9499zM2, interfaceC9499zM);
        ya2.i0 = interfaceC9499zM2;
        ZA2 za2 = this.c;
        if (z4) {
            z = true;
        } else {
            ZA2 za3 = ya2.c0;
            if (za2 == za3) {
                za2.getClass();
            } else if (!za2.a.b(za3.a)) {
                z = true;
            }
            z = false;
        }
        String str = ya2.b0;
        String str2 = this.b;
        if (AbstractC2894ag3.b(str, str2)) {
            z2 = false;
        } else {
            ya2.b0 = str2;
            ya2.m0 = null;
            z2 = true;
        }
        boolean z5 = !ya2.c0.d(za2);
        ya2.c0 = za2;
        int i = ya2.h0;
        int i2 = this.h;
        if (i != i2) {
            ya2.h0 = i2;
            z5 = true;
        }
        int i3 = ya2.g0;
        int i4 = this.g;
        if (i3 != i4) {
            ya2.g0 = i4;
            z5 = true;
        }
        boolean z6 = ya2.f0;
        boolean z7 = this.f;
        if (z6 != z7) {
            ya2.f0 = z7;
            z5 = true;
        }
        InterfaceC7175qg0 interfaceC7175qg0 = ya2.d0;
        InterfaceC7175qg0 interfaceC7175qg1 = this.d;
        if (!AbstractC2894ag3.b(interfaceC7175qg0, interfaceC7175qg1)) {
            ya2.d0 = interfaceC7175qg1;
            z5 = true;
        }
        int i5 = ya2.e0;
        int i6 = this.e;
        if (Ma3.m(i5, i6)) {
            z3 = z5;
        } else {
            ya2.e0 = i6;
        }
        if (z2 || z3) {
            C7251qy1 c7251qy1Q0 = ya2.Q0();
            String str3 = ya2.b0;
            ZA2 za4 = ya2.c0;
            InterfaceC7175qg0 interfaceC7175qg2 = ya2.d0;
            int i7 = ya2.e0;
            boolean z8 = ya2.f0;
            int i8 = ya2.g0;
            int i9 = ya2.h0;
            c7251qy1Q0.a = str3;
            c7251qy1Q0.b = za4;
            c7251qy1Q0.c = interfaceC7175qg2;
            c7251qy1Q0.d = i7;
            c7251qy1Q0.e = z8;
            c7251qy1Q0.f = i8;
            c7251qy1Q0.g = i9;
            c7251qy1Q0.j = null;
            c7251qy1Q0.n = null;
            c7251qy1Q0.o = null;
            c7251qy1Q0.q = -1;
            c7251qy1Q0.r = -1;
            c7251qy1Q0.p = AbstractC5848li3.i(0, 0, 0, 0);
            c7251qy1Q0.l = Mf3.a(0, 0);
            c7251qy1Q0.k = false;
        }
        if (ya2.a0) {
            if (z2 || (z && ya2.l0 != null)) {
                AbstractC6820pM.g(ya2);
            }
            if (z2 || z3) {
                Ug3.d(ya2);
                B53.a(ya2);
            }
            if (z) {
                B53.a(ya2);
            }
        }
    }
}
