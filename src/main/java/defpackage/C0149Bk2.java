package defpackage;

/* JADX INFO: renamed from: Bk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0149Bk2 implements InterfaceC1262Md0 {
    public final float a;
    public final float b;
    public final Object c;

    public C0149Bk2(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.InterfaceC9302yd
    public final InterfaceC4137fK2 a(UF2 uf2) {
        Object obj = this.c;
        return new RF0(this.a, this.b, obj == null ? null : (AbstractC0430Ed) uf2.a.k(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0149Bk2)) {
            return false;
        }
        C0149Bk2 c0149Bk2 = (C0149Bk2) obj;
        return c0149Bk2.a == this.a && c0149Bk2.b == this.b && AbstractC2894ag3.b(c0149Bk2.c, this.c);
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + AbstractC1258Mc0.g(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ C0149Bk2(Object obj, int i) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }
}
