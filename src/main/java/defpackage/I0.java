package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class I0 {
    public final String a;
    public final InterfaceC0347Di0 b;

    public I0(String str, InterfaceC0347Di0 interfaceC0347Di0) {
        this.a = str;
        this.b = interfaceC0347Di0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        I0 i0 = (I0) obj;
        return AbstractC2894ag3.b(this.a, i0.a) && AbstractC2894ag3.b(this.b, i0.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC0347Di0 interfaceC0347Di0 = this.b;
        return iHashCode + (interfaceC0347Di0 != null ? interfaceC0347Di0.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}
