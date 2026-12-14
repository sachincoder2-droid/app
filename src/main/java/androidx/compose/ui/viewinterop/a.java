package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.AB1;
import defpackage.AbstractC1465Oc;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC2904ai3;
import defpackage.AbstractC3172bi3;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC8176uQ0;
import defpackage.B1;
import defpackage.BO1;
import defpackage.C0751Hf0;
import defpackage.C1777Rc;
import defpackage.C1881Sc;
import defpackage.C1985Tc;
import defpackage.C3673dc;
import defpackage.C4962iQ;
import defpackage.C6300nQ;
import defpackage.C7104qQ;
import defpackage.C7639sQ;
import defpackage.C8406vG2;
import defpackage.CQ;
import defpackage.Cf3;
import defpackage.EnumC8144uI0;
import defpackage.GY;
import defpackage.HI0;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0347Di0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC5228jQ;
import defpackage.InterfaceC6289nN0;
import defpackage.LX1;
import defpackage.MP;
import defpackage.NX1;
import defpackage.OL2;
import defpackage.Ve3;
import defpackage.YX1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        c7639sQ.d0(-1783766393);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC0139Bi2 = interfaceC0139Bi1;
        } else {
            C3673dc c3673dc = C3673dc.U;
            b(interfaceC0139Bi0, interfaceC3170bi1, null, c3673dc, c3673dc, c7639sQ, (i3 & 14) | 3072 | (i3 & 112) | ((i3 << 6) & 57344));
            interfaceC0139Bi2 = c3673dc;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) interfaceC0139Bi0, (Object) interfaceC3170bi1, (InterfaceC0347Di0) interfaceC0139Bi2, i, 5);
        }
    }

    public static final void b(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC0139Bi0 interfaceC0139Bi3, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC0139Bi0 interfaceC0139Bi4;
        c7639sQ.d0(-180024211);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi3) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC0139Bi4 = interfaceC0139Bi1;
        } else {
            int i4 = c7639sQ.P;
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(FocusGroupPropertiesElement.b);
            FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = new AbstractC4776hi1() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                public final boolean equals(Object obj) {
                    return obj == this;
                }

                public final int hashCode() {
                    return 1739042953;
                }

                @Override // defpackage.AbstractC4776hi1
                public final AbstractC2902ai1 m() {
                    return new C0751Hf0();
                }

                @Override // defpackage.AbstractC4776hi1
                public final /* bridge */ /* synthetic */ void n(AbstractC2902ai1 abstractC2902ai1) {
                }
            };
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K.k(focusTargetNode$FocusTargetElement).k(FocusTargetPropertiesElement.b).k(focusTargetNode$FocusTargetElement));
            GY gy = (GY) c7639sQ.l(CQ.f);
            EnumC8144uI0 enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
            AB1 ab1N = c7639sQ.n();
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            YX1 yx1 = (YX1) c7639sQ.l(AndroidCompositionLocals_androidKt.e);
            c7639sQ.b0(608726777);
            int i5 = i3 & 14;
            int i6 = c7639sQ.P;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            C7104qQ c7104qQQ = AbstractC2904ai3.q(c7639sQ);
            LX1 lx1 = (LX1) c7639sQ.l(NX1.a);
            View view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            boolean zI = c7639sQ.i(context) | ((((i5 & 14) ^ 6) > 4 && c7639sQ.g(interfaceC0139Bi0)) || (i5 & 6) == 4) | c7639sQ.i(c7104qQQ) | c7639sQ.i(lx1) | c7639sQ.e(i6) | c7639sQ.i(view);
            Object objQ = c7639sQ.Q();
            if (zI || objQ == C6300nQ.a) {
                Object c1985Tc = new C1985Tc(context, interfaceC0139Bi0, c7104qQQ, lx1, i6, view);
                c7639sQ.l0(c1985Tc);
                objQ = c1985Tc;
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
            if (!(c7639sQ.a instanceof C8406vG2)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.W(null, 125, 1, null);
            c7639sQ.q = true;
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            InterfaceC5228jQ.g.getClass();
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ, C1777Rc.S, interfaceC3170bi1C);
            Ve3.g(c7639sQ, C1777Rc.T, gy);
            Ve3.g(c7639sQ, C1777Rc.U, interfaceC6289nN0);
            Ve3.g(c7639sQ, C1777Rc.V, yx1);
            Ve3.g(c7639sQ, C1777Rc.W, enumC8144uI0);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C1777Rc.Q, interfaceC0139Bi3);
            Ve3.g(c7639sQ, C1777Rc.R, interfaceC0139Bi2);
            c7639sQ.r(true);
            c7639sQ.r(false);
            interfaceC0139Bi4 = null;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc((Object) interfaceC0139Bi0, interfaceC3170bi1, (Object) interfaceC0139Bi4, (Object) interfaceC0139Bi2, (InterfaceC0347Di0) interfaceC0139Bi3, i, 0);
        }
    }

    public static final OL2 c(HI0 hi0) {
        AbstractC1465Oc abstractC1465Oc = hi0.X;
        if (abstractC1465Oc != null) {
            return (OL2) abstractC1465Oc;
        }
        Cf3.e("Required value was null.");
        throw null;
    }
}
