package defpackage;

/* JADX INFO: renamed from: sg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7710sg0 implements InterfaceC7175qg0 {
    public final C5273jb a;
    public final InterfaceC6258nF1 b;
    public final NY c;
    public final C9318yg0 d;
    public final C2659Zo1 e;
    public final I f;

    public C7710sg0(C5273jb c5273jb, C5809lb c5809lb) {
        NY ny = AbstractC7978tg0.a;
        C9318yg0 c9318yg0 = new C9318yg0(AbstractC7978tg0.b);
        C2659Zo1 c2659Zo1 = new C2659Zo1(1, (byte) 0);
        this.a = c5273jb;
        this.b = c5809lb;
        this.c = ny;
        this.d = c9318yg0;
        this.e = c2659Zo1;
        this.f = new I(this, 27);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final InterfaceC5995mG2 a(C5191jG2 c5191jG2) {
        InterfaceC5995mG2 interfaceC5995mG2;
        NY ny = this.c;
        C1562Pa0 c1562Pa0 = new C1562Pa0(3, this, c5191jG2);
        synchronized (((C8128uE0) ny.P)) {
            interfaceC5995mG2 = (InterfaceC5995mG2) ((C9369ys0) ny.Q).b(c5191jG2);
            if (interfaceC5995mG2 == null) {
                try {
                    interfaceC5995mG2 = (InterfaceC5995mG2) c1562Pa0.k(new C2080Tz2(10, ny, c5191jG2));
                    synchronized (((C8128uE0) ny.P)) {
                        if (((C9369ys0) ny.Q).b(c5191jG2) == null && interfaceC5995mG2.a()) {
                            ((C9369ys0) ny.Q).e(c5191jG2, interfaceC5995mG2);
                        }
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Could not load font", e);
                }
            } else if (!interfaceC5995mG2.a()) {
                interfaceC5995mG2 = (InterfaceC5995mG2) c1562Pa0.k(new C2080Tz2(10, ny, c5191jG2));
                synchronized (((C8128uE0) ny.P)) {
                    if (((C9369ys0) ny.Q).b(c5191jG2) == null) {
                        ((C9369ys0) ny.Q).e(c5191jG2, interfaceC5995mG2);
                    }
                }
            }
        }
        return interfaceC5995mG2;
    }

    public final InterfaceC5995mG2 b(AbstractC7442rg0 abstractC7442rg0, C1794Rg0 c1794Rg0, int i, int i2) {
        InterfaceC6258nF1 interfaceC6258nF1 = this.b;
        interfaceC6258nF1.getClass();
        C1794Rg0 c1794Rg0A = interfaceC6258nF1.a(c1794Rg0);
        this.a.getClass();
        return a(new C5191jG2(abstractC7442rg0, c1794Rg0A, i, i2, null));
    }
}
