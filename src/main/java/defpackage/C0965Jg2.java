package defpackage;

/* JADX INFO: renamed from: Jg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0965Jg2 extends AbstractC5061im2 {
    public float c;

    public C0965Jg2(float f) {
        this.c = f;
    }

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        this.c = ((C0965Jg2) abstractC5061im2).c;
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new C0965Jg2(this.c);
    }
}
