package defpackage;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YW2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YW2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((YW2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        YW2 yw2 = new YW2(this.U, interfaceC4174fU);
        yw2.T = obj;
        return yw2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context context;
        Object obj2 = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context2 = this.U;
                C6630oe1 c6630oe1F = C6630oe1.r.f(context2);
                synchronized (c6630oe1F.e) {
                    List listG = c6630oe1F.g();
                    if (listG.size() != 0) {
                        c6630oe1F.o(true);
                        listG.clear();
                        ((HashMap) c6630oe1F.g.P).clear();
                        c6630oe1F.k(listG);
                    }
                }
                C2203Ve1 c2203Ve1E = C2203Ve1.o.e(context2);
                this.T = context2;
                this.S = 1;
                Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0644Ge1(c2203Ve1E, null), this);
                if (objH != obj2) {
                    objH = UG2.a;
                }
                if (objH == obj2) {
                    return obj2;
                }
                context = context2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.T;
                Gg3.i(obj);
            }
            C9169y70.h.E(context).a();
            C7398rW2 c7398rW2L = C7398rW2.X.l(context);
            synchronized (c7398rW2L.R) {
                try {
                    AbstractC3946ed0.h((File) c7398rW2L.P);
                } catch (Throwable unused) {
                }
            }
            C5746lL1 c5746lL1J = C5746lL1.f.j(context);
            synchronized (c5746lL1J.c) {
                ((LinkedHashMap) c5746lL1J.c()).clear();
            }
            AbstractC5030if3.f(c5746lL1J.e, null, 0, new C4944iL1(c5746lL1J, null), 3);
        } catch (Throwable unused2) {
        }
        return UG2.a;
    }
}
