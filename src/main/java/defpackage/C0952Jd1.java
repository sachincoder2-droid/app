package defpackage;

/* JADX INFO: renamed from: Jd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0952Jd1 implements InterfaceC2799aK2 {
    public final String O;
    public final /* synthetic */ C4606h50 P;

    public C0952Jd1(C4606h50 c4606h50) {
        this.P = c4606h50;
        this.O = c4606h50.Q;
    }

    @Override // defpackage.InterfaceC2799aK2
    public final float[] P(String str) {
        return this.P.P(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC2799aK2
    public final String getTag() {
        return this.O;
    }

    @Override // defpackage.InterfaceC2799aK2
    public final float[] o0(String str) {
        return this.P.o0(str);
    }
}
