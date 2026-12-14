package defpackage;

/* JADX INFO: renamed from: oN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6557oN0 {
    public EnumC3344cN0 a;
    public InterfaceC5485kN0 b;

    public final void a(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        EnumC3344cN0 enumC3344cN0A = enumC3077bN0.a();
        EnumC3344cN0 enumC3344cN0 = this.a;
        if (enumC3344cN0A.compareTo(enumC3344cN0) < 0) {
            enumC3344cN0 = enumC3344cN0A;
        }
        this.a = enumC3344cN0;
        this.b.w(interfaceC6289nN0, enumC3077bN0);
        this.a = enumC3344cN0A;
    }
}
