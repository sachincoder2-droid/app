package defpackage;

/* JADX INFO: renamed from: kL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5476kL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9304yd1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5476kL(C9304yd1 c9304yd1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9304yd1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5476kL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5476kL(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        for (Object obj2 : this.S.b(this.T, EnumC8768wd1.S, 25)) {
            if (AbstractC8011tn2.l(((C9036xd1) obj2).a, ".zip", true)) {
                return obj2;
            }
        }
        return null;
    }
}
