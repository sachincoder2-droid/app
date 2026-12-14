package defpackage;

/* JADX INFO: renamed from: ck1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3446ck1 extends AbstractC3714dk1 implements InterfaceC2777aF0, InterfaceC0139Bi0 {
    public C3446ck1(String str, String str2) {
        super(C2377Ww.O, AbstractC8084u42.class, str, str2, 1);
    }

    @Override // defpackage.AbstractC2481Xw
    public final RE0 c() {
        DQ1.a.getClass();
        return this;
    }

    public final void h() {
        if (this.U) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        RE0 re0F = f();
        if (re0F == this) {
            throw new C3108bV("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((C3446ck1) ((InterfaceC2777aF0) re0F)).h();
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        h();
        throw null;
    }
}
