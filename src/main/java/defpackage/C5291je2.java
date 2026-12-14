package defpackage;

/* JADX INFO: renamed from: je2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5291je2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C0853Ie2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5291je2(String str, long j, C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = j;
        this.W = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5291je2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5291je2(this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C0853Ie2 c0853Ie2 = this.W;
            String str2 = this.U;
            C5025ie2 c5025ie2 = new C5025ie2(c0853Ie2, str2, null);
            this.S = str2;
            this.T = 1;
            obj = AbstractC6885pb3.q(this.V, c5025ie2, this);
            if (obj == xu) {
                return xu;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.S;
            Gg3.i(obj);
        }
        return new C5911ly1(str, obj);
    }
}
