package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: hX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4725hX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2628Zg2 U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ C2628Zg2 X;
    public final /* synthetic */ C2628Zg2 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4725hX2(C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, Context context, C2628Zg2 c2628Zg4, C2628Zg2 c2628Zg5, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2628Zg2;
        this.V = c2628Zg3;
        this.W = context;
        this.X = c2628Zg4;
        this.Y = c2628Zg5;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = interfaceC6123mk4;
        this.d0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4725hX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4725hX2 c4725hX2 = new C4725hX2(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
        c4725hX2.T = obj;
        return c4725hX2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C7866tF2 c7866tF2;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.W;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c7866tF2 = (C7866tF2) obj;
            if (c7866tF2 != null) {
                C2628Zg2 c2628Zg2 = this.U;
                c2628Zg2.clear();
                c2628Zg2.addAll((Collection) c7866tF2.O);
                C2628Zg2 c2628Zg3 = this.V;
                c2628Zg3.clear();
                c2628Zg3.addAll((Collection) c7866tF2.P);
                this.c0.setValue(Integer.valueOf(((Number) c7866tF2.Q).intValue()));
            }
            this.d0.setValue(Boolean.TRUE);
            return UG2.a;
        }
        Gg3.i(obj);
        WU wu = (WU) this.T;
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C4457gX2 c4457gX2 = new C4457gX2(context, null);
        this.T = wu;
        this.S = 1;
        obj = AbstractC5030if3.h(executorC8203uX, c4457gX2, this);
        if (obj == xu) {
            return xu;
        }
        List list = (List) obj;
        if (list != null) {
            this.Z.setValue((BL1) list.get(0));
            C2628Zg2 c2628Zg4 = this.X;
            c2628Zg4.clear();
            c2628Zg4.addAll((List) list.get(1));
            C2628Zg2 c2628Zg5 = this.Y;
            c2628Zg5.clear();
            c2628Zg5.addAll((List) list.get(2));
            this.a0.setValue((Boolean) list.get(3));
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C3921eX2 c3921eX2 = new C3921eX2(null, this.b0, context);
        this.T = null;
        this.S = 2;
        obj = AbstractC5030if3.h(executorC8203uX2, c3921eX2, this);
        if (obj == xu) {
            return xu;
        }
        c7866tF2 = (C7866tF2) obj;
        if (c7866tF2 != null) {
            C2628Zg2 c2628Zg6 = this.U;
            c2628Zg6.clear();
            c2628Zg6.addAll((Collection) c7866tF2.O);
            C2628Zg2 c2628Zg7 = this.V;
            c2628Zg7.clear();
            c2628Zg7.addAll((Collection) c7866tF2.P);
            this.c0.setValue(Integer.valueOf(((Number) c7866tF2.Q).intValue()));
        }
        this.d0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
