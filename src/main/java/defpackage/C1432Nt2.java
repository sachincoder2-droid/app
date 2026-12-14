package defpackage;

/* JADX INFO: renamed from: Nt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1432Nt2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ AbstractC8575vu2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1432Nt2(C1224Lt2 c1224Lt2, AbstractC8575vu2 abstractC8575vu2, int i) {
        super(0);
        this.P = i;
        this.Q = c1224Lt2;
        this.R = abstractC8575vu2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C6968pu2 c6968pu2 = (C6968pu2) this.R;
                this.Q.j(c6968pu2.a, c6968pu2.d);
                break;
            default:
                this.Q.j(((C6968pu2) this.R).a, null);
                break;
        }
        return UG2.a;
    }
}
