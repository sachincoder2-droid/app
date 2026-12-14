package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class I90 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC5008ib0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I90(InterfaceC5008ib0 interfaceC5008ib0, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC5008ib0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C3936eb0 c3936eb0 = (C3936eb0) this.Q;
                long j = c3936eb0.b;
                return Float.valueOf(j > 0 ? c3936eb0.a / j : 0.0f);
            case 1:
                C3936eb0 c3936eb1 = (C3936eb0) this.Q;
                long j2 = c3936eb1.b;
                return Float.valueOf(j2 > 0 ? c3936eb1.a / j2 : 0.0f);
            default:
                C3936eb0 c3936eb2 = (C3936eb0) this.Q;
                long j3 = c3936eb2.b;
                return Float.valueOf(j3 > 0 ? c3936eb2.a / j3 : 0.0f);
        }
    }
}
