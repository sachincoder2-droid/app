package androidx.compose.foundation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC8032tt;
import defpackage.C2161Uu;
import defpackage.C6417nr;
import defpackage.E92;
import defpackage.K10;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Lhi1;", "Lnr;", "foundation_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class BorderModifierNodeElement extends AbstractC4776hi1 {
    public final float b;
    public final AbstractC8032tt c;
    public final E92 d;

    public BorderModifierNodeElement(float f, AbstractC8032tt abstractC8032tt, E92 e92) {
        this.b = f;
        this.c = abstractC8032tt;
        this.d = e92;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return K10.a(this.b, borderModifierNodeElement.b) && AbstractC2894ag3.b(this.c, borderModifierNodeElement.c) && AbstractC2894ag3.b(this.d, borderModifierNodeElement.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C6417nr(this.b, this.c, this.d);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C6417nr c6417nr = (C6417nr) abstractC2902ai1;
        float f = c6417nr.e0;
        float f2 = this.b;
        boolean zA = K10.a(f, f2);
        C2161Uu c2161Uu = c6417nr.h0;
        if (!zA) {
            c6417nr.e0 = f2;
            c2161Uu.Q0();
        }
        AbstractC8032tt abstractC8032tt = c6417nr.f0;
        AbstractC8032tt abstractC8032tt2 = this.c;
        if (!AbstractC2894ag3.b(abstractC8032tt, abstractC8032tt2)) {
            c6417nr.f0 = abstractC8032tt2;
            c2161Uu.Q0();
        }
        E92 e92 = c6417nr.g0;
        E92 e93 = this.d;
        if (AbstractC2894ag3.b(e92, e93)) {
            return;
        }
        c6417nr.g0 = e93;
        c2161Uu.Q0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) K10.b(this.b)) + ", brush=" + this.c + ", shape=" + this.d + ')';
    }
}
