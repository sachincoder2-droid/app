package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TM0 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public /* synthetic */ Object T;
    public /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TM0(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.S) {
            case 0:
                TM0 tm0 = new TM0(3, 0, (InterfaceC4174fU) obj3);
                tm0.T = (GB2) obj;
                tm0.U = (XM0) obj2;
                return tm0.u(UG2.a);
            case 1:
                TM0 tm1 = new TM0(3, 1, (InterfaceC4174fU) obj3);
                tm1.U = (C4205fb1) obj;
                tm1.T = (GB2) obj2;
                return tm1.u(UG2.a);
            default:
                TM0 tm2 = new TM0(3, 2, (InterfaceC4174fU) obj3);
                tm2.T = (AbstractC6168mv2) obj;
                tm2.U = (AbstractC8575vu2) obj2;
                return tm2.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        GB2 gb2;
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                GB2 gb3 = (GB2) this.T;
                switch (((XM0) this.U).ordinal()) {
                    case 0:
                    case 2:
                    case 4:
                        gb2 = GB2.P;
                        break;
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                        gb2 = GB2.O;
                        break;
                    default:
                        throw new C6288nN();
                }
                return gb3.compareTo(gb2) >= 0 ? gb3 : gb2;
            case 1:
                Gg3.i(obj);
                return new C5911ly1((C4205fb1) this.U, (GB2) this.T);
            default:
                Gg3.i(obj);
                return new C5911ly1((AbstractC6168mv2) this.T, (AbstractC8575vu2) this.U);
        }
    }
}
