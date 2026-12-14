package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EQ extends GM1 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public EQ(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC1484Og2 interfaceC1484Og2) {
        super(interfaceC0035Ai0);
        this.c = interfaceC1484Og2;
    }

    @Override // defpackage.GM1
    public final JM1 a(Object obj) {
        switch (this.b) {
            case 0:
                return new JM1(this, obj, obj == null, null, true);
            default:
                return new JM1(this, obj, obj == null, (InterfaceC1484Og2) this.c, true);
        }
    }

    @Override // defpackage.GM1
    public RJ2 b() {
        switch (this.b) {
            case 0:
                return (FQ) this.c;
            default:
                return super.b();
        }
    }

    public EQ() {
        super(BQ.g0);
        this.c = new FQ();
    }
}
