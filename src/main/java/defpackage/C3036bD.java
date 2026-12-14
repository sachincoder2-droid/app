package defpackage;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3036bD {
    public int a;
    public long b;
    public Object c;

    public /* synthetic */ C3036bD(long j, Object obj, int i) {
        this.c = obj;
        this.a = i;
        this.b = j;
    }

    public C4781hj1 a(OJ1 oj1, int i, int i2, InterfaceC0035Ai0 interfaceC0035Ai0) {
        Object next;
        EnumC4245fj1 enumC4245fj1;
        List listG = ((C0340Dg1) this.c).g(oj1, new C0236Cg1(this.a, 0L, this.b), 2000, interfaceC0035Ai0);
        ArrayList arrayListG = oj1.g();
        C0132Bg1 c0132Bg1 = (C0132Bg1) AbstractC6552oM.K(listG);
        int i3 = c0132Bg1 != null ? c0132Bg1.a : i;
        C0132Bg1 c0132Bg2 = (C0132Bg1) AbstractC6552oM.K(listG);
        int iA = N53.a(c0132Bg2 != null ? c0132Bg2.b : 0);
        Iterator it = listG.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C0132Bg1) next).a != i);
        C0132Bg1 c0132Bg3 = (C0132Bg1) next;
        int iA2 = iA - N53.a(c0132Bg3 != null ? c0132Bg3.b : iA);
        int i4 = iA2 < 0 ? 0 : iA2;
        int i5 = oj1.b;
        String strA = C7191qj1.A(oj1, i, arrayListG);
        C7592sE0 c7592sE0 = EnumC4245fj1.O;
        boolean z = i == i3;
        c7592sE0.getClass();
        if (z || i4 <= 15) {
            enumC4245fj1 = EnumC4245fj1.P;
        } else if (i4 <= 50) {
            enumC4245fj1 = EnumC4245fj1.Q;
        } else if (i4 <= 110) {
            enumC4245fj1 = EnumC4245fj1.R;
        } else {
            enumC4245fj1 = i4 <= 250 ? EnumC4245fj1.S : EnumC4245fj1.T;
        }
        EnumC4245fj1 enumC4245fj2 = enumC4245fj1;
        String strA2 = C7191qj1.A(oj1, i3, arrayListG);
        String strE = AbstractC4346g63.e(i3);
        if (i5 != 0) {
            iA = -iA;
        }
        return new C4781hj1(i2, i5, strA, enumC4245fj2, i4, strA2, strE, iA);
    }

    public C3036bD(int i, URL url, long j) {
        this.a = i;
        this.c = url;
        this.b = j;
    }
}
