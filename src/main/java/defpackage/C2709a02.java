package defpackage;

/* JADX INFO: renamed from: a02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2709a02 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ C3773dz1 V;
    public final /* synthetic */ C2628Zg2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2709a02(InterfaceC6123mk1 interfaceC6123mk1, C3773dz1 c3773dz1, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk2, C2209Vg c2209Vg, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = c3773dz1;
        this.W = c2628Zg2;
        this.X = interfaceC6123mk2;
        this.Y = c2209Vg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2709a02) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2709a02 c2709a02 = new C2709a02(this.U, this.V, this.W, this.X, (C2209Vg) this.Y, interfaceC4174fU);
        c2709a02.T = obj;
        return c2709a02;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i = 22;
        XU xu = XU.O;
        int i2 = this.S;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C5911ly1 c5911ly1 = new C5911ly1(new Float((int) (c3738dq2.k0 >> 32)), new Float((int) (c3738dq2.k0 & 4294967295L)));
            InterfaceC6123mk1 interfaceC6123mk1 = this.U;
            interfaceC6123mk1.setValue(c5911ly1);
            C3773dz1 c3773dz1 = this.V;
            C2628Zg2 c2628Zg2 = this.W;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            C5670l4 c5670l4 = new C5670l4((Object) c3773dz1, (Object) c2628Zg2, interfaceC6123mk1, interfaceC6123mk2, 25);
            TW0 tw0 = new TW0(c2628Zg2, (C2209Vg) this.Y, interfaceC6123mk2, i);
            O91 o91 = new O91(interfaceC6123mk2, i);
            Z6 z6 = new Z6(c3773dz1, c2628Zg2, interfaceC6123mk1, interfaceC6123mk2, 15);
            this.S = 1;
            float f = AbstractC9144y20.a;
            Object objD = B93.d(c3738dq2, new C7804t20(BQ.m0, new C5498kQ1(), null, new C7536s20(0, c5670l4), z6, o91, new D7(1, tw0), null), this);
            if (objD != xu) {
                objD = ug2;
            }
            if (objD != xu) {
                objD = ug2;
            }
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
