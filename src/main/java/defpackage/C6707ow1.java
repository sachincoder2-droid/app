package defpackage;

import androidx.compose.foundation.layout.a;

/* JADX INFO: renamed from: ow1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6707ow1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ AbstractC4380gE1 R;
    public final /* synthetic */ AbstractC4380gE1 S;
    public final /* synthetic */ AbstractC4380gE1 T;
    public final /* synthetic */ AbstractC4380gE1 U;
    public final /* synthetic */ AbstractC4380gE1 V;
    public final /* synthetic */ AbstractC4380gE1 W;
    public final /* synthetic */ AbstractC4380gE1 X;
    public final /* synthetic */ AbstractC4380gE1 Y;
    public final /* synthetic */ AbstractC4380gE1 Z;
    public final /* synthetic */ C6975pw1 a0;
    public final /* synthetic */ InterfaceC3145bd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6707ow1(int i, int i2, AbstractC4380gE1 abstractC4380gE1, AbstractC4380gE1 abstractC4380gE2, AbstractC4380gE1 abstractC4380gE3, AbstractC4380gE1 abstractC4380gE4, AbstractC4380gE1 abstractC4380gE5, AbstractC4380gE1 abstractC4380gE6, AbstractC4380gE1 abstractC4380gE7, AbstractC4380gE1 abstractC4380gE8, AbstractC4380gE1 abstractC4380gE9, C6975pw1 c6975pw1, InterfaceC3145bd1 interfaceC3145bd1) {
        super(1);
        this.P = i;
        this.Q = i2;
        this.R = abstractC4380gE1;
        this.S = abstractC4380gE2;
        this.T = abstractC4380gE3;
        this.U = abstractC4380gE4;
        this.V = abstractC4380gE5;
        this.W = abstractC4380gE6;
        this.X = abstractC4380gE7;
        this.Y = abstractC4380gE8;
        this.Z = abstractC4380gE9;
        this.a0 = c6975pw1;
        this.b0 = interfaceC3145bd1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int iRound;
        float f;
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        C6975pw1 c6975pw1 = this.a0;
        float f2 = c6975pw1.c;
        InterfaceC3145bd1 interfaceC3145bd1 = this.b0;
        float fA = interfaceC3145bd1.a();
        EnumC8144uI0 layoutDirection = interfaceC3145bd1.getLayoutDirection();
        float f3 = AbstractC6439nw1.a;
        AbstractC4112fE1.e(abstractC4112fE1, this.Y, 0L);
        AbstractC4380gE1 abstractC4380gE1 = this.Z;
        int iE = this.P - AbstractC2184Uz2.e(abstractC4380gE1);
        InterfaceC1967Sx1 interfaceC1967Sx1 = c6975pw1.d;
        int iL = AbstractC7404rY0.l(interfaceC1967Sx1.d() * fA);
        int iL2 = AbstractC7404rY0.l(a.g(interfaceC1967Sx1, layoutDirection) * fA);
        float f4 = AbstractC2184Uz2.c * fA;
        AbstractC4380gE1 abstractC4380gE2 = this.R;
        if (abstractC4380gE2 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE2, 0, Math.round((1 + 0.0f) * ((iE - abstractC4380gE2.P) / 2.0f)));
        }
        boolean z = c6975pw1.b;
        AbstractC4380gE1 abstractC4380gE3 = this.W;
        if (abstractC4380gE3 != null) {
            if (z) {
                iRound = Math.round((1 + 0.0f) * ((iE - abstractC4380gE3.P) / 2.0f));
            } else {
                iRound = iL;
            }
            int iK = ZF2.k(f2, iRound, -(abstractC4380gE3.P / 2));
            if (abstractC4380gE2 == null) {
                f = 0.0f;
            } else {
                f = (1 - f2) * (AbstractC2184Uz2.f(abstractC4380gE2) - f4);
            }
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE3, AbstractC7404rY0.l(f) + iL2, iK);
        }
        AbstractC4380gE1 abstractC4380gE4 = this.T;
        if (abstractC4380gE4 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE4, AbstractC2184Uz2.f(abstractC4380gE2), AbstractC6439nw1.e(z, iE, iL, abstractC4380gE3, abstractC4380gE4));
        }
        int iF = AbstractC2184Uz2.f(abstractC4380gE4) + AbstractC2184Uz2.f(abstractC4380gE2);
        AbstractC4380gE1 abstractC4380gE5 = this.V;
        AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE5, iF, AbstractC6439nw1.e(z, iE, iL, abstractC4380gE3, abstractC4380gE5));
        AbstractC4380gE1 abstractC4380gE6 = this.X;
        if (abstractC4380gE6 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE6, iF, AbstractC6439nw1.e(z, iE, iL, abstractC4380gE3, abstractC4380gE6));
        }
        int i = this.Q;
        AbstractC4380gE1 abstractC4380gE7 = this.S;
        AbstractC4380gE1 abstractC4380gE8 = this.U;
        if (abstractC4380gE8 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE8, (i - AbstractC2184Uz2.f(abstractC4380gE7)) - abstractC4380gE8.O, AbstractC6439nw1.e(z, iE, iL, abstractC4380gE3, abstractC4380gE8));
        }
        if (abstractC4380gE7 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE7, i - abstractC4380gE7.O, Math.round((1 + 0.0f) * ((iE - abstractC4380gE7.P) / 2.0f)));
        }
        if (abstractC4380gE1 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, 0, iE);
        }
        return UG2.a;
    }
}
