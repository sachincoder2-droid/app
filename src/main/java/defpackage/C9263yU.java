package defpackage;

import androidx.compose.ui.focus.b;
import java.util.List;

/* JADX INFO: renamed from: yU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9263yU extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3875eM0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9263yU(C3875eM0 c3875eM0, int i) {
        super(1);
        this.P = i;
        this.Q = c3875eM0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        UG2 ug2;
        InterfaceC0141Bi2 interfaceC0141Bi2;
        boolean z = false;
        Object obj2 = null;
        UG2 ug3 = UG2.a;
        C3875eM0 c3875eM0 = this.Q;
        switch (this.P) {
            case 0:
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) obj;
                HA2 ha2D = c3875eM0.d();
                if (ha2D != null) {
                    ha2D.c = interfaceC7876tI0;
                }
                return ug3;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c3875eM0.q.setValue(bool);
                return ug3;
            case 2:
                List list = (List) obj;
                if (c3875eM0.d() != null) {
                    list.add(c3875eM0.d().a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                C0950Jd c0950Jd = (C0950Jd) obj;
                AA2 aa2 = c3875eM0.e;
                C9263yU c9263yU = c3875eM0.t;
                if (aa2 != null) {
                    C6775pA2 c6775pA2S = c3875eM0.d.s(AbstractC6820pM.i(new C8743wY(), new XM(c0950Jd, 1)));
                    aa2.a(null, c6775pA2S);
                    c9263yU.k(c6775pA2S);
                    obj2 = ug3;
                }
                if (obj2 == null) {
                    String str = c0950Jd.O;
                    int length = str.length();
                    c9263yU.k(new C6775pA2(Pa3.b(length, length), 4, str));
                }
                return Boolean.TRUE;
            case 4:
                int i = ((C8325uz0) obj).a;
                C8672wG0 c8672wG0 = c3875eM0.r;
                c8672wG0.getClass();
                if (C8325uz0.a(i, 7)) {
                    C8940xG0 c8940xG0 = c8672wG0.b;
                    if (c8940xG0 == null) {
                        c8940xG0 = null;
                    }
                    interfaceC0139Bi0 = c8940xG0.a;
                } else if (C8325uz0.a(i, 2)) {
                    C8940xG0 c8940xG1 = c8672wG0.b;
                    if (c8940xG1 == null) {
                        c8940xG1 = null;
                    }
                    interfaceC0139Bi0 = c8940xG1.b;
                } else if (C8325uz0.a(i, 6)) {
                    C8940xG0 c8940xG2 = c8672wG0.b;
                    if (c8940xG2 == null) {
                        c8940xG2 = null;
                    }
                    interfaceC0139Bi0 = c8940xG2.c;
                } else if (C8325uz0.a(i, 5)) {
                    C8940xG0 c8940xG3 = c8672wG0.b;
                    if (c8940xG3 == null) {
                        c8940xG3 = null;
                    }
                    interfaceC0139Bi0 = c8940xG3.d;
                } else if (C8325uz0.a(i, 3)) {
                    C8940xG0 c8940xG4 = c8672wG0.b;
                    if (c8940xG4 == null) {
                        c8940xG4 = null;
                    }
                    interfaceC0139Bi0 = c8940xG4.e;
                } else if (C8325uz0.a(i, 4)) {
                    C8940xG0 c8940xG5 = c8672wG0.b;
                    if (c8940xG5 == null) {
                        c8940xG5 = null;
                    }
                    interfaceC0139Bi0 = c8940xG5.f;
                } else {
                    if (!(C8325uz0.a(i, 1) ? true : C8325uz0.a(i, 0))) {
                        throw new IllegalStateException("invalid ImeAction".toString());
                    }
                    interfaceC0139Bi0 = null;
                }
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(c8672wG0);
                    ug2 = ug3;
                } else {
                    ug2 = null;
                }
                if (ug2 == null) {
                    if (C8325uz0.a(i, 6)) {
                        InterfaceC9045xf0 interfaceC9045xf0 = c8672wG0.c;
                        ((b) (interfaceC9045xf0 != null ? interfaceC9045xf0 : null)).d(1);
                    } else if (C8325uz0.a(i, 5)) {
                        InterfaceC9045xf0 interfaceC9045xf1 = c8672wG0.c;
                        ((b) (interfaceC9045xf1 != null ? interfaceC9045xf1 : null)).d(2);
                    } else if (C8325uz0.a(i, 7) && (interfaceC0141Bi2 = c8672wG0.a) != null) {
                        ((C7671sY) interfaceC0141Bi2).a();
                    }
                }
                return ug3;
            default:
                C6775pA2 c6775pA2 = (C6775pA2) obj;
                String str2 = c6775pA2.a.O;
                C0950Jd c0950Jd2 = c3875eM0.j;
                if (!AbstractC2894ag3.b(str2, c0950Jd2 != null ? c0950Jd2.O : null)) {
                    c3875eM0.k.setValue(EnumC6410np0.O);
                }
                long j = SA2.b;
                c3875eM0.g(j);
                c3875eM0.f(j);
                c3875eM0.s.k(c6775pA2);
                BO1 bo1 = c3875eM0.b;
                C8979xQ c8979xQ = bo1.b;
                if (c8979xQ != null) {
                    c8979xQ.q(bo1, null);
                }
                return ug3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9263yU(C3875eM0 c3875eM0, C5137j42 c5137j42) {
        super(1);
        this.P = 3;
        this.Q = c3875eM0;
    }
}
