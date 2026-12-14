package defpackage;

/* JADX INFO: renamed from: Ts0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2050Ts0 extends AbstractC2064Tv2 {
    public final /* synthetic */ C2466Xs0 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2050Ts0(String str, C2466Xs0 c2466Xs0, int i, int i2) {
        super(str, true);
        this.e = c2466Xs0;
        this.f = i;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        this.e.Z.getClass();
        synchronized (this.e) {
            this.e.o0.remove(Integer.valueOf(this.f));
        }
        return -1L;
    }
}
