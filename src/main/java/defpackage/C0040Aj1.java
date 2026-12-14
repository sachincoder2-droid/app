package defpackage;

/* JADX INFO: renamed from: Aj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0040Aj1 {
    public final String a;
    public final String b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0139Bi0 d;

    public C0040Aj1(String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        this.a = str;
        this.b = str2;
        this.c = interfaceC0139Bi0;
        this.d = interfaceC0139Bi1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0040Aj1)) {
            return false;
        }
        C0040Aj1 c0040Aj1 = (C0040Aj1) obj;
        return AbstractC2894ag3.b(this.a, c0040Aj1.a) && AbstractC2894ag3.b(this.b, c0040Aj1.b) && AbstractC2894ag3.b(this.c, c0040Aj1.c) && AbstractC2894ag3.b(this.d, c0040Aj1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "MusicApp(label=" + this.a + ", pkg=" + this.b + ", searchUri=" + this.c + ", webUri=" + this.d + ")";
    }
}
