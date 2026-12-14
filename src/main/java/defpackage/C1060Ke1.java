package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ke1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1060Ke1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public List S;
    public InterfaceC0659Gi0 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C2203Ve1 W;
    public final /* synthetic */ List X;
    public final /* synthetic */ InterfaceC0659Gi0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060Ke1(C2203Ve1 c2203Ve1, ArrayList arrayList, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c2203Ve1;
        this.X = arrayList;
        this.Y = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1060Ke1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1060Ke1 c1060Ke1 = new C1060Ke1(this.W, (ArrayList) this.X, this.Y, interfaceC4174fU);
        c1060Ke1.V = obj;
        return c1060Ke1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Throwable thA;
        C2203Ve1 c2203Ve1;
        InterfaceC0659Gi0 interfaceC0659Gi0;
        List list;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    interfaceC0659Gi0 = this.T;
                    list = this.S;
                    c2203Ve1 = (C2203Ve1) this.V;
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                nu1 = new Integer(((Number) obj).intValue());
                thA = OU1.a(nu1);
                if (thA != null) {
                    thA.getMessage();
                }
                return UG2.a;
            }
            Gg3.i(obj);
            c2203Ve1 = this.W;
            List list2 = this.X;
            interfaceC0659Gi0 = this.Y;
            WM0 wm0V = WM0.w.v(c2203Ve1.a);
            this.V = c2203Ve1;
            this.S = list2;
            this.T = interfaceC0659Gi0;
            this.U = 1;
            if (wm0V.n(this) == xu) {
                return xu;
            }
            list = list2;
            this.V = null;
            this.S = null;
            this.T = null;
            this.U = 2;
            c2203Ve1.getClass();
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0956Je1(c2203Ve1, list, interfaceC0659Gi0, null), this);
            if (obj == xu) {
                return xu;
            }
            nu1 = new Integer(((Number) obj).intValue());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        thA = OU1.a(nu1);
        if (thA != null) {
            thA.getMessage();
        }
        return UG2.a;
    }
}
