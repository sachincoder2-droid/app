package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: oz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6718oz0 implements InterfaceC7659sV, EN, InterfaceC4601h40, InterfaceC2467Xs1 {
    public static int b(ZR0 zr0, int i) {
        if (i < 0 || i >= 51) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return ((zr0.ordinal() * 13) + i) % 52;
    }

    public static final void c(StringBuilder sb, String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(string);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v5 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    public static final float d(float f) {
        float f2 = -3.0f;
        if (f < -3.0f) {
            f = f2;
        } else {
            f2 = 3.0f;
            if (f > 3.0f) {
                f = f2;
            }
        }
        float f3 = f * f;
        return ((f3 + 27.0f) * f) / ((f3 * 9.0f) + 27.0f);
    }

    public static ArrayList e(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FM1) obj) != FM1.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((FM1) it.next()).O);
        }
        return arrayList2;
    }

    public static List f(int i) {
        if (i == 2) {
            return AbstractC6820pM.i(ZR0.RED, ZR0.YELLOW);
        }
        if (i == 3) {
            return AbstractC6820pM.i(ZR0.RED, ZR0.GREEN, ZR0.YELLOW);
        }
        if (i == 4) {
            return AbstractC6552oM.q0(ZR0.W);
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("players ", i));
    }

    public static byte[] g(List list) {
        C0702Gt c0702Gt = new C0702Gt();
        for (String str : e(list)) {
            c0702Gt.f0(str.length());
            c0702Gt.u0(0, str, str.length());
        }
        return c0702Gt.H(c0702Gt.P);
    }

    public static C1192Ll1 i(Context context, AbstractC2439Xl1 abstractC2439Xl1, Bundle bundle, EnumC3344cN0 enumC3344cN0, C1711Ql1 c1711Ql1) {
        return new C1192Ll1(context, abstractC2439Xl1, bundle, enumC3344cN0, c1711Ql1, UUID.randomUUID().toString(), null);
    }

    public static boolean k() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean l(String str) {
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.X("~", AbstractC5868ln2.s0(str).toString())).toString();
        if (string.length() == 0) {
            return false;
        }
        int length = string.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = string.charAt(i2);
            if (Character.isDigit(cCharAt)) {
                i++;
            } else if (cCharAt != '+' && cCharAt != '-' && cCharAt != ' ' && cCharAt != '(' && cCharAt != ')' && cCharAt != '.') {
                return false;
            }
        }
        return i >= 7;
    }

    public static String n(String str, String str2) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0 || AbstractC5868ln2.x(string, str2, true) || AbstractC5868ln2.x(string, "माया", false)) {
            return "ek contact";
        }
        return l(string) ? "ek anjaan number" : string;
    }

    public static String o(String str, String str2) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            String str3 = (String) obj;
            if (!AbstractC5868ln2.x(str3, str2, true) && !AbstractC5868ln2.x(str3, "माया", false)) {
                arrayList.add(obj);
            }
        }
        return AbstractC5868ln2.s0(AbstractC6552oM.Q(arrayList, " ", null, null, null, 62)).toString();
    }

    public static FT0 p(int i) {
        Set set = FT0.g;
        if (2 > i || i >= 5 || i <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int[][] iArr = new int[i][];
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr2 = new int[4];
            for (int i3 = 0; i3 < 4; i3++) {
                iArr2[i3] = -1;
            }
            iArr[i2] = iArr2;
        }
        return new FT0(i, iArr, 0, 0, -1, V50.O);
    }

    public static Integer q(int i, int i2) {
        int i3;
        if (i == -1) {
            return i2 == 6 ? 0 : null;
        }
        if (i != 56 && (i3 = i + i2) <= 56) {
            return Integer.valueOf(i3);
        }
        return null;
    }

    public static long r() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }

    @Override // defpackage.InterfaceC4601h40
    public I30 a(Context context, String str, InterfaceC4333g40 interfaceC4333g40) {
        I30 i30 = new I30();
        int iE = interfaceC4333g40.e(context, str, true);
        i30.b = iE;
        if (iE != 0) {
            i30.c = 1;
        } else {
            int iD = interfaceC4333g40.d(context, str);
            i30.a = iD;
            if (iD != 0) {
                i30.c = -1;
            }
        }
        return i30;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return new C1799Rh1(0);
    }

    public C5746lL1 j(Context context) {
        C5746lL1 c5746lL1 = C5746lL1.g;
        if (c5746lL1 == null) {
            synchronized (this) {
                c5746lL1 = C5746lL1.g;
                if (c5746lL1 == null) {
                    c5746lL1 = new C5746lL1(context.getApplicationContext(), 0);
                    C5746lL1.g = c5746lL1;
                }
            }
        }
        return c5746lL1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(Context context, String str, String str2, GB2 gb2, InterfaceC4174fU interfaceC4174fU) {
        C0404Dw1 c0404Dw1;
        C8486va2 c8486va2;
        Object nu1;
        if (interfaceC4174fU instanceof C0404Dw1) {
            c0404Dw1 = (C0404Dw1) interfaceC4174fU;
            int i = c0404Dw1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0404Dw1.X = i - Integer.MIN_VALUE;
            } else {
                c0404Dw1 = new C0404Dw1(this, interfaceC4174fU);
            }
        } else {
            c0404Dw1 = new C0404Dw1(this, interfaceC4174fU);
        }
        Object objA = c0404Dw1.V;
        XU xu = XU.O;
        int i2 = c0404Dw1.X;
        if (i2 == 0) {
            Gg3.i(objA);
            C3456cn c3456cn = C3456cn.a;
            c0404Dw1.getClass();
            c0404Dw1.R = context;
            c0404Dw1.S = str;
            c0404Dw1.T = str2;
            c0404Dw1.U = gb2;
            c0404Dw1.X = 1;
            objA = c3456cn.a(context, c0404Dw1);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gb2 = c0404Dw1.U;
            str2 = c0404Dw1.T;
            str = c0404Dw1.S;
            context = c0404Dw1.R;
            Gg3.i(objA);
        }
        List list = (List) objA;
        C2129Um c2129Um = C2129Um.a;
        Iterator it = C2129Um.c(list, str, str2, gb2).iterator();
        while (true) {
            if (!it.hasNext()) {
                c8486va2 = null;
                break;
            }
            C3724dn c3724dn = (C3724dn) it.next();
            LinkedHashSet linkedHashSetD = AbstractC7740sn.d(context, c3724dn);
            if (AbstractC7740sn.e(linkedHashSetD)) {
                c8486va2 = new C8486va2(c3724dn, linkedHashSetD);
                break;
            }
        }
        if (str == null) {
            str = "(default)";
        } else {
            if (AbstractC8011tn2.o(str)) {
                str = null;
            }
            if (str == null) {
                str = "(default)";
            }
        }
        String lowerCase = gb2.name().toLowerCase(Locale.ROOT);
        if (c8486va2 == null) {
            File file = AbstractC3806e6.a;
            int size = list.size();
            StringBuilder sbN = AbstractC0094Ax.n("AVATAR overlay -> orb: nobody to show wanted=", str, " persona=", str2, " tier=");
            sbN.append(lowerCase);
            sbN.append(" catalog=");
            sbN.append(size);
            AbstractC3806e6.c(sbN.toString());
        } else {
            try {
                nu1 = AbstractC8280uo.c(context);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = EnumC8012to.R;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            EnumC8012to enumC8012to = (EnumC8012to) nu1;
            String strConcat = enumC8012to == EnumC8012to.O ? "" : " bg_start=".concat(enumC8012to.name().toLowerCase(Locale.ROOT));
            File file2 = AbstractC3806e6.a;
            String str3 = c8486va2.a.a;
            int size2 = c8486va2.b.size();
            StringBuilder sbN2 = AbstractC0094Ax.n("AVATAR overlay shown=", str3, " wanted=", str, " clips=");
            AbstractC0094Ax.s(size2, " persona=", str2, " tier=", sbN2);
            AbstractC0094Ax.z(sbN2, lowerCase, strConcat);
        }
        return c8486va2;
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
    }
}
