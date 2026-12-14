package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5119j1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5119j1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5119j1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5119j1(interfaceC4174fU, this.V, this.W, this.X, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        EnumC4043f enumC4043f;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C3775e c3775e = C3775e.a;
            Context context = this.U;
            EnumC6721p enumC6721pL = C3775e.l(context);
            InterfaceC6123mk1 interfaceC6123mk3 = this.V;
            interfaceC6123mk3.setValue(enumC6721pL);
            this.W.setValue(Boolean.valueOf(context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0));
            EnumC6721p enumC6721p = (EnumC6721p) interfaceC6123mk3.getValue();
            EnumC6721p enumC6721p2 = EnumC6721p.Q;
            enumC4043f = null;
            interfaceC6123mk1 = this.X;
            if (enumC6721p == enumC6721p2) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C4853i1 c4853i1 = new C4853i1(context, null);
                this.S = interfaceC6123mk1;
                this.T = 1;
                obj = AbstractC5030if3.h(executorC8203uX, c4853i1, this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC6123mk2 = interfaceC6123mk1;
            }
            interfaceC6123mk1.setValue(enumC4043f);
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC6123mk2 = this.S;
        Gg3.i(obj);
        enumC4043f = (EnumC4043f) obj;
        interfaceC6123mk1 = interfaceC6123mk2;
        interfaceC6123mk1.setValue(enumC4043f);
        return UG2.a;
    }
}
