package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class E70 extends G70 {
    public final InterfaceC2077Tz Q;
    public final /* synthetic */ I70 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E70(I70 i70, long j, C2181Uz c2181Uz) {
        super(j);
        this.R = i70;
        this.Q = c2181Uz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Q.f(this.R);
    }

    @Override // defpackage.G70
    public final String toString() {
        return super.toString() + this.Q;
    }
}
