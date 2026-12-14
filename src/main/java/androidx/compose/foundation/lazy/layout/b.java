package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.A03;
import defpackage.AbstractC3548d73;
import defpackage.AbstractC3600dK0;
import defpackage.AbstractC6814pK1;
import defpackage.C0715Gw0;
import defpackage.C3332cK0;
import defpackage.C3480ct;
import defpackage.C4534go2;
import defpackage.C5670l4;
import defpackage.C6300nQ;
import defpackage.C6536oI;
import defpackage.C7639sQ;
import defpackage.HH0;
import defpackage.HX1;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0555Fi0;
import defpackage.InterfaceC0659Gi0;
import defpackage.InterfaceC2232Vl2;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC6123mk1;
import defpackage.NY;
import defpackage.RJ0;
import defpackage.RunnableC4476gc;
import defpackage.S8;
import defpackage.UG2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C3332cK0 P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC2232Vl2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C3332cK0 c3332cK0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = c3332cK0;
        this.Q = interfaceC3170bi1;
        this.R = interfaceC0555Fi0;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC3170bi1 interfaceC3170bi1K;
        Object obj4;
        HX1 hx1 = (HX1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = new RJ0(hx1, new C3480ct((InterfaceC6123mk1) this.S, 3));
            c7639sQ.l0(objQ);
        }
        RJ0 rj0 = (RJ0) objQ;
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = new C4534go2(new NY(rj0));
            c7639sQ.l0(objQ2);
        }
        C4534go2 c4534go2 = (C4534go2) objQ2;
        C3332cK0 c3332cK0 = this.P;
        if (c3332cK0 != null) {
            c7639sQ.b0(205264983);
            c7639sQ.b0(6622915);
            C0715Gw0 c0715Gw0 = AbstractC6814pK1.a;
            if (c0715Gw0 != null) {
                c7639sQ.b0(1213893039);
                c7639sQ.r(false);
                obj4 = c0715Gw0;
            } else {
                c7639sQ.b0(1213931944);
                View view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
                boolean zG = c7639sQ.g(view);
                Object objQ3 = c7639sQ.Q();
                if (zG || objQ3 == c6536oI) {
                    objQ3 = new RunnableC4476gc(view);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                obj4 = (RunnableC4476gc) objQ3;
            }
            c7639sQ.r(false);
            Object[] objArr = {c3332cK0, rj0, c4534go2, obj4};
            boolean zG2 = c7639sQ.g(c3332cK0) | c7639sQ.i(rj0) | c7639sQ.i(c4534go2) | c7639sQ.i(obj4);
            Object objQ4 = c7639sQ.Q();
            if (zG2 || objQ4 == c6536oI) {
                C5670l4 c5670l4 = new C5670l4(c3332cK0, rj0, c4534go2, obj4, 15);
                c7639sQ.l0(c5670l4);
                objQ4 = c5670l4;
            }
            A03.c(objArr, (InterfaceC0139Bi0) objQ4, c7639sQ);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(205858881);
            c7639sQ.r(false);
        }
        int i = AbstractC3600dK0.b;
        InterfaceC3170bi1 interfaceC3170bi1 = this.Q;
        if (c3332cK0 != null && (interfaceC3170bi1K = interfaceC3170bi1.k(new TraversablePrefetchStateModifierElement(c3332cK0))) != null) {
            interfaceC3170bi1 = interfaceC3170bi1K;
        }
        boolean zG3 = c7639sQ.g(rj0);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.R;
        boolean zG4 = zG3 | c7639sQ.g(interfaceC0555Fi0);
        Object objQ5 = c7639sQ.Q();
        if (zG4 || objQ5 == c6536oI) {
            objQ5 = new S8(15, rj0, interfaceC0555Fi0);
            c7639sQ.l0(objQ5);
        }
        AbstractC3548d73.b(c4534go2, interfaceC3170bi1, (InterfaceC0555Fi0) objQ5, c7639sQ, 8);
        return UG2.a;
    }
}
