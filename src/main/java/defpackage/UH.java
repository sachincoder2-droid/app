package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class UH extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UH(boolean z, int i) {
        super(1);
        this.P = i;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float fC = C2088Ub2.c(interfaceC2990b30.d()) / 2.0f;
                boolean z = this.Q;
                interfaceC2990b30.G(Qh3.b(z ? 776329362 : 788500677), interfaceC2990b30.C(3) + fC, (120 & 4) != 0 ? interfaceC2990b30.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                C5911ly1[] c5911ly1Arr = {new C5911ly1(Float.valueOf(0.0f), new C8427vM(Qh3.d(z ? 4290314201L : 4294956777L))), new C5911ly1(Float.valueOf(0.6f), new C8427vM(Qh3.d(z ? 4282767506L : 4294938821L))), new C5911ly1(Float.valueOf(1.0f), new C8427vM(Qh3.d(z ? 4280526951L : 4292894874L)))};
                long jA = R73.a(C2088Ub2.d(interfaceC2990b30.d()) * 0.35f, C2088Ub2.b(interfaceC2990b30.d()) * 0.35f);
                float fC2 = C2088Ub2.c(interfaceC2990b30.d());
                ArrayList arrayList = new ArrayList(3);
                for (int i = 0; i < 3; i++) {
                    arrayList.add(new C8427vM(((C8427vM) c5911ly1Arr[i].P).a));
                }
                ArrayList arrayList2 = new ArrayList(3);
                for (int i2 = 0; i2 < 3; i2++) {
                    arrayList2.add(Float.valueOf(((Number) c5911ly1Arr[i2].O).floatValue()));
                }
                InterfaceC2990b30.W(interfaceC2990b30, new KN1(arrayList, arrayList2, jA, fC2, 0), fC, 0L, 124);
                return UG2.a;
            case 1:
                C7409rZ1 c7409rZ1 = (C7409rZ1) obj;
                return C7409rZ1.a(c7409rZ1, 0L, 0L, System.currentTimeMillis(), c7409rZ1.h + 1, this.Q ? "voice-only: phone ki awaaz se bulaya" : "voice-only: speaker chup tha, sirf notification", 0L, 0L, 0L, false, false, 0, 0, 124991);
            case 2:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                if (this.Q) {
                    interfaceC2990b31.G(C8427vM.b(0.22f, AbstractC7766st1.e), C2088Ub2.c(interfaceC2990b31.d()), (120 & 4) != 0 ? interfaceC2990b31.b0() : 0L, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                }
                return UG2.a;
            case 3:
                return C5286jd2.a((C5286jd2) obj, null, null, null, null, null, null, false, 0, this.Q, null, null, null, 0L, 31743);
            default:
                return C5286jd2.a((C5286jd2) obj, null, null, null, null, null, null, true, 0, this.Q, null, null, null, 0L, 31487);
        }
    }
}
