package defpackage;

/* JADX INFO: renamed from: ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4223ff extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ AbstractC4380gE1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ AbstractC4380gE1 R;
    public final /* synthetic */ InterfaceC6916pi S;
    public final /* synthetic */ long T;
    public final /* synthetic */ AbstractC4380gE1 U;
    public final /* synthetic */ InterfaceC3145bd1 V;
    public final /* synthetic */ InterfaceC7451ri W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4223ff(AbstractC4380gE1 abstractC4380gE1, int i, AbstractC4380gE1 abstractC4380gE2, InterfaceC6916pi interfaceC6916pi, long j, AbstractC4380gE1 abstractC4380gE3, InterfaceC3145bd1 interfaceC3145bd1, InterfaceC7451ri interfaceC7451ri, int i2, int i3) {
        super(1);
        this.P = abstractC4380gE1;
        this.Q = i;
        this.R = abstractC4380gE2;
        this.S = interfaceC6916pi;
        this.T = j;
        this.U = abstractC4380gE3;
        this.V = interfaceC3145bd1;
        this.W = interfaceC7451ri;
        this.X = i2;
        this.Y = i3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int iMax;
        int i;
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        AbstractC4380gE1 abstractC4380gE1 = this.P;
        int i2 = abstractC4380gE1.P;
        int i3 = this.Q;
        int iMax2 = 0;
        AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, 0, (i3 - i2) / 2);
        C6648oi c6648oi = AbstractC8255ui.e;
        InterfaceC6916pi interfaceC6916pi = this.S;
        boolean zB = AbstractC2894ag3.b(interfaceC6916pi, c6648oi);
        AbstractC4380gE1 abstractC4380gE2 = this.R;
        AbstractC4380gE1 abstractC4380gE3 = this.U;
        long j = this.T;
        if (zB) {
            int i4 = C5772lS.i(j);
            int i5 = abstractC4380gE2.O;
            iMax = (i4 - i5) / 2;
            int i6 = abstractC4380gE1.O;
            if (iMax < i6) {
                i = i6 - iMax;
            } else if (i5 + iMax > C5772lS.i(j) - abstractC4380gE3.O) {
                i = (C5772lS.i(j) - abstractC4380gE3.O) - (abstractC4380gE2.O + iMax);
            }
            iMax += i;
        } else if (AbstractC2894ag3.b(interfaceC6916pi, AbstractC8255ui.b)) {
            iMax = (C5772lS.i(j) - abstractC4380gE2.O) - abstractC4380gE3.O;
        } else {
            iMax = Math.max(this.V.V(Cif.b), abstractC4380gE1.O);
        }
        InterfaceC7451ri interfaceC7451ri = this.W;
        if (AbstractC2894ag3.b(interfaceC7451ri, c6648oi)) {
            iMax2 = (i3 - abstractC4380gE2.P) / 2;
        } else if (AbstractC2894ag3.b(interfaceC7451ri, AbstractC8255ui.d)) {
            int i7 = this.X;
            if (i7 == 0) {
                iMax2 = i3 - abstractC4380gE2.P;
            } else {
                int i8 = abstractC4380gE2.P;
                int iH = i7 - (i8 - this.Y);
                int i9 = i8 + iH;
                if (i9 > C5772lS.h(j)) {
                    iH -= i9 - C5772lS.h(j);
                }
                iMax2 = (i3 - abstractC4380gE2.P) - Math.max(0, iH);
            }
        }
        AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE2, iMax, iMax2);
        AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE3, C5772lS.i(j) - abstractC4380gE3.O, (i3 - abstractC4380gE3.P) / 2);
        return UG2.a;
    }
}
