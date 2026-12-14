package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8617w4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8617w4(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8617w4) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8617w4(interfaceC4174fU, this.V, this.U);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        Context context = this.U;
        if (i != 0) {
            if (i == 1) {
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
            } else if (i == 2) {
                Gg3.i(obj);
                C3456cn c3456cn = C3456cn.a;
                this.S = interfaceC6123mk2;
                this.T = 3;
                obj = c3456cn.a(context, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk2 = this.S;
                Gg3.i(obj);
            }
            interfaceC6123mk2.setValue((List) obj);
            return UG2.a;
        }
        Gg3.i(obj);
        C3456cn c3456cn2 = C3456cn.a;
        this.S = interfaceC6123mk2;
        this.T = 1;
        obj = c3456cn2.a(context, this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        interfaceC6123mk1.setValue((List) obj);
        C3456cn c3456cn3 = C3456cn.a;
        this.S = null;
        this.T = 2;
        if (AbstractC5030if3.h(AbstractC5651l00.b, new C3189bn(context, null), this) == xu) {
            return xu;
        }
        C3456cn c3456cn4 = C3456cn.a;
        this.S = interfaceC6123mk2;
        this.T = 3;
        obj = c3456cn4.a(context, this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk2.setValue((List) obj);
        return UG2.a;
    }
}
