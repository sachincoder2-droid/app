package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WX0 extends AbstractC1386Ni0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ WU W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C5730lH1 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ C8322uy1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WX0(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, String str, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0, PU0.class, "retry", "MatchScreen$retry(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lcom/getmaya/android/play/PlayClient;Ljava/lang/String;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.W = c3639dU;
        this.X = interfaceC6123mk1;
        this.Y = c5730lH1;
        this.Z = str;
        this.a0 = c8322uy1;
        this.b0 = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        EQ eq = AbstractC4191fY0.a;
        this.X.setValue(Boolean.TRUE);
        String str = this.Z;
        C8322uy1 c8322uy1 = this.a0;
        C5730lH1 c5730lH1 = this.Y;
        C3121bY0 c3121bY0 = new C3121bY0(c5730lH1, str, c8322uy1, null);
        WU wu = this.W;
        AbstractC5030if3.f(wu, null, 0, c3121bY0, 3);
        AbstractC5030if3.f(wu, null, 0, new C3388cY0(c5730lH1, this.b0, null), 3);
        return UG2.a;
    }
}
