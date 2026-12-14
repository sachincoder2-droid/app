package defpackage;

/* JADX INFO: renamed from: nD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6249nD0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6517oD0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6249nD0(C6517oD0 c6517oD0, int i) {
        super(0);
        this.P = i;
        this.Q = c6517oD0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C6517oD0 c6517oD0 = this.Q;
                c6517oD0.j = true;
                C6517oD0.a(c6517oD0);
                c6517oD0.e();
                break;
            case 1:
                C6517oD0 c6517oD1 = this.Q;
                c6517oD1.m = true;
                c6517oD1.x = false;
                break;
            case 2:
                C6517oD0 c6517oD2 = this.Q;
                c6517oD2.k = true;
                C6517oD0.a(c6517oD2);
                c6517oD2.e();
                break;
            default:
                this.Q.l = true;
                break;
        }
        return UG2.a;
    }
}
