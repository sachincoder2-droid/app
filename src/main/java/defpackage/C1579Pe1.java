package defpackage;

/* JADX INFO: renamed from: Pe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1579Pe1 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public int S;
    public final /* synthetic */ C2203Ve1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ EnumC8437vO1 V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1579Pe1(C2203Ve1 c2203Ve1, String str, EnumC8437vO1 enumC8437vO1, long j, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = c2203Ve1;
        this.U = str;
        this.V = enumC8437vO1;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        EnumC8437vO1 enumC8437vO1 = this.V;
        long j = this.W;
        return new C1579Pe1(this.T, this.U, enumC8437vO1, j, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = C2203Ve1.c(this.T, this.U, this.V, this.W, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
