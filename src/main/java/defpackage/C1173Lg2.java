package defpackage;

/* JADX INFO: renamed from: Lg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1173Lg2 extends AbstractC5061im2 {
    public long c;

    public C1173Lg2(long j) {
        this.c = j;
    }

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        this.c = ((C1173Lg2) abstractC5061im2).c;
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new C1173Lg2(this.c);
    }
}
