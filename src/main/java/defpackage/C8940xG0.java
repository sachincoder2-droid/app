package defpackage;

/* JADX INFO: renamed from: xG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8940xG0 {
    public static final C8940xG0 g = new C8940xG0(null, null, null, null, 63);
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0139Bi0 d;
    public final InterfaceC0139Bi0 e;
    public final InterfaceC0139Bi0 f;

    public C8940xG0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, Q2 q2, InterfaceC0139Bi0 interfaceC0139Bi2, int i) {
        interfaceC0139Bi0 = (i & 1) != 0 ? null : interfaceC0139Bi0;
        interfaceC0139Bi1 = (i & 2) != 0 ? null : interfaceC0139Bi1;
        q2 = (i & 16) != 0 ? null : q2;
        interfaceC0139Bi2 = (i & 32) != 0 ? null : interfaceC0139Bi2;
        this.a = interfaceC0139Bi0;
        this.b = interfaceC0139Bi1;
        this.c = null;
        this.d = null;
        this.e = q2;
        this.f = interfaceC0139Bi2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8940xG0)) {
            return false;
        }
        C8940xG0 c8940xG0 = (C8940xG0) obj;
        return this.a == c8940xG0.a && this.b == c8940xG0.b && this.c == c8940xG0.c && this.d == c8940xG0.d && this.e == c8940xG0.e && this.f == c8940xG0.f;
    }

    public final int hashCode() {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.a;
        int iHashCode = (interfaceC0139Bi0 != null ? interfaceC0139Bi0.hashCode() : 0) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.b;
        int iHashCode2 = (iHashCode + (interfaceC0139Bi1 != null ? interfaceC0139Bi1.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi2 = this.c;
        int iHashCode3 = (iHashCode2 + (interfaceC0139Bi2 != null ? interfaceC0139Bi2.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi3 = this.d;
        int iHashCode4 = (iHashCode3 + (interfaceC0139Bi3 != null ? interfaceC0139Bi3.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi4 = this.e;
        int iHashCode5 = (iHashCode4 + (interfaceC0139Bi4 != null ? interfaceC0139Bi4.hashCode() : 0)) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi5 = this.f;
        return iHashCode5 + (interfaceC0139Bi5 != null ? interfaceC0139Bi5.hashCode() : 0);
    }
}
