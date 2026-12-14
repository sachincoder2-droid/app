package defpackage;

import java.util.HashSet;

/* JADX INFO: renamed from: Ap0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0063Ap0 {
    public final InterfaceC0035Ai0 a;
    public boolean b;
    public final HashSet c = new HashSet();
    public String d;
    public int e;
    public long f;
    public long g;
    public long h;

    public C0063Ap0(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.a = interfaceC0035Ai0;
    }

    public final void a() {
        if (this.b && this.c.isEmpty() && ((Number) this.a.a()).longValue() - this.h >= 35000) {
            this.b = false;
            this.e = 0;
        }
    }

    public final void b() {
        if (!this.b) {
            this.g++;
        }
        this.b = true;
        this.e = 0;
        this.h = ((Number) this.a.a()).longValue();
    }
}
