package defpackage;

/* JADX INFO: renamed from: Hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0758Hh extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5303jh Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0758Hh(C5303jh c5303jh, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(1);
        this.P = i;
        this.Q = c5303jh;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC6494o8.p(this.Q.a, "voice_unlock", ((Boolean) obj).booleanValue());
                this.R.a();
                break;
            default:
                AbstractC6494o8.p(this.Q.a, "face_unlock", ((Boolean) obj).booleanValue());
                this.R.a();
                break;
        }
        return UG2.a;
    }
}
