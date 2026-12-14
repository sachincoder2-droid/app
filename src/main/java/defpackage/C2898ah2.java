package defpackage;

/* JADX INFO: renamed from: ah2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2898ah2 extends AbstractC5061im2 {
    public LB1 c;
    public int d;

    public C2898ah2(LB1 lb1) {
        this.c = lb1;
    }

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        C2898ah2 c2898ah2 = (C2898ah2) abstractC5061im2;
        synchronized (L63.a) {
            this.c = c2898ah2.c;
            this.d = c2898ah2.d;
        }
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new C2898ah2(this.c);
    }
}
