package defpackage;

/* JADX INFO: renamed from: zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9570zd implements InterfaceC2232Vl2 {
    public final UF2 O;
    public final C9126xy1 P;
    public AbstractC0430Ed Q;
    public long R;
    public long S;
    public boolean T;

    public /* synthetic */ C9570zd(UF2 uf2, Object obj, AbstractC0430Ed abstractC0430Ed, int i) {
        this(uf2, obj, (i & 4) != 0 ? null : abstractC0430Ed, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return this.P.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.P.getValue() + ", velocity=" + this.O.b.k(this.Q) + ", isRunning=" + this.T + ", lastFrameTimeNanos=" + this.R + ", finishedTimeNanos=" + this.S + ')';
    }

    public C9570zd(UF2 uf2, Object obj, AbstractC0430Ed abstractC0430Ed, long j, long j2, boolean z) {
        AbstractC0430Ed abstractC0430EdL;
        this.O = uf2;
        this.P = T03.h(obj, H53.Y);
        if (abstractC0430Ed != null) {
            abstractC0430EdL = Ma3.l(abstractC0430Ed);
        } else {
            abstractC0430EdL = (AbstractC0430Ed) uf2.a.k(obj);
            abstractC0430EdL.d();
        }
        this.Q = abstractC0430EdL;
        this.R = j;
        this.S = j2;
        this.T = z;
    }
}
