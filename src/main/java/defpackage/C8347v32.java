package defpackage;

/* JADX INFO: renamed from: v32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8347v32 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2836aU Q;
    public final /* synthetic */ C7811t32 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8347v32(C2836aU c2836aU, C7811t32 c7811t32, int i) {
        super(0);
        this.P = i;
        this.Q = c2836aU;
        this.R = c7811t32;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.b();
                RB0.c(this.Q);
                break;
            default:
                this.R.k();
                RB0.c(this.Q);
                break;
        }
        return UG2.a;
    }
}
