package defpackage;

/* JADX INFO: renamed from: vB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8383vB extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public /* synthetic */ FW1 T;
    public /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8383vB(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        FW1 fw1 = (FW1) obj;
        String str = (String) obj2;
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj3;
        switch (this.S) {
            case 0:
                C8383vB c8383vB = new C8383vB(3, 0, interfaceC4174fU);
                c8383vB.T = fw1;
                c8383vB.U = str;
                return c8383vB.u(UG2.a);
            case 1:
                C8383vB c8383vB2 = new C8383vB(3, 1, interfaceC4174fU);
                c8383vB2.T = fw1;
                c8383vB2.U = str;
                return c8383vB2.u(UG2.a);
            case 2:
                C8383vB c8383vB3 = new C8383vB(3, 2, interfaceC4174fU);
                c8383vB3.T = fw1;
                c8383vB3.U = str;
                return c8383vB3.u(UG2.a);
            default:
                C8383vB c8383vB4 = new C8383vB(3, 3, interfaceC4174fU);
                c8383vB4.T = fw1;
                c8383vB4.U = str;
                return c8383vB4.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                break;
            case 1:
                Gg3.i(obj);
                break;
            case 2:
                Gg3.i(obj);
                break;
            default:
                Gg3.i(obj);
                break;
        }
        return new C5911ly1(this.T, this.U);
    }
}
