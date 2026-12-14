package defpackage;

/* JADX INFO: renamed from: Lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1245Lz implements InterfaceC9313yf0 {
    public static final C1245Lz a = new C1245Lz();
    public static Boolean b;

    @Override // defpackage.InterfaceC9313yf0
    public final boolean a() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Cf3.e("canFocus is read before it is written");
        throw null;
    }

    @Override // defpackage.InterfaceC9313yf0
    public final void b(boolean z) {
        b = Boolean.valueOf(z);
    }
}
