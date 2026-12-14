package defpackage;

/* JADX INFO: renamed from: xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9034xd {
    public final UF2 a;
    public final Object b;
    public final long c;
    public final InterfaceC0035Ai0 d;
    public final C9126xy1 e;
    public AbstractC0430Ed f;
    public long g;
    public long h;
    public final C9126xy1 i;

    public C9034xd(Object obj, UF2 uf2, AbstractC0430Ed abstractC0430Ed, long j, Object obj2, long j2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.a = uf2;
        this.b = obj2;
        this.c = j2;
        this.d = interfaceC0035Ai0;
        H53 h53 = H53.Y;
        this.e = T03.h(obj, h53);
        this.f = Ma3.l(abstractC0430Ed);
        this.g = j;
        this.h = Long.MIN_VALUE;
        this.i = T03.h(Boolean.TRUE, h53);
    }

    public final void a() {
        this.i.setValue(Boolean.FALSE);
        this.d.a();
    }
}
