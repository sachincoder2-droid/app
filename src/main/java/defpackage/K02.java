package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K02 {
    public final InterfaceC0035Ai0 a;
    public final InterfaceC0035Ai0 b;
    public final boolean c;

    public K02(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, boolean z) {
        this.a = interfaceC0035Ai0;
        this.b = interfaceC0035Ai1;
        this.c = z;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.a.a()).floatValue() + ", maxValue=" + ((Number) this.b.a()).floatValue() + ", reverseScrolling=" + this.c + ')';
    }
}
