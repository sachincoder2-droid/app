package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D3 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;
    public final /* synthetic */ InterfaceC6123mk1 i0;
    public final /* synthetic */ InterfaceC6123mk1 j0;
    public final /* synthetic */ InterfaceC6123mk1 k0;
    public final /* synthetic */ InterfaceC6123mk1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D3(S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, InterfaceC6123mk1 interfaceC6123mk13, InterfaceC6123mk1 interfaceC6123mk14, InterfaceC6123mk1 interfaceC6123mk15, InterfaceC6123mk1 interfaceC6123mk16, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
        this.b0 = interfaceC6123mk6;
        this.c0 = interfaceC6123mk7;
        this.d0 = interfaceC6123mk8;
        this.e0 = interfaceC6123mk9;
        this.f0 = interfaceC6123mk10;
        this.g0 = interfaceC6123mk11;
        this.h0 = interfaceC6123mk12;
        this.i0 = interfaceC6123mk13;
        this.j0 = interfaceC6123mk14;
        this.k0 = interfaceC6123mk15;
        this.l0 = interfaceC6123mk16;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((D3) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new D3(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        EnumC1543Ov1 enumC1543Ov1;
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
            }
            interfaceC6123mk1.setValue((List) obj);
            this.l0.setValue(Boolean.TRUE);
            return UG2.a;
        }
        Gg3.i(obj);
        this.T = 1;
        obj = AbstractC7301r83.d(this.U.f, this);
        if (obj == xu) {
            return xu;
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.W.setValue(X93.c(c4205fb1.L));
        EnumC1543Ov1[] enumC1543Ov1ArrValues = EnumC1543Ov1.values();
        int length = enumC1543Ov1ArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                enumC1543Ov1 = null;
                break;
            }
            enumC1543Ov1 = enumC1543Ov1ArrValues[i2];
            if (AbstractC2894ag3.b(enumC1543Ov1.O, c4205fb1.M)) {
                break;
            }
            i2++;
        }
        if (enumC1543Ov1 == null) {
            enumC1543Ov1 = EnumC1543Ov1.T;
        }
        this.X.setValue(enumC1543Ov1);
        this.Y.setValue(Re3.g(c4205fb1.O, c4205fb1.P, new Integer(c4205fb1.Q), Boolean.valueOf(c4205fb1.R)));
        this.Z.setValue(Integer.valueOf(c4205fb1.N));
        this.a0.setValue(Integer.valueOf(c4205fb1.S));
        this.b0.setValue(Boolean.valueOf(c4205fb1.T));
        this.c0.setValue(Boolean.valueOf(c4205fb1.W));
        this.d0.setValue(Boolean.valueOf(c4205fb1.K));
        this.e0.setValue(c4205fb1.V);
        this.f0.setValue(Boolean.valueOf(c4205fb1.X));
        this.g0.setValue(Boolean.valueOf(c4205fb1.Y));
        this.h0.setValue(c4205fb1.U);
        String str = c4205fb1.n;
        if (AbstractC8011tn2.o(str)) {
            str = "maya";
        }
        this.i0.setValue(str);
        S72.g.getClass();
        this.j0.setValue(Boolean.valueOf((c4205fb1.q || c4205fb1.p > 0) && c4205fb1.r > 0));
        C3456cn c3456cn = C3456cn.a;
        InterfaceC6123mk1 interfaceC6123mk2 = this.k0;
        this.S = interfaceC6123mk2;
        this.T = 2;
        obj = c3456cn.a(this.V, this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        interfaceC6123mk1.setValue((List) obj);
        this.l0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
