package defpackage;

/* JADX INFO: renamed from: pi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6917pi0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3971ei0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6917pi0(C3971ei0 c3971ei0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c3971ei0;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(this.Q);
                break;
            case 1:
                this.R.setValue(new C5911ly1("remove", this.Q));
                break;
            default:
                this.R.setValue(new C5911ly1("block", this.Q));
                break;
        }
        return UG2.a;
    }
}
