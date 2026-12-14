package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Y4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public C3809e62 T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y4(Context context, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC0139Bi0;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y4) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y4(this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3809e62 c3809e62;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objD;
        Object objA;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object objA2;
        InterfaceC6123mk1 interfaceC6123mk3;
        XU xu = XU.O;
        int i = this.U;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.W;
        InterfaceC6123mk1 interfaceC6123mk4 = this.Y;
        Context context = this.V;
        if (i != 0) {
            if (i == 1) {
                c3809e62 = this.T;
                InterfaceC6123mk1 interfaceC6123mk5 = this.S;
                Gg3.i(obj);
                interfaceC6123mk1 = interfaceC6123mk5;
                objD = obj;
            } else if (i == 2) {
                InterfaceC6123mk1 interfaceC6123mk6 = this.S;
                Gg3.i(obj);
                objA = obj;
                interfaceC6123mk2 = interfaceC6123mk6;
                interfaceC6123mk2.setValue((List) objA);
                interfaceC0139Bi0.k((List) interfaceC6123mk4.getValue());
                C3456cn c3456cn = C3456cn.a;
                this.S = null;
                this.U = 3;
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C3189bn(context, null), this) == xu) {
                    return xu;
                }
                C3456cn c3456cn2 = C3456cn.a;
                this.S = interfaceC6123mk4;
                this.U = 4;
                objA2 = c3456cn2.a(context, this);
                if (objA2 == xu) {
                    return xu;
                }
                interfaceC6123mk3 = interfaceC6123mk4;
            } else if (i == 3) {
                Gg3.i(obj);
                C3456cn c3456cn3 = C3456cn.a;
                this.S = interfaceC6123mk4;
                this.U = 4;
                objA2 = c3456cn3.a(context, this);
                if (objA2 == xu) {
                    return xu;
                }
                interfaceC6123mk3 = interfaceC6123mk4;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk3 = this.S;
                Gg3.i(obj);
                objA2 = obj;
            }
            interfaceC6123mk3.setValue((List) objA2);
            interfaceC0139Bi0.k((List) interfaceC6123mk4.getValue());
            return UG2.a;
        }
        Gg3.i(obj);
        c3809e62 = S72.g;
        S72 s72D = c3809e62.d(context);
        interfaceC6123mk1 = this.X;
        this.S = interfaceC6123mk1;
        this.T = c3809e62;
        this.U = 1;
        objD = AbstractC7301r83.d(s72D.f, this);
        if (objD == xu) {
            return xu;
        }
        C4205fb1 c4205fb1 = (C4205fb1) objD;
        c3809e62.getClass();
        interfaceC6123mk1.setValue(Boolean.valueOf((c4205fb1.q || c4205fb1.p > 0) && c4205fb1.r > 0));
        C3456cn c3456cn4 = C3456cn.a;
        this.S = interfaceC6123mk4;
        this.T = null;
        this.U = 2;
        objA = c3456cn4.a(context, this);
        if (objA == xu) {
            return xu;
        }
        interfaceC6123mk2 = interfaceC6123mk4;
        interfaceC6123mk2.setValue((List) objA);
        interfaceC0139Bi0.k((List) interfaceC6123mk4.getValue());
        C3456cn c3456cn5 = C3456cn.a;
        this.S = null;
        this.U = 3;
        if (AbstractC5030if3.h(AbstractC5651l00.b, new C3189bn(context, null), this) == xu) {
            return xu;
        }
        C3456cn c3456cn6 = C3456cn.a;
        this.S = interfaceC6123mk4;
        this.U = 4;
        objA2 = c3456cn6.a(context, this);
        if (objA2 == xu) {
            return xu;
        }
        interfaceC6123mk3 = interfaceC6123mk4;
        interfaceC6123mk3.setValue((List) objA2);
        interfaceC0139Bi0.k((List) interfaceC6123mk4.getValue());
        return UG2.a;
    }
}
