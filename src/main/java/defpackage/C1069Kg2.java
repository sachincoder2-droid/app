package defpackage;

/* JADX INFO: renamed from: Kg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1069Kg2 extends AbstractC5061im2 {
    public int c;

    public C1069Kg2(int i) {
        this.c = i;
    }

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        this.c = ((C1069Kg2) abstractC5061im2).c;
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new C1069Kg2(this.c);
    }
}
