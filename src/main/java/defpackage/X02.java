package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class X02 implements InterfaceC6462o12 {
    public static final YJ1 i;
    public final C8322uy1 a;
    public float e;
    public final C8322uy1 b = R03.d(0);
    public final C1703Qj1 c = new C1703Qj1();
    public final C8322uy1 d = R03.d(Reader.READ_DONE);
    public final GX f = new GX(new C8006tm1(this, 20));
    public final RY g = T03.d(new W02(this, 1));
    public final RY h = T03.d(new W02(this, 0));

    static {
        C3924eY1 c3924eY1 = C3924eY1.b0;
        C7677sZ1 c7677sZ1 = C7677sZ1.c0;
        YJ1 yj1 = AbstractC3389cY1.a;
        i = new YJ1(16, c3924eY1, c7677sZ1);
    }

    public X02(int i2) {
        this.a = R03.d(i2);
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean a() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean b() {
        return this.f.b();
    }

    @Override // defpackage.InterfaceC6462o12
    public final Object c(EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        Object objC = this.f.c(enumC8802wk1, interfaceC0555Fi0, interfaceC4174fU);
        return objC == XU.O ? objC : UG2.a;
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean d() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final float e(float f) {
        return this.f.e(f);
    }

    public final int f() {
        return this.d.h();
    }

    public final int g() {
        return this.a.h();
    }
}
