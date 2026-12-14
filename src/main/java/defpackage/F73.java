package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class F73 {
    public static C6986pz0 a;

    public static final void a(Set set, InterfaceC0035Ai0 interfaceC0035Ai0, C2602Za0 c2602Za0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-628246941);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(108578995);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(null, h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(108581127, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(set, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(108582850, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h("", h53);
            c7639sQ.l0(objI2);
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, new C1147La0(null, interfaceC6123mk1, context), UG2.a);
        Q93.a(interfaceC0035Ai0, ZF2.m(1975956763, c7639sQ, new C1354Na0(c2602Za0, interfaceC6123mk2, 0)), null, ZF2.m(358516313, c7639sQ, new C5933m3(9, interfaceC0035Ai0)), null, AbstractC9239yO.c, ZF2.m(79839286, c7639sQ, new C1874Sa0((InterfaceC6123mk1) objI2, interfaceC6123mk1, interfaceC6123mk2, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 3) & 14) | 1772592, 0, 16276);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) set, interfaceC0035Ai0, (InterfaceC0347Di0) c2602Za0, i, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x019d  */
    public static final void b(KZ0 kz0, XZ0 xz0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        boolean z2;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        c7639sQ.d0(-274128715);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(kz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(xz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            ((DQ) objQ).getClass();
            c7639sQ.b0(-124765583);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = C0835Ia0.b.m(applicationContext);
                c7639sQ.l0(objQ2);
            }
            C0835Ia0 c0835Ia0 = (C0835Ia0) objQ2;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C0939Ja0.d, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(AbstractC6078mb0.f, c7639sQ);
            c7639sQ.b0(-124759689);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(null, h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ3;
            Object objI = AbstractC9355yo2.i(-124757651, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-124756020, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI2;
            Object objI3 = AbstractC9355yo2.i(-124752901, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-124750707, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-124748948, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = R03.d(0);
                c7639sQ.l0(objI5);
            }
            C8322uy1 c8322uy2 = (C8322uy1) objI5;
            c7639sQ.r(false);
            A03.f((InterfaceC5008ib0) interfaceC6123mk1F.getValue(), Integer.valueOf(c8322uy1.h()), new C2394Xa0(null, interfaceC6123mk3, interfaceC6123mk4, c8322uy2, applicationContext), c7639sQ);
            c0835Ia0.getClass();
            List listI = AbstractC6820pM.i(EnumC0523Fa0.SETTINGS, EnumC0523Fa0.CHATS, EnumC0523Fa0.MEMORIES);
            boolean zIsEmpty = listI.isEmpty();
            SharedPreferences sharedPreferences = c0835Ia0.a;
            if (zIsEmpty) {
                z = false;
                if (!sharedPreferences.getBoolean("app_lock_on", false)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                Iterator it = listI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z = false;
                        if (sharedPreferences.getBoolean("lock_" + ((EnumC0523Fa0) it.next()).O, false)) {
                        }
                    } else {
                        z = false;
                        if (!sharedPreferences.getBoolean("app_lock_on", false)) {
                            z2 = false;
                        }
                    }
                    z2 = true;
                }
            }
            if (((Boolean) c7639sQ.l(AbstractC6877pa0.a)).booleanValue()) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C1978Ta0(kz0, xz0, interfaceC0139Bi0, i, 1);
                    return;
                }
                return;
            }
            c7639sQ.b0(-124720058);
            if (z2 && !C0939Ja0.a.b("settings") && ((Number) interfaceC6123mk1B.getValue()).intValue() >= 0) {
                AbstractC0419Ea0.a(AbstractC5952m63.i(R.string.settings_safety_flset_what_settings, c7639sQ), "settings", BQ.s0, kz0, null, AbstractC5952m63.i(R.string.settings_safety_flset_confirm_heading, c7639sQ), null, null, c7639sQ, ((i2 << 9) & 7168) | 432, 208);
                c7639sQ.r(false);
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C1978Ta0(kz0, xz0, interfaceC0139Bi0, i, 2);
                    return;
                }
                return;
            }
            c7639sQ.r(z);
            boolean z3 = z;
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1409105749, c7639sQ, new A3(interfaceC0139Bi0, interfaceC6123mk4, interfaceC6123mk3, c0835Ia0, c8322uy1, interfaceC6123mk5, applicationContext, interfaceC6123mk6, context, xz0, c8322uy2)), c7639sQ, 196608, 31);
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) interfaceC6123mk5.getValue();
            c7639sQ.b0(-124390816);
            if (interfaceC0035Ai0 != null) {
                c7639sQ.b0(-2060705441);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    interfaceC6123mk2 = interfaceC6123mk5;
                    objQ4 = new C7879tJ(interfaceC6123mk2, 22);
                    c7639sQ.l0(objQ4);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk5;
                }
                c7639sQ.r(z3);
                Z93.a((InterfaceC0035Ai0) objQ4, new WZ(3), ZF2.m(694881259, c7639sQ, new C7272r3(interfaceC0035Ai0, interfaceC6123mk2, 1)), c7639sQ, 438, 0);
            }
            c7639sQ.r(z3);
            if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                Set setA = c0835Ia0.a();
                c7639sQ.b0(-124369665);
                Object objQ5 = c7639sQ.Q();
                if (objQ5 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk6;
                    objQ5 = new C7879tJ(interfaceC6123mk1, 24);
                    c7639sQ.l0(objQ5);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk6;
                }
                c7639sQ.r(z3);
                a(setA, (InterfaceC0035Ai0) objQ5, new C2602Za0(c0835Ia0, interfaceC6123mk1, c8322uy1), c7639sQ, 56);
            }
        }
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C1978Ta0(kz0, xz0, interfaceC0139Bi0, i, 0);
        }
    }

    public static final void c(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(i);
    }

    public static final Set d(Context context) {
        Object nu1;
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 131072);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listQueryIntentActivities, 10));
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            nu1 = AbstractC6552oM.t0(arrayList);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = V50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return (Set) nu1;
    }

    public static int e(byte[] bArr, int i, D23 d23) {
        int iM = m(bArr, i, d23);
        int i2 = d23.a;
        if (i2 < 0) {
            throw new C6746p43("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iM) {
            throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            d23.c = X23.P;
            return iM;
        }
        d23.c = X23.s(bArr, iM, i2);
        return iM + i2;
    }

    public static int f(int i, byte[] bArr, int i2, int i3, P33 p33, T33 t33, D23 d23) {
        C33 c33 = p33.zzb;
        t33.getClass();
        throw null;
    }

    public static int g(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int h(T53 t53, byte[] bArr, int i, int i2, int i3, D23 d23) {
        Object objE = t53.e();
        int iQ = q(objE, t53, bArr, i, i2, i3, d23);
        t53.a(objE);
        d23.c = objE;
        return iQ;
    }

    public static int i(T53 t53, int i, byte[] bArr, int i2, int i3, InterfaceC5138j43 interfaceC5138j43, D23 d23) {
        Object objE = t53.e();
        int iR = r(objE, t53, bArr, i2, i3, d23);
        t53.a(objE);
        d23.c = objE;
        interfaceC5138j43.add(objE);
        while (iR < i3) {
            int iM = m(bArr, iR, d23);
            if (i != d23.a) {
                break;
            }
            Object objE2 = t53.e();
            int iR2 = r(objE2, t53, bArr, iM, i3, d23);
            t53.a(objE2);
            d23.c = objE2;
            interfaceC5138j43.add(objE2);
            iR = iR2;
        }
        return iR;
    }

    public static int j(byte[] bArr, int i, InterfaceC5138j43 interfaceC5138j43, D23 d23) {
        Y33 y33 = (Y33) interfaceC5138j43;
        int iM = m(bArr, i, d23);
        int i2 = d23.a + iM;
        while (iM < i2) {
            iM = m(bArr, iM, d23);
            y33.h(d23.a);
        }
        if (iM == i2) {
            return iM;
        }
        throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int k(byte[] bArr, int i, D23 d23) {
        int iM = m(bArr, i, d23);
        int i2 = d23.a;
        if (i2 < 0) {
            throw new C6746p43("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            d23.c = "";
            return iM;
        }
        d23.c = new String(bArr, iM, i2, AbstractC5674l43.a);
        return iM + i2;
    }

    public static int l(int i, byte[] bArr, int i2, int i3, B63 b63, D23 d23) {
        if ((i >>> 3) == 0) {
            throw new C6746p43("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iP = p(bArr, i2, d23);
            b63.c(i, Long.valueOf(d23.b));
            return iP;
        }
        if (i4 == 1) {
            b63.c(i, Long.valueOf(t(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM = m(bArr, i2, d23);
            int i5 = d23.a;
            if (i5 < 0) {
                throw new C6746p43("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iM) {
                throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                b63.c(i, X23.P);
            } else {
                b63.c(i, X23.s(bArr, iM, i5));
            }
            return iM + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new C6746p43("Protocol message contained an invalid tag (zero).");
            }
            b63.c(i, Integer.valueOf(g(i2, bArr)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        B63 b63B = B63.b();
        int i7 = d23.e + 1;
        d23.e = i7;
        if (i7 >= 100) {
            throw new C6746p43("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (i2 < i3) {
            int iM2 = m(bArr, i2, d23);
            i8 = d23.a;
            if (i8 == i6) {
                i2 = iM2;
                break;
            }
            i2 = l(i8, bArr, iM2, i3, b63B, d23);
        }
        d23.e--;
        if (i2 > i3 || i8 != i6) {
            throw new C6746p43("Failed to parse the message.");
        }
        b63.c(i, b63B);
        return i2;
    }

    public static int m(byte[] bArr, int i, D23 d23) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return n(b, bArr, i2, d23);
        }
        d23.a = b;
        return i2;
    }

    public static int n(int i, byte[] bArr, int i2, D23 d23) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            d23.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            d23.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            d23.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            d23.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                d23.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int o(int i, byte[] bArr, int i2, int i3, InterfaceC5138j43 interfaceC5138j43, D23 d23) {
        Y33 y33 = (Y33) interfaceC5138j43;
        int iM = m(bArr, i2, d23);
        y33.h(d23.a);
        while (iM < i3) {
            int iM2 = m(bArr, iM, d23);
            if (i != d23.a) {
                break;
            }
            iM = m(bArr, iM2, d23);
            y33.h(d23.a);
        }
        return iM;
    }

    public static int p(byte[] bArr, int i, D23 d23) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            d23.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        d23.b = j2;
        return i3;
    }

    public static int q(Object obj, T53 t53, byte[] bArr, int i, int i2, int i3, D23 d23) {
        C4609h53 c4609h53 = (C4609h53) t53;
        int i4 = d23.e + 1;
        d23.e = i4;
        if (i4 >= 100) {
            throw new C6746p43("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iT = c4609h53.t(obj, bArr, i, i2, i3, d23);
        d23.e--;
        d23.c = obj;
        return iT;
    }

    public static int r(Object obj, T53 t53, byte[] bArr, int i, int i2, D23 d23) {
        int iN = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iN = n(i3, bArr, iN, d23);
            i3 = d23.a;
        }
        int i4 = iN;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new C6746p43("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = d23.e + 1;
        d23.e = i5;
        if (i5 >= 100) {
            throw new C6746p43("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i6 = i3 + i4;
        t53.f(obj, bArr, i4, i6, d23);
        d23.e--;
        d23.c = obj;
        return i6;
    }

    public static int s(int i, byte[] bArr, int i2, int i3, D23 d23) {
        if ((i >>> 3) == 0) {
            throw new C6746p43("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return p(bArr, i2, d23);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m(bArr, i2, d23) + d23.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new C6746p43("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = m(bArr, i2, d23);
            i6 = d23.a;
            if (i6 == i5) {
                break;
            }
            i2 = s(i6, bArr, i2, i3, d23);
        }
        if (i2 > i3 || i6 != i5) {
            throw new C6746p43("Failed to parse the message.");
        }
        return i2;
    }

    public static long t(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
