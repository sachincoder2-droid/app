package defpackage;

/* JADX INFO: renamed from: xA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8916xA0 implements InterfaceC9302yd {
    public final T30 a;
    public final int b;
    public final long c;

    public C8916xA0(T30 t30, int i, long j) {
        this.a = t30;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.InterfaceC9302yd
    public final InterfaceC4137fK2 a(UF2 uf2) {
        return new C6570oQ1(this.a.a(uf2), this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8916xA0)) {
            return false;
        }
        C8916xA0 c8916xA0 = (C8916xA0) obj;
        if (AbstractC2894ag3.b(c8916xA0.a, this.a) && c8916xA0.b == this.b) {
            return c8916xA0.c == this.c;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }
}
