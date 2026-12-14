package defpackage;

/* JADX INFO: renamed from: iK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4941iK2 {
    public final AbstractC0430Ed a;
    public final InterfaceC5939m40 b;
    public final int c;

    public C4941iK2(AbstractC0430Ed abstractC0430Ed, InterfaceC5939m40 interfaceC5939m40, int i) {
        this.a = abstractC0430Ed;
        this.b = interfaceC5939m40;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4941iK2)) {
            return false;
        }
        C4941iK2 c4941iK2 = (C4941iK2) obj;
        return AbstractC2894ag3.b(this.a, c4941iK2.a) && AbstractC2894ag3.b(this.b, c4941iK2.b) && this.c == c4941iK2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.a + ", easing=" + this.b + ", arcMode=" + ((Object) ("ArcMode(value=" + this.c + ')')) + ')';
    }
}
