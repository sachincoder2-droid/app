package defpackage;

/* JADX INFO: renamed from: mi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6113mi0 extends AbstractC1386Ni0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C5730lH1 Y;
    public final /* synthetic */ WU Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6113mi0(InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0, PU0.class, "add", "invoke$add(Landroidx/compose/runtime/MutableState;Lcom/getmaya/android/play/PlayClient;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
        this.W = i;
        switch (i) {
            case 1:
                this.X = interfaceC6123mk1;
                this.Y = c5730lH1;
                this.Z = c3639dU;
                this.a0 = interfaceC6123mk2;
                super(0, PU0.class, "add", "invoke$add(Landroidx/compose/runtime/MutableState;Lcom/getmaya/android/play/PlayClient;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.X = interfaceC6123mk1;
                this.Y = c5730lH1;
                this.Z = c3639dU;
                this.a0 = interfaceC6123mk2;
                break;
        }
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.W) {
            case 0:
                C3639dU c3639dU = (C3639dU) this.Z;
                InterfaceC6123mk1 interfaceC6123mk1 = this.X;
                String str = (String) interfaceC6123mk1.getValue();
                if (!AbstractC8011tn2.o(str)) {
                    V93.d(c3639dU, this.a0, "add", new C4(this.Y, str, interfaceC6123mk1, null, 3));
                }
                break;
            default:
                C3639dU c3639dU2 = (C3639dU) this.Z;
                InterfaceC6123mk1 interfaceC6123mk2 = this.X;
                String str2 = (String) interfaceC6123mk2.getValue();
                if (!AbstractC8011tn2.o(str2)) {
                    V93.d(c3639dU2, this.a0, "add", new C4(this.Y, str2, interfaceC6123mk2, null, 3));
                }
                break;
        }
        return UG2.a;
    }
}
