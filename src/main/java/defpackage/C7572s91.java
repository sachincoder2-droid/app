package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: s91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7572s91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ C4045f00 U;
    public final /* synthetic */ C3166bh2 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7572s91(C0853Ie2 c0853Ie2, C4045f00 c4045f00, C3166bh2 c3166bh2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = c4045f00;
        this.V = c3166bh2;
        this.W = context;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7572s91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7572s91(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC9305yd2 interfaceC9305yd2;
        C1630Pr0 c1630Pr0;
        XU xu = XU.O;
        int i = this.S;
        C3166bh2 c3166bh2 = this.V;
        C4045f00 c4045f00 = this.U;
        try {
            try {
                if (i == 0) {
                    Gg3.i(obj);
                    C0853Ie2 c0853Ie2 = this.T;
                    this.S = 1;
                    C7057qE0 c7057qE0 = C0853Ie2.I;
                    c0853Ie2.getClass();
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1368Nd2(c4045f00, c0853Ie2, null, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                interfaceC9305yd2 = (InterfaceC9305yd2) obj;
                c1630Pr0 = c4045f00.a;
            } catch (Exception unused) {
                interfaceC9305yd2 = C8769wd2.a;
                c1630Pr0 = c4045f00.a;
            }
            c3166bh2.remove(c1630Pr0.a);
            boolean z = interfaceC9305yd2 instanceof C7697sd2;
            Context context = this.W;
            if (z) {
                AbstractC6190n03.m(context, this.X, (C7697sd2) interfaceC9305yd2);
            } else if (AbstractC2894ag3.b(interfaceC9305yd2, C7965td2.a)) {
                this.Y.setValue(null);
                this.Z.setValue(c4045f00);
            } else {
                String strA = AbstractC3424cf3.a(interfaceC9305yd2);
                if (strA == null) {
                    strA = "";
                }
                AbstractC6190n03.h(context, strA);
            }
            return UG2.a;
        } catch (Throwable th) {
            c3166bh2.remove(c4045f00.a.a);
            throw th;
        }
    }
}
