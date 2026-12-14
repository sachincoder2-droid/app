package defpackage;

/* JADX INFO: renamed from: Ng2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1380Ng2 extends AbstractC5061im2 {
    public Object c;

    public C1380Ng2(Object obj) {
        this.c = obj;
    }

    @Override // defpackage.AbstractC5061im2
    public final void a(AbstractC5061im2 abstractC5061im2) {
        this.c = ((C1380Ng2) abstractC5061im2).c;
    }

    @Override // defpackage.AbstractC5061im2
    public final AbstractC5061im2 b() {
        return new C1380Ng2(this.c);
    }
}
