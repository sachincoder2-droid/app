package defpackage;

import androidx.security.crypto.MasterKey;
import java.time.ZoneId;
import java.util.Map;

/* JADX INFO: renamed from: mh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6111mh3 {
    public static final void a(Object obj, int i, ZJ0 zj0, JN jn, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-2079116560);
        if ((i2 & 6) == 0) {
            i3 = (c7639sQ.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c7639sQ.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c7639sQ.i(zj0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean zG = c7639sQ.g(obj) | c7639sQ.g(zj0);
            Object objQ = c7639sQ.Q();
            Object obj2 = C6300nQ.a;
            if (zG || objQ == obj2) {
                objQ = new YJ0(obj, zj0);
                c7639sQ.l0(objQ);
            }
            YJ0 yj0 = (YJ0) objQ;
            C8322uy1 c8322uy1 = yj0.c;
            C9126xy1 c9126xy1 = yj0.e;
            C9126xy1 c9126xy2 = yj0.f;
            c8322uy1.i(i);
            GM1 gm1 = AbstractC3577dE1.a;
            YJ0 yj1 = (YJ0) c7639sQ.l(gm1);
            AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
            InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
            AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
            try {
                if (yj1 != ((YJ0) c9126xy2.getValue())) {
                    c9126xy2.setValue(yj1);
                    if (yj0.d.h() > 0) {
                        YJ0 yj2 = (YJ0) c9126xy1.getValue();
                        if (yj2 != null) {
                            yj2.c();
                        }
                        if (yj1 != null) {
                            yj1.b();
                        } else {
                            yj1 = null;
                        }
                        c9126xy1.setValue(yj1);
                    }
                }
                E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                boolean zG2 = c7639sQ.g(yj0);
                Object objQ2 = c7639sQ.Q();
                if (zG2 || objQ2 == obj2) {
                    objQ2 = new C2650Zm0(yj0, 15);
                    c7639sQ.l0(objQ2);
                }
                A03.a(yj0, (InterfaceC0139Bi0) objQ2, c7639sQ);
                AbstractC4242fi3.a(gm1.a(yj0), jn, c7639sQ, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                throw th;
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va(obj, i, zj0, jn, i2, 7);
        }
    }

    public static boolean b(C5728lH c5728lH, EnumC5192jH enumC5192jH) {
        int iOrdinal = c5728lH.d.ordinal();
        if (iOrdinal == 0) {
            return c(enumC5192jH, c5728lH.c);
        }
        EnumC5192jH enumC5192jH2 = EnumC5192jH.d0;
        EnumC5192jH enumC5192jH3 = EnumC5192jH.O;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 6) {
                    if (iOrdinal != 9) {
                        return false;
                    }
                    if (enumC5192jH != enumC5192jH2) {
                        if (!C6800pH.j.contains(c5728lH.b)) {
                            return false;
                        }
                        if (enumC5192jH != enumC5192jH3 && enumC5192jH != EnumC5192jH.X && enumC5192jH != EnumC5192jH.e0) {
                            return false;
                        }
                    }
                } else if (enumC5192jH != enumC5192jH3) {
                    return false;
                }
            } else if (enumC5192jH != EnumC5192jH.b0) {
                return false;
            }
        } else if (enumC5192jH != EnumC5192jH.W && enumC5192jH != enumC5192jH3 && enumC5192jH != enumC5192jH2) {
            return false;
        }
        return true;
    }

    public static boolean c(EnumC5192jH enumC5192jH, EnumC5192jH enumC5192jH2) {
        EnumC5192jH enumC5192jH3 = EnumC5192jH.e0;
        if (enumC5192jH == enumC5192jH3 || enumC5192jH2 == enumC5192jH3) {
            return true;
        }
        if (enumC5192jH == EnumC5192jH.O) {
            if (enumC5192jH2 != EnumC5192jH.d0) {
                return true;
            }
        } else {
            if (enumC5192jH == enumC5192jH2) {
                return true;
            }
            if (enumC5192jH == EnumC5192jH.P) {
                return enumC5192jH2.a();
            }
            if (!enumC5192jH2.a()) {
                return C6800pH.l.contains(new C5911ly1(enumC5192jH, enumC5192jH2));
            }
        }
        return false;
    }

    public static String d(UY1 uy1, long j, ZoneId zoneId) {
        String strG;
        Long l = uy1.d;
        if (l == null || (strG = AbstractC5534kZ1.g(l.longValue(), j, zoneId)) == null) {
            strG = "abhi koi alarm nahi laga";
        }
        long j2 = uy1.e;
        String strE = j2 > 0 ? AbstractC6079mb1.e(" (", AbstractC5534kZ1.e(j2), ")") : "";
        int iC = AbstractC0094Ax.C(uy1.b);
        String str = uy1.c;
        if (iC == 0) {
            StringBuilder sbN = AbstractC0094Ax.n("• ", strG, strE, " — reminder: \"", str);
            sbN.append("\"");
            return sbN.toString();
        }
        long j3 = uy1.a;
        if (iC == 1) {
            return AbstractC1329Mu.i(" — kaam: \"", str, "\"", AbstractC0094Ax.n("• id ", AbstractC5868ln2.U(String.valueOf(j3 % 10000), 4, '0'), ": ", strG, strE));
        }
        if (iC != 2) {
            throw new C6288nN();
        }
        return NK.h(AbstractC0094Ax.n("• id ", AbstractC5868ln2.U(String.valueOf(j3 % 10000), 4, '0'), ": ", strG, strE), " — wake-up call", AbstractC8011tn2.o(str) ^ true ? AbstractC6079mb1.e(": \"", str, "\"") : "");
    }

    public static String e(UY1 uy1) {
        long j = uy1.e;
        return j > 0 ? AbstractC1329Mu.h(", ", AbstractC5534kZ1.e(j)) : "";
    }

    public static UY1 f(C7409rZ1 c7409rZ1, long j) {
        boolean z = c7409rZ1.m;
        Long lA = null;
        if (!z) {
            return null;
        }
        int i = c7409rZ1.b == EnumC7142qZ1.WAKEUP ? 3 : 2;
        if (z && (c7409rZ1.j <= 0 || c7409rZ1.b())) {
            long j2 = c7409rZ1.d;
            if (j2 > j) {
                lA = Long.valueOf(j2);
            } else if (c7409rZ1.b()) {
                Map map = AbstractC5534kZ1.a;
                lA = AbstractC5534kZ1.a(c7409rZ1.d, c7409rZ1.e, j);
            } else if (j - j2 <= 1800000) {
                lA = Long.valueOf(j);
            }
        }
        return new UY1(c7409rZ1.a, i, c7409rZ1.c, lA, c7409rZ1.e);
    }

    public static void g(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws C6746p43 {
        if (!k(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !k(b3) && !k(b4)) {
                int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw new C6746p43("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
  0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static void h(byte b, byte b2, byte b3, char[] cArr, int i) throws C6746p43 {
        if (!k(b2)) {
            if (b != -32) {
                if (b != -19) {
                    if (!k(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                } else if (b2 < -96) {
                    b = -19;
                    if (!k(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            } else if (b2 >= -96) {
                b = -32;
                if (b != -19) {
                    if (!k(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                } else if (b2 < -96) {
                    b = -19;
                    if (!k(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            }
        }
        throw new C6746p43("Protocol message had invalid UTF-8.");
    }

    public static void i(byte b, byte b2, char[] cArr, int i) throws C6746p43 {
        if (b < -62 || k(b2)) {
            throw new C6746p43("Protocol message had invalid UTF-8.");
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    public static /* bridge */ /* synthetic */ boolean j(byte b) {
        return b >= 0;
    }

    public static boolean k(byte b) {
        return b > -65;
    }
}
