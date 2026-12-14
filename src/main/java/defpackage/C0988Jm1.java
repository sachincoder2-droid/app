package defpackage;

/* JADX INFO: renamed from: Jm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0988Jm1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ float P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0988Jm1(float f) {
        super(1);
        this.P = f;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        long jA = AbstractC6923pj1.a(C2088Ub2.b(interfaceC2990b30.d()) / 2.0f, C2088Ub2.b(interfaceC2990b30.d()) / 2.0f);
        InterfaceC2990b30.d0(interfaceC2990b30, Qh3.b(1712330291), 0L, 0L, jA, null, 246);
        InterfaceC2990b30.d0(interfaceC2990b30, Qh3.b(861699327), 0L, 0L, jA, new C8279un2(interfaceC2990b30.C(1), 0.0f, 0, 0, null, 30), 230);
        float fD = C2088Ub2.d(interfaceC2990b30.d()) * 0.38f;
        float fD2 = ((C2088Ub2.d(interfaceC2990b30.d()) + fD) * this.P) + (-fD);
        EN0 en0 = new EN0(AbstractC6820pM.i(new C8427vM(C8427vM.g), new C8427vM(Qh3.d(4284134655L)), new C8427vM(Qh3.d(4294930392L))), null, R73.a(fD2, 0.0f), R73.a(fD2 + fD, 0.0f), 0);
        for (C5911ly1 c5911ly1 : AbstractC6820pM.i(new C5911ly1(Float.valueOf(6.0f), Float.valueOf(0.18f)), new C5911ly1(Float.valueOf(3.0f), Float.valueOf(0.35f)), new C5911ly1(Float.valueOf(0.0f), Float.valueOf(1.0f)))) {
            float fFloatValue = ((Number) c5911ly1.O).floatValue();
            float fFloatValue2 = ((Number) c5911ly1.P).floatValue();
            float f = 2 * fFloatValue;
            InterfaceC2990b30.o0(interfaceC2990b30, en0, R73.a(fD2 - fFloatValue, -fFloatValue), AbstractC4986iW.a(fD + f, C2088Ub2.b(interfaceC2990b30.d()) + f), AbstractC6923pj1.a((C2088Ub2.b(interfaceC2990b30.d()) / 2.0f) + fFloatValue, (C2088Ub2.b(interfaceC2990b30.d()) / 2.0f) + fFloatValue), fFloatValue2, null, 224);
        }
        return UG2.a;
    }
}
