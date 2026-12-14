package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BZ0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BZ0(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, int i) {
        super(1);
        this.P = i;
        this.Q = wu;
        this.R = str;
        this.S = c3454cm1;
        this.T = c5398k30;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C3454cm1 c3454cm1 = this.S;
                C5398k30 c5398k30 = this.T;
                U7.n(this.Q, this.R, c3454cm1, c5398k30, (String) obj);
                break;
            case 1:
                String strConcat = "play_match/".concat((String) obj);
                U7.e(this.Q, this.R, this.S, this.T, strConcat);
                break;
            case 2:
                String strConcat2 = "play_chat/".concat((String) obj);
                U7.e(this.Q, this.R, this.S, this.T, strConcat2);
                break;
            default:
                String strConcat3 = "play_chat/".concat((String) obj);
                U7.e(this.Q, this.R, this.S, this.T, strConcat3);
                break;
        }
        return UG2.a;
    }
}
