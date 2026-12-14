package defpackage;

/* JADX INFO: renamed from: vc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8493vc extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8493vc(Object obj, long j, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return ((AbstractC9449z92) ((AbstractC8032tt) this.R)).b(this.Q);
            default:
                ((OI0) this.R).a().X0().b(this.Q);
                return UG2.a;
        }
    }
}
