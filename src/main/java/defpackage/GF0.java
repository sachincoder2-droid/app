package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class GF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public C5989mF0 T;
    public CG2 U;
    public int V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GF0(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = context;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
        this.a0 = interfaceC6123mk4;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
        this.d0 = interfaceC6123mk7;
        this.e0 = interfaceC6123mk8;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((GF0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new GF0(this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        String str;
        String str2;
        C5989mF0 c5989mF0;
        CG2 cg2;
        CG2 cg3;
        C5453kF0 c5453kF0A;
        XU xu = XU.O;
        int i2 = this.V;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                i = this.S;
                Gg3.i(obj);
            } else {
                if (i2 == 2) {
                    Gg3.i(obj);
                    str2 = (String) obj;
                    if (!AbstractC8011tn2.o(str2)) {
                        this.c0.setValue(Boolean.TRUE);
                        c5989mF0 = C5989mF0.a;
                        cg2 = new CG2(this.W);
                        this.T = c5989mF0;
                        this.U = cg2;
                        this.V = 3;
                        obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0954Je(str2, null), this);
                        if (obj == xu) {
                            return xu;
                        }
                        cg3 = cg2;
                    }
                    return ug2;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cg3 = this.U;
                c5989mF0 = this.T;
                Gg3.i(obj);
            }
            c5989mF0.getClass();
            c5453kF0A = C5989mF0.a(cg3, (InterfaceC0850Ie) obj);
            this.c0.setValue(Boolean.FALSE);
            this.d0.setValue(c5453kF0A);
            C3639dU c3639dU = AbstractC1698Qi0.a;
            AbstractC1698Qi0.b(this.W, "KEYGUIDE saved-key check outcome=" + c5453kF0A.a.O + " from=" + ((String) this.X.getValue()));
            if (c5453kF0A.a == EnumC5721lF0.OK) {
                C3639dU c3639dU2 = AbstractC7065qG0.a;
                if (AbstractC7065qG0.f >= 2) {
                    this.e0.setValue(Boolean.TRUE);
                } else {
                    AbstractC7065qG0.e = null;
                    this.b0.setValue(Boolean.TRUE);
                }
            }
            return ug2;
        }
        Gg3.i(obj);
        i = ((String) this.X.getValue()).length() == 0 ? 1 : 0;
        if (i != 0) {
            InterfaceC6123mk1 interfaceC6123mk1 = this.X;
            C3639dU c3639dU3 = AbstractC7065qG0.a;
            String str3 = AbstractC7065qG0.d;
            if (str3 == null) {
                str3 = "settings";
            }
            AbstractC7065qG0.d = null;
            interfaceC6123mk1.setValue(str3);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        FF0 ff0 = new FF0(this.W, null);
        this.S = i;
        this.V = 1;
        obj = AbstractC5030if3.h(executorC8203uX, ff0, this);
        if (obj == xu) {
            return xu;
        }
        EnumC8132uF0 enumC8132uF0 = (EnumC8132uF0) obj;
        this.Y.setValue(enumC8132uF0);
        this.Z.setValue(Boolean.TRUE);
        if (i != 0) {
            C3639dU c3639dU4 = AbstractC1698Qi0.a;
            Context context = this.W;
            String str4 = (String) this.X.getValue();
            if (enumC8132uF0 == null || (str = enumC8132uF0.O) == null) {
                str = "none";
            }
            AbstractC1698Qi0.b(context, "KEYGUIDE opened from=" + str4 + " reason=" + str);
        }
        if (!((Boolean) this.a0.getValue()).booleanValue() && !((Boolean) this.b0.getValue()).booleanValue() && (enumC8132uF0 == EnumC8132uF0.REJECTED || enumC8132uF0 == EnumC8132uF0.DENIED)) {
            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
            EF0 ef0 = new EF0(this.W, null);
            this.V = 2;
            obj = AbstractC5030if3.h(executorC8203uX2, ef0, this);
            if (obj == xu) {
                return xu;
            }
            str2 = (String) obj;
            if (!AbstractC8011tn2.o(str2)) {
                this.c0.setValue(Boolean.TRUE);
                c5989mF0 = C5989mF0.a;
                cg2 = new CG2(this.W);
                this.T = c5989mF0;
                this.U = cg2;
                this.V = 3;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0954Je(str2, null), this);
                if (obj == xu) {
                    return xu;
                }
                cg3 = cg2;
                c5989mF0.getClass();
                c5453kF0A = C5989mF0.a(cg3, (InterfaceC0850Ie) obj);
                this.c0.setValue(Boolean.FALSE);
                this.d0.setValue(c5453kF0A);
                C3639dU c3639dU5 = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(this.W, "KEYGUIDE saved-key check outcome=" + c5453kF0A.a.O + " from=" + ((String) this.X.getValue()));
                if (c5453kF0A.a == EnumC5721lF0.OK) {
                    C3639dU c3639dU6 = AbstractC7065qG0.a;
                    if (AbstractC7065qG0.f >= 2) {
                        this.e0.setValue(Boolean.TRUE);
                    } else {
                        AbstractC7065qG0.e = null;
                        this.b0.setValue(Boolean.TRUE);
                    }
                }
            }
        }
        return ug2;
    }
}
