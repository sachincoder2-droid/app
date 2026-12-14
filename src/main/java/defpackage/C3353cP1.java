package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: cP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3353cP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3353cP1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3353cP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3353cP1 c3353cP1 = new C3353cP1(interfaceC4174fU, this.W, this.X, this.Y, this.V);
        c3353cP1.U = obj;
        return c3353cP1;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        Object nu1;
        Object nu2;
        boolean z;
        Object nu3;
        XU xu = XU.O;
        int i = this.T;
        Context context = this.V;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.U;
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            try {
                WM0 wm0V = WM0.w.v(context);
                this.U = wu;
                this.S = interfaceC6123mk2;
                this.T = 1;
                obj = wm0V.b.j(this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC6123mk1 = interfaceC6123mk2;
            } catch (Throwable th) {
                th = th;
                interfaceC6123mk1 = interfaceC6123mk2;
                nu1 = new NU1(th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            try {
                Gg3.i(obj);
            } catch (Throwable th2) {
                th = th2;
                nu1 = new NU1(th);
            }
        }
        nu1 = Boolean.valueOf(!AbstractC8011tn2.o((CharSequence) obj));
        Boolean bool = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = bool;
        }
        interfaceC6123mk1.setValue((Boolean) nu1);
        try {
            nu2 = Boolean.valueOf(C5124j2.f.l(context).i());
        } catch (Throwable th3) {
            nu2 = new NU1(th3);
        }
        Object obj2 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        this.X.setValue((Boolean) nu2);
        if (C5303jh.b.m(context).a.getBoolean("fingerprint", false) && AbstractC3553d83.c(context) == EnumC0431Ed0.O) {
            try {
                nu3 = Boolean.valueOf(AbstractC3553d83.g() != null);
            } catch (Throwable th4) {
                nu3 = new NU1(th4);
            }
            Object obj3 = Boolean.FALSE;
            if (nu3 instanceof NU1) {
                nu3 = obj3;
            }
            z = ((Boolean) nu3).booleanValue();
        }
        this.Y.setValue(Boolean.valueOf(z));
        return UG2.a;
    }
}
