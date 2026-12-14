package defpackage;

/* JADX INFO: renamed from: uH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8142uH2 implements InterfaceC0720Gx1 {
    public volatile AH2 a;

    @Override // defpackage.InterfaceC0720Gx1
    public final EnumC0616Fx1 a(String str) {
        AH2 ah2 = this.a;
        boolean z = ah2 instanceof C9214yH2;
        EnumC0616Fx1 enumC0616Fx1 = EnumC0616Fx1.R;
        if (z) {
            C9214yH2 c9214yH2 = (C9214yH2) ah2;
            EnumC0616Fx1 enumC0616Fx1A = c9214yH2.a.a(str);
            return (AbstractC7874tH2.a[enumC0616Fx1A.ordinal()] == 1 && c9214yH2.b == 2) ? enumC0616Fx1 : enumC0616Fx1A;
        }
        if (AbstractC2894ag3.b(ah2, C8678wH2.a)) {
            return EnumC0616Fx1.S;
        }
        if (ah2 instanceof C9482zH2) {
            return enumC0616Fx1;
        }
        if (ah2 instanceof C8946xH2) {
            return AbstractC7055qD2.f(((C8946xH2) ah2).a) ? EnumC0616Fx1.Q : enumC0616Fx1;
        }
        throw new C6288nN();
    }

    @Override // defpackage.InterfaceC0720Gx1
    public final byte[] b(String str) {
        C7606sH2 c7606sH2;
        AH2 ah2 = this.a;
        C9214yH2 c9214yH2 = ah2 instanceof C9214yH2 ? (C9214yH2) ah2 : null;
        if (c9214yH2 == null || (c7606sH2 = c9214yH2.a) == null) {
            return null;
        }
        return c7606sH2.b(str);
    }

    public final synchronized boolean c(AH2 ah2) {
        C7606sH2 c7606sH2;
        try {
            AH2 ah3 = this.a;
            this.a = ah2;
            C9214yH2 c9214yH2 = ah3 instanceof C9214yH2 ? (C9214yH2) ah3 : null;
            if (c9214yH2 != null && (c7606sH2 = c9214yH2.a) != null) {
                C9214yH2 c9214yH3 = ah2 instanceof C9214yH2 ? (C9214yH2) ah2 : null;
                C7606sH2 c7606sH3 = c9214yH3 != null ? c9214yH3.a : null;
                if (c7606sH3 == null) {
                    c7606sH2.f();
                    return true;
                }
                if (c7606sH3 != c7606sH2) {
                    c7606sH2.c(c7606sH3.d());
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
