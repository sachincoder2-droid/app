package defpackage;

/* JADX INFO: renamed from: hf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4760hf0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int[] P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ AbstractC4380gE1[] T;
    public final /* synthetic */ C5027if0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ InterfaceC3145bd1 W;
    public final /* synthetic */ int[] X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4760hf0(int[] iArr, int i, int i2, int i3, AbstractC4380gE1[] abstractC4380gE1Arr, C5027if0 c5027if0, int i4, InterfaceC3145bd1 interfaceC3145bd1, int[] iArr2) {
        super(1);
        this.P = iArr;
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = abstractC4380gE1Arr;
        this.U = c5027if0;
        this.V = i4;
        this.W = interfaceC3145bd1;
        this.X = iArr2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        AbstractC6726p03 abstractC6726p03;
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        int[] iArr = this.P;
        int i = iArr != null ? iArr[this.Q] : 0;
        int i2 = this.R;
        for (int i3 = i2; i3 < this.S; i3++) {
            AbstractC4380gE1 abstractC4380gE1 = this.T[i3];
            Object objI = abstractC4380gE1.i();
            ZW1 zw1 = objI instanceof ZW1 ? (ZW1) objI : null;
            this.W.getLayoutDirection();
            C5027if0 c5027if0 = this.U;
            if (zw1 != null) {
                c5027if0.getClass();
                abstractC6726p03 = zw1.c;
                if (abstractC6726p03 == null) {
                    abstractC6726p03 = c5027if0.d;
                }
            } else {
                abstractC6726p03 = c5027if0.d;
            }
            int iA = abstractC6726p03.a(this.V - abstractC4380gE1.k0(), EnumC8144uI0.O) + i;
            c5027if0.getClass();
            AbstractC4112fE1.d(abstractC4112fE1, abstractC4380gE1, this.X[i3 - i2], iA);
        }
        return UG2.a;
    }
}
