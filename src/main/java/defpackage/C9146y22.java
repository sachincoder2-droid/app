package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: y22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9146y22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public FC0 S;
    public TR T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ S72 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9146y22(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72, Context context) {
        super(2, interfaceC4174fU);
        this.W = context;
        this.X = s72;
        this.Y = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9146y22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9146y22 c9146y22 = new C9146y22(interfaceC4174fU, this.Y, this.X, this.W);
        c9146y22.V = obj;
        return c9146y22;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        FC0 fc0;
        InterfaceC6123mk1 interfaceC6123mk1;
        TR tr;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.W;
                S72 s72 = this.X;
                InterfaceC6123mk1 interfaceC6123mk2 = this.Y;
                TR trQ = TR.f.q(context);
                fc0 = FC0.Q;
                this.V = interfaceC6123mk2;
                this.S = fc0;
                this.T = trQ;
                this.U = 1;
                Object objJ = s72.j(this);
                if (objJ == xu) {
                    return xu;
                }
                interfaceC6123mk1 = interfaceC6123mk2;
                tr = trQ;
                obj = objJ;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TR tr2 = this.T;
                FC0 fc1 = this.S;
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.V;
                Gg3.i(obj);
                fc0 = fc1;
                tr = tr2;
                interfaceC6123mk1 = interfaceC6123mk3;
            }
            nu1 = tr.d(fc0, (String) obj, true, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), "opt_in");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return Boolean.valueOf(!(nu1 instanceof NU1));
    }
}
