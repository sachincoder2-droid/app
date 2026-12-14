package defpackage;

/* JADX INFO: renamed from: zq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9630zq1 implements InterfaceC1973Sz {
    public final AbstractC7754sq1 O;
    public final /* synthetic */ C0068Aq1 P;

    public C9630zq1(C0068Aq1 c0068Aq1, AbstractC7754sq1 abstractC7754sq1) {
        this.P = c0068Aq1;
        this.O = abstractC7754sq1;
    }

    @Override // defpackage.InterfaceC1973Sz
    public final void cancel() {
        C0068Aq1 c0068Aq1 = this.P;
        C8791wi c8791wi = c0068Aq1.b;
        AbstractC7754sq1 abstractC7754sq1 = this.O;
        c8791wi.remove(abstractC7754sq1);
        if (AbstractC2894ag3.b(c0068Aq1.c, abstractC7754sq1)) {
            abstractC7754sq1.getClass();
            c0068Aq1.c = null;
        }
        abstractC7754sq1.b.remove(this);
        InterfaceC0035Ai0 interfaceC0035Ai0 = abstractC7754sq1.c;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
        abstractC7754sq1.c = null;
    }
}
