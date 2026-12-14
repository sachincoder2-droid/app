package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: v00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8330v00 implements LX1 {
    public final InterfaceC0035Ai0 a;
    public final /* synthetic */ LX1 b;

    public C8330v00(MX1 mx1, EU eu) {
        this.a = eu;
        this.b = mx1;
    }

    @Override // defpackage.LX1
    public final KX1 a(String str, InterfaceC0035Ai0 interfaceC0035Ai0) {
        return this.b.a(str, interfaceC0035Ai0);
    }

    @Override // defpackage.LX1
    public final boolean b(Object obj) {
        return this.b.b(obj);
    }

    @Override // defpackage.LX1
    public final Map c() {
        return this.b.c();
    }

    @Override // defpackage.LX1
    public final Object d(String str) {
        return this.b.d(str);
    }
}
