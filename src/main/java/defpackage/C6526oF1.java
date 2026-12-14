package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: renamed from: oF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6526oF1 implements InterfaceC2598Yz0 {
    public final boolean a;
    public final float b;
    public final InterfaceC2232Vl2 c;

    public C6526oF1(boolean z, float f, InterfaceC6123mk1 interfaceC6123mk1) {
        this.a = z;
        this.b = f;
        this.c = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC2598Yz0
    public final InterfaceC2702Zz0 a(C1703Qj1 c1703Qj1, C7639sQ c7639sQ) {
        long jB;
        c7639sQ.b0(988743187);
        InterfaceC4988iW1 interfaceC4988iW1 = (InterfaceC4988iW1) c7639sQ.l(AbstractC5254jW1.a);
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.c;
        if (((C8427vM) interfaceC2232Vl2.getValue()).a != 16) {
            c7639sQ.b0(-303571590);
            c7639sQ.r(false);
            jB = ((C8427vM) interfaceC2232Vl2.getValue()).a;
        } else {
            c7639sQ.b0(-303521246);
            jB = interfaceC4988iW1.b(c7639sQ);
            c7639sQ.r(false);
        }
        InterfaceC6123mk1 interfaceC6123mk1O = T03.o(new C8427vM(jB), c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1O2 = T03.o(interfaceC4988iW1.a(c7639sQ), c7639sQ);
        c7639sQ.b0(331259447);
        ViewGroup viewGroupB = AbstractC5522kW1.b((View) c7639sQ.l(AndroidCompositionLocals_androidKt.f));
        boolean zG = c7639sQ.g(c1703Qj1) | c7639sQ.g(this) | c7639sQ.g(viewGroupB);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (zG || objQ == obj) {
            objQ = new C5012ic(this.a, this.b, interfaceC6123mk1O, interfaceC6123mk1O2, viewGroupB);
            c7639sQ.l0(objQ);
        }
        C5012ic c5012ic = (C5012ic) objQ;
        c7639sQ.r(false);
        boolean zG2 = c7639sQ.g(c1703Qj1) | c7639sQ.i(c5012ic);
        Object objQ2 = c7639sQ.Q();
        if (zG2 || objQ2 == obj) {
            objQ2 = new NV1(c1703Qj1, c5012ic, null);
            c7639sQ.l0(objQ2);
        }
        A03.f(c5012ic, c1703Qj1, (InterfaceC0555Fi0) objQ2, c7639sQ);
        c7639sQ.r(false);
        return c5012ic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6526oF1)) {
            return false;
        }
        C6526oF1 c6526oF1 = (C6526oF1) obj;
        return this.a == c6526oF1.a && K10.a(this.b, c6526oF1.b) && AbstractC2894ag3.b(this.c, c6526oF1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC1258Mc0.g(this.b, Boolean.hashCode(this.a) * 31, 31);
    }
}
