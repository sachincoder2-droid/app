package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class U73 {
    public static void a(C0068Aq1 c0068Aq1, InterfaceC6289nN0 interfaceC6289nN0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C5537ka0 c5537ka0 = new C5537ka0(interfaceC0139Bi0, true);
        if (interfaceC6289nN0 != null) {
            c0068Aq1.a(interfaceC6289nN0, c5537ka0);
        } else {
            c0068Aq1.b(c5537ka0);
        }
    }

    public static C4820ht0 b(C2231Vl1 c2231Vl1, String str, String str2, byte[] bArr, String str3, Map map, int i) throws C2927ao1 {
        String str4;
        if ((i & 4) != 0) {
            bArr = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            map = R50.O;
        }
        Boolean bool = Boolean.FALSE;
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) c2231Vl1.R;
        String str5 = (String) interfaceC0139Bi0.k(bool);
        if (str5 == null) {
            throw new C2927ao1("not linked");
        }
        C4820ht0 c4820ht0S = c2231Vl1.s(str, str2, bArr, str3, map, str5);
        return (c4820ht0S.a == 401 && (str4 = (String) interfaceC0139Bi0.k(Boolean.TRUE)) != null) ? c2231Vl1.s(str, str2, bArr, str3, map, str4) : c4820ht0S;
    }

    public static void c(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            sbK.append(i3);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
