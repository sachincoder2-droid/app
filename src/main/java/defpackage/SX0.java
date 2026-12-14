package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SX0 extends AbstractC1386Ni0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int W;
    public final /* synthetic */ C5730lH1 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SX0(C5730lH1 c5730lH1, TZ0 tz0, int i) {
        super(0, PU0.class, "cancel", "MatchScreen$cancel(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function0;)V", 0);
        this.W = i;
        switch (i) {
            case 1:
                this.X = c5730lH1;
                this.Y = tz0;
                super(0, PU0.class, "cancel", "MatchScreen$cancel(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function0;)V", 0);
                break;
            default:
                this.X = c5730lH1;
                this.Y = tz0;
                break;
        }
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.W) {
            case 0:
                TZ0 tz0 = (TZ0) this.Y;
                this.X.k();
                tz0.a();
                break;
            default:
                TZ0 tz1 = (TZ0) this.Y;
                this.X.k();
                tz1.a();
                break;
        }
        return UG2.a;
    }
}
