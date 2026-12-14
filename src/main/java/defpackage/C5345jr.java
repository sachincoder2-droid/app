package defpackage;

/* JADX INFO: renamed from: jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5345jr {
    public C6613ob a = null;
    public InterfaceC3024bA b = null;
    public C4898iA c = null;
    public InterfaceC0620Fy1 d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5345jr)) {
            return false;
        }
        C5345jr c5345jr = (C5345jr) obj;
        return AbstractC2894ag3.b(this.a, c5345jr.a) && AbstractC2894ag3.b(this.b, c5345jr.b) && AbstractC2894ag3.b(this.c, c5345jr.c) && AbstractC2894ag3.b(this.d, c5345jr.d);
    }

    public final int hashCode() {
        C6613ob c6613ob = this.a;
        int iHashCode = (c6613ob == null ? 0 : c6613ob.hashCode()) * 31;
        InterfaceC3024bA interfaceC3024bA = this.b;
        int iHashCode2 = (iHashCode + (interfaceC3024bA == null ? 0 : interfaceC3024bA.hashCode())) * 31;
        C4898iA c4898iA = this.c;
        int iHashCode3 = (iHashCode2 + (c4898iA == null ? 0 : c4898iA.hashCode())) * 31;
        InterfaceC0620Fy1 interfaceC0620Fy1 = this.d;
        return iHashCode3 + (interfaceC0620Fy1 != null ? interfaceC0620Fy1.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}
