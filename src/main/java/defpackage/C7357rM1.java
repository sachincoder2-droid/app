package defpackage;

/* JADX INFO: renamed from: rM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7357rM1 extends AbstractC7625sM1 implements InterfaceC2777aF0, InterfaceC0555Fi0 {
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
        ((C7357rM1) ((InterfaceC2777aF0) re0F)).h();
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        h();
        throw null;
    }
}
