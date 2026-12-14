package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JM1 {
    public final GM1 a;
    public final boolean b;
    public final InterfaceC1484Og2 c;
    public final boolean d;
    public final Object e;
    public boolean f = true;

    public JM1(GM1 gm1, Object obj, boolean z, InterfaceC1484Og2 interfaceC1484Og2, boolean z2) {
        this.a = gm1;
        this.b = z;
        this.c = interfaceC1484Og2;
        this.d = z2;
        this.e = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.e;
        if (obj != null) {
            return obj;
        }
        AbstractC5255jW2.d("Unexpected form of a provided value");
        throw null;
    }
}
