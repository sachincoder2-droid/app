package defpackage;

/* JADX INFO: renamed from: Xp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2454Xp0 {
    public static final C1849Ru d = C7191qj1.m(":");
    public static final C1849Ru e = C7191qj1.m(":status");
    public static final C1849Ru f = C7191qj1.m(":method");
    public static final C1849Ru g = C7191qj1.m(":path");
    public static final C1849Ru h = C7191qj1.m(":scheme");
    public static final C1849Ru i = C7191qj1.m(":authority");
    public final C1849Ru a;
    public final C1849Ru b;
    public final int c;

    public C2454Xp0(C1849Ru c1849Ru, C1849Ru c1849Ru2) {
        this.a = c1849Ru;
        this.b = c1849Ru2;
        this.c = c1849Ru2.d() + c1849Ru.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2454Xp0)) {
            return false;
        }
        C2454Xp0 c2454Xp0 = (C2454Xp0) obj;
        return AbstractC2894ag3.b(this.a, c2454Xp0.a) && AbstractC2894ag3.b(this.b, c2454Xp0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.p() + ": " + this.b.p();
    }

    public C2454Xp0(C1849Ru c1849Ru, String str) {
        C1849Ru c1849Ru2 = new C1849Ru(str.getBytes(SD.a));
        c1849Ru2.Q = str;
        this(c1849Ru, c1849Ru2);
    }

    public C2454Xp0(String str, String str2) {
        C1849Ru c1849Ru = new C1849Ru(str.getBytes(SD.a));
        c1849Ru.Q = str;
        C1849Ru c1849Ru2 = new C1849Ru(str2.getBytes(SD.a));
        c1849Ru2.Q = str2;
        this(c1849Ru, c1849Ru2);
    }
}
