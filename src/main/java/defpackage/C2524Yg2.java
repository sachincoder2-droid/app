package defpackage;

/* JADX INFO: renamed from: Yg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2524Yg2 extends AbstractC5061im2 {
    public AbstractC5650l0 c;
    public int d;
    public int e;

    public C2524Yg2(AbstractC5650l0 abstractC5650l0) {
        this.c = abstractC5650l0;
    }

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        synchronized (I63.a) {
            this.c = ((C2524Yg2) abstractC5061im2).c;
            this.d = ((C2524Yg2) abstractC5061im2).d;
            this.e = ((C2524Yg2) abstractC5061im2).e;
        }
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new C2524Yg2(this.c);
    }
}
