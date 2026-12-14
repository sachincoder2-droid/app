package defpackage;

/* JADX INFO: renamed from: l91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5697l91 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3166bh2 Q;
    public final /* synthetic */ C5020id2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5697l91(C3166bh2 c3166bh2, C5020id2 c5020id2, int i) {
        super(1);
        this.P = i;
        this.Q = c3166bh2;
        this.R = c5020id2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.Q.put(Integer.valueOf(this.R.b), bool);
                break;
            default:
                Integer numValueOf = Integer.valueOf(this.R.b);
                this.Q.put(numValueOf, (String) obj);
                break;
        }
        return UG2.a;
    }
}
