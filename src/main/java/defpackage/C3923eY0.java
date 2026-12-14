package defpackage;

/* JADX INFO: renamed from: eY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3923eY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C3166bh2 S;
    public String T;
    public int U;
    public final /* synthetic */ C3166bh2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C5730lH1 X;
    public final /* synthetic */ C3166bh2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3923eY0(C3166bh2 c3166bh2, String str, C5730lH1 c5730lH1, C3166bh2 c3166bh3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c3166bh2;
        this.W = str;
        this.X = c5730lH1;
        this.Y = c3166bh3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3923eY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3923eY0(this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3166bh2 c3166bh2;
        String str;
        XU xu = XU.O;
        int i = this.U;
        String str2 = this.W;
        if (i == 0) {
            Gg3.i(obj);
            c3166bh2 = this.V;
            this.S = c3166bh2;
            this.T = str2;
            this.U = 1;
            obj = this.X.b(str2, this);
            if (obj == xu) {
                return xu;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.T;
            c3166bh2 = this.S;
            Gg3.i(obj);
        }
        c3166bh2.put(str, obj);
        this.Y.remove(str2);
        return UG2.a;
    }
}
