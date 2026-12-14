package defpackage;

/* JADX INFO: renamed from: w6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8627w6 {
    public final InterfaceC0139Bi0 a;
    public Boolean b;
    public Boolean c;
    public final StringBuilder d;
    public volatile Boolean e;
    public final C4682hN f;
    public volatile boolean g;

    public C8627w6(boolean z, boolean z2, C8091u6 c8091u6) {
        this.a = c8091u6;
        this.b = z ? null : Boolean.TRUE;
        this.c = z2 ? null : Boolean.TRUE;
        this.d = new StringBuilder();
        this.f = Th3.a();
        b();
    }

    public final synchronized void a(boolean z) {
        if (this.c == null) {
            this.c = Boolean.valueOf(z);
            b();
        }
    }

    public final void b() {
        if (this.e != null) {
            return;
        }
        Boolean bool = this.b;
        Boolean bool2 = this.c;
        Boolean bool3 = Boolean.FALSE;
        if (AbstractC2894ag3.b(bool, bool3) || AbstractC2894ag3.b(bool2, bool3)) {
            this.d.setLength(0);
            this.e = bool3;
            this.f.j0(bool3);
            return;
        }
        Boolean bool4 = Boolean.TRUE;
        if (AbstractC2894ag3.b(bool, bool4) && AbstractC2894ag3.b(bool2, bool4)) {
            this.e = bool4;
            if (this.d.length() > 0) {
                this.a.k(this.d.toString());
                this.d.setLength(0);
            }
            this.f.j0(bool4);
        }
    }

    public final synchronized void c(String str) {
        try {
            if (this.g) {
                return;
            }
            Boolean bool = this.e;
            if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                this.a.k(str);
            } else if (!AbstractC2894ag3.b(bool, Boolean.FALSE) && bool == null) {
                this.d.append(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
