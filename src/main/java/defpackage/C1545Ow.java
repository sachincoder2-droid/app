package defpackage;

/* JADX INFO: renamed from: Ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1545Ow {
    public static final C1545Ow a = new C1545Ow();

    public static C5911ly1 a(C1441Nw c1441Nw) {
        EnumC1337Mw enumC1337Mw;
        boolean z = c1441Nw.a;
        boolean z2 = c1441Nw.b;
        if (z || z2) {
            enumC1337Mw = (z2 || c1441Nw.c) ? EnumC1337Mw.R : EnumC1337Mw.S;
        } else {
            enumC1337Mw = null;
        }
        return new C5911ly1(new C1441Nw(false, false, false), enumC1337Mw);
    }
}
