package defpackage;

/* JADX INFO: renamed from: if0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5027if0 implements YW1 {
    public final InterfaceC6916pi a;
    public final InterfaceC7451ri b;
    public final float c;
    public final AbstractC6726p03 d;
    public final float e;
    public final int f;
    public final int g;
    public final C4492gf0 h;
    public final HH0 i = TP.e0;
    public final HH0 j = TP.f0;
    public final HH0 k = TP.g0;

    public C5027if0(InterfaceC6916pi interfaceC6916pi, InterfaceC7451ri interfaceC7451ri, float f, C8195uV c8195uV, float f2, int i, int i2, C4492gf0 c4492gf0) {
        this.a = interfaceC6916pi;
        this.b = interfaceC7451ri;
        this.c = f;
        this.d = c8195uV;
        this.e = f2;
        this.f = i;
        this.g = i2;
        this.h = c4492gf0;
    }

    @Override // defpackage.YW1
    public final void c(int i, int[] iArr, int[] iArr2, InterfaceC3145bd1 interfaceC3145bd1) {
        this.a.j(interfaceC3145bd1, i, iArr, interfaceC3145bd1.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.YW1
    public final long d(int i, int i2, int i3, boolean z) {
        return AbstractC2850aX1.a(i, i2, i3, z);
    }

    @Override // defpackage.YW1
    public final int e(AbstractC4380gE1 abstractC4380gE1) {
        return abstractC4380gE1.k0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5027if0)) {
            return false;
        }
        C5027if0 c5027if0 = (C5027if0) obj;
        c5027if0.getClass();
        return AbstractC2894ag3.b(this.a, c5027if0.a) && AbstractC2894ag3.b(this.b, c5027if0.b) && K10.a(this.c, c5027if0.c) && AbstractC2894ag3.b(this.d, c5027if0.d) && K10.a(this.e, c5027if0.e) && this.f == c5027if0.f && this.g == c5027if0.g && AbstractC2894ag3.b(this.h, c5027if0.h);
    }

    @Override // defpackage.YW1
    public final int h(AbstractC4380gE1 abstractC4380gE1) {
        return abstractC4380gE1.m0();
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC0707Gu0.q(this.g, AbstractC0707Gu0.q(this.f, AbstractC1258Mc0.g(this.e, (this.d.hashCode() + AbstractC1258Mc0.g(this.c, (this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // defpackage.YW1
    public final InterfaceC2877ad1 j(AbstractC4380gE1[] abstractC4380gE1Arr, InterfaceC3145bd1 interfaceC3145bd1, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return interfaceC3145bd1.q(i, i2, R50.O, new C4760hf0(iArr2, i3, i4, i5, abstractC4380gE1Arr, this, i2, interfaceC3145bd1, iArr));
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + ((Object) K10.b(this.c)) + ", crossAxisAlignment=" + this.d + ", crossAxisArrangementSpacing=" + ((Object) K10.b(this.e)) + ", maxItemsInMainAxis=" + this.f + ", maxLines=" + this.g + ", overflow=" + this.h + ')';
    }
}
