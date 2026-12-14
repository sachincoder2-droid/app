package defpackage;

/* JADX INFO: renamed from: xG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8941xG1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5730lH1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ AbstractC8517vg3 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8941xG1(C5730lH1 c5730lH1, String str, AbstractC8517vg3 abstractC8517vg3, int i, int i2) {
        super(0);
        this.P = i2;
        this.Q = c5730lH1;
        this.R = str;
        this.S = abstractC8517vg3;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C5730lH1 c5730lH1 = this.Q;
        AbstractC8517vg3 abstractC8517vg3 = this.S;
        String str = this.R;
        int i = this.T;
        switch (this.P) {
            case 0:
                return c5730lH1.w(new CX0(str, abstractC8517vg3, Integer.valueOf(i)));
            default:
                CX0 cx0 = new CX0(str, abstractC8517vg3, Integer.valueOf(i));
                C7592sE0 c7592sE0 = C5730lH1.Y;
                return c5730lH1.w(cx0);
        }
    }
}
