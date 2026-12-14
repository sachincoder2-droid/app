package defpackage;

/* JADX INFO: renamed from: v42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8352v42 {
    public final String a;
    public final InterfaceC0555Fi0 b;
    public boolean c;

    public C8352v42(String str, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.a = str;
        this.b = interfaceC0555Fi0;
    }

    public final void a(C5137j42 c5137j42, Object obj) {
        c5137j42.f(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ C8352v42(String str) {
        this(str, C3924eY1.o0);
    }

    public C8352v42(String str, boolean z, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this(str, interfaceC0555Fi0);
        this.c = z;
    }
}
