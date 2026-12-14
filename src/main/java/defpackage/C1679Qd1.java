package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Qd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1679Qd1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1679Qd1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, Context context) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = context;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1679Qd1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Y;
        return new C1679Qd1(interfaceC4174fU, this.T, this.U, this.W, interfaceC6123mk1, interfaceC6123mk2, this.V);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zBooleanValue;
        boolean z;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        InterfaceC6123mk1 interfaceC6123mk2 = this.T;
        if (i != 0) {
            if (i == 1 || i == 2) {
                Gg3.i(obj);
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            interfaceC6123mk1.setValue(null);
            Boolean bool = Boolean.FALSE;
            interfaceC6123mk2.setValue(bool);
            InterfaceC6123mk1 interfaceC6123mk3 = this.W;
            if (!zBooleanValue || ((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            this.X.setValue(Boolean.valueOf(z));
            interfaceC6123mk3.setValue(bool);
            InterfaceC6123mk1 interfaceC6123mk4 = this.Y;
            interfaceC6123mk4.setValue(Integer.valueOf(((Number) interfaceC6123mk4.getValue()).intValue() + 1));
            return ug2;
        }
        Gg3.i(obj);
        if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            return ug2;
        }
        this.S = 1;
        if (R03.b(300L, this) == xu) {
            return xu;
        }
        do {
            C1887Sd1 c1887Sd1 = C1887Sd1.o;
            if (!c1887Sd1.i.get()) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1575Pd1 c1575Pd1 = new C1575Pd1(this.V, null);
                this.S = 3;
                obj = AbstractC5030if3.h(executorC8203uX, c1575Pd1, this);
                if (obj == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
                interfaceC6123mk1.setValue(null);
                Boolean bool2 = Boolean.FALSE;
                interfaceC6123mk2.setValue(bool2);
                InterfaceC6123mk1 interfaceC6123mk5 = this.W;
                if (zBooleanValue) {
                    z = false;
                } else {
                    z = false;
                }
                this.X.setValue(Boolean.valueOf(z));
                interfaceC6123mk5.setValue(bool2);
                InterfaceC6123mk1 interfaceC6123mk6 = this.Y;
                interfaceC6123mk6.setValue(Integer.valueOf(((Number) interfaceC6123mk6.getValue()).intValue() + 1));
                return ug2;
            }
            interfaceC6123mk1.setValue(c1887Sd1.h());
            this.S = 2;
        } while (R03.b(500L, this) != xu);
        return xu;
    }
}
