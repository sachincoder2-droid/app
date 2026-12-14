package defpackage;

/* JADX INFO: renamed from: gK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4403gK0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5205jK0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4403gK0(C5205jK0 c5205jK0, int i) {
        super(0);
        this.P = i;
        this.Q = c5205jK0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C5205jK0 c5205jK0 = this.Q;
                return Float.valueOf(c5205jK0.c0.a() - c5205jK0.c0.d());
            case 1:
                return Float.valueOf(this.Q.c0.b());
            default:
                return Float.valueOf(this.Q.c0.f());
        }
    }
}
