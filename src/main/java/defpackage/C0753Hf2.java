package defpackage;

/* JADX INFO: renamed from: Hf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0753Hf2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ FW1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0753Hf2(FW1 fw1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = fw1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0753Hf2) r((InterfaceC4174fU) obj2, (FW1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0753Hf2 c0753Hf2 = new C0753Hf2(this.T, interfaceC4174fU);
        c0753Hf2.S = obj;
        return c0753Hf2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Gg3.i(obj);
        FW1 fw1 = (FW1) this.S;
        if (fw1 != null) {
            FW1 fw2 = this.T;
            if (AbstractC2894ag3.b(fw1.a, fw2 != null ? fw2.a : null)) {
                if (AbstractC2894ag3.b(fw1.x, fw2 != null ? fw2.x : null) && fw2 != null && fw1.f == fw2.f) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
