package defpackage;

import androidx.compose.foundation.a;
import androidx.security.crypto.MasterKey;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: hb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4743hb3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, long j, float f, InterfaceC1967Sx1 interfaceC1967Sx1, JN jn, C7639sQ c7639sQ, int i, int i2) {
        InterfaceC3170bi1 interfaceC3170bi2;
        int i3;
        float f2;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        InterfaceC3170bi1 interfaceC3170bi3;
        float f3;
        InterfaceC3170bi1 interfaceC3170bi4;
        float f4;
        InterfaceC1967Sx1 c2175Ux1;
        float f5;
        BO1 bo1V;
        int i4;
        c7639sQ.d0(-1213987766);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            interfaceC3170bi2 = interfaceC3170bi1;
        } else if ((i & 14) == 0) {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = (c7639sQ.g(interfaceC3170bi2) ? 4 : 2) | i;
        } else {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = i;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                f2 = f;
                int i6 = c7639sQ.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                i3 |= i6;
            } else {
                f2 = f;
            }
            i3 |= i6;
        } else {
            f2 = f;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 7168) == 0) {
                interfaceC1967Sx2 = interfaceC1967Sx1;
                i3 |= c7639sQ.g(interfaceC1967Sx2) ? 2048 : 1024;
            }
            if ((57344 & i) == 0) {
                if (c7639sQ.i(jn)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((46731 & i3) == 9346 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    if (i5 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if ((i2 & 4) != 0) {
                        C4506gi.a.a();
                        f3 = 24 * C4506gi.b().P;
                        i3 &= -897;
                    } else {
                        f3 = f2;
                    }
                    if (i7 != 0) {
                        float f6 = AbstractC7156qc1.d;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        f4 = f3;
                        c2175Ux1 = new C2175Ux1(f6, f6, f6, f6);
                    } else {
                        interfaceC3170bi4 = interfaceC3170bi3;
                        f4 = f3;
                    }
                    c7639sQ.s();
                    int i8 = i3 << 9;
                    b(interfaceC3170bi4, null, RW1.b(f4), 0L, null, 0.0f, c2175Ux1, jn, c7639sQ, (i3 & 14) | (3670016 & i8) | (i8 & 29360128), 58);
                    interfaceC3170bi2 = interfaceC3170bi4;
                    f5 = f4;
                    interfaceC1967Sx2 = c2175Ux1;
                } else {
                    c7639sQ.V();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    interfaceC3170bi4 = interfaceC3170bi2;
                    f4 = f2;
                }
                c2175Ux1 = interfaceC1967Sx2;
                c7639sQ.s();
                int i9 = i3 << 9;
                b(interfaceC3170bi4, null, RW1.b(f4), 0L, null, 0.0f, c2175Ux1, jn, c7639sQ, (i3 & 14) | (3670016 & i9) | (i9 & 29360128), 58);
                interfaceC3170bi2 = interfaceC3170bi4;
                f5 = f4;
                interfaceC1967Sx2 = c2175Ux1;
            } else {
                c7639sQ.V();
                f5 = f2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5710lC1(interfaceC3170bi2, j, f5, interfaceC1967Sx2, jn, i, i2);
            }
        }
        i3 |= 3072;
        interfaceC1967Sx2 = interfaceC1967Sx1;
        if ((57344 & i) == 0) {
            if (c7639sQ.i(jn)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((46731 & i3) == 9346) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 4) != 0) {
                    C4506gi.a.a();
                    f3 = 24 * C4506gi.b().P;
                    i3 &= -897;
                } else {
                    f3 = f2;
                }
                if (i7 != 0) {
                    float f7 = AbstractC7156qc1.d;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = new C2175Ux1(f7, f7, f7, f7);
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = interfaceC1967Sx2;
                }
            } else {
                if (i5 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 4) != 0) {
                    C4506gi.a.a();
                    f3 = 24 * C4506gi.b().P;
                    i3 &= -897;
                } else {
                    f3 = f2;
                }
                if (i7 != 0) {
                    float f8 = AbstractC7156qc1.d;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = new C2175Ux1(f8, f8, f8, f8);
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = interfaceC1967Sx2;
                }
            }
            c7639sQ.s();
            int i10 = i3 << 9;
            b(interfaceC3170bi4, null, RW1.b(f4), 0L, null, 0.0f, c2175Ux1, jn, c7639sQ, (i3 & 14) | (3670016 & i10) | (i10 & 29360128), 58);
            interfaceC3170bi2 = interfaceC3170bi4;
            f5 = f4;
            interfaceC1967Sx2 = c2175Ux1;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 4) != 0) {
                    C4506gi.a.a();
                    f3 = 24 * C4506gi.b().P;
                    i3 &= -897;
                } else {
                    f3 = f2;
                }
                if (i7 != 0) {
                    float f9 = AbstractC7156qc1.d;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = new C2175Ux1(f9, f9, f9, f9);
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = interfaceC1967Sx2;
                }
            } else {
                if (i5 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 4) != 0) {
                    C4506gi.a.a();
                    f3 = 24 * C4506gi.b().P;
                    i3 &= -897;
                } else {
                    f3 = f2;
                }
                if (i7 != 0) {
                    float f10 = AbstractC7156qc1.d;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = new C2175Ux1(f10, f10, f10, f10);
                } else {
                    interfaceC3170bi4 = interfaceC3170bi3;
                    f4 = f3;
                    c2175Ux1 = interfaceC1967Sx2;
                }
            }
            c7639sQ.s();
            int i11 = i3 << 9;
            b(interfaceC3170bi4, null, RW1.b(f4), 0L, null, 0.0f, c2175Ux1, jn, c7639sQ, (i3 & 14) | (3670016 & i11) | (i11 & 29360128), 58);
            interfaceC3170bi2 = interfaceC3170bi4;
            f5 = f4;
            interfaceC1967Sx2 = c2175Ux1;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5710lC1(interfaceC3170bi2, j, f5, interfaceC1967Sx2, jn, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0131 A[PHI: r1 r4 r6 r7 r8 r11 r14
  0x0131: PHI (r1v23 bi1) = (r1v3 bi1), (r1v27 bi1) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r4v27 int) = (r4v19 int), (r4v30 int) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r6v7 Ai0) = (r6v3 Ai0), (r6v2 Ai0) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r7v14 E92) = (r7v7 E92), (r7v6 E92) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r8v9 vM) = (r8v5 vM), (r8v4 vM) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r11v5 long) = (r11v2 long), (r11v1 long) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r14v7 float) = (r14v4 float), (r14v3 float) binds: [B:127:0x01b5, B:104:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0143  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d  */
    /* JADX WARN: Code duplicated, block: B:116:0x016e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0186  */
    /* JADX WARN: Code duplicated, block: B:123:0x0197  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:134:0x01df  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x022f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0254  */
    /* JADX WARN: Code duplicated, block: B:143:0x0265  */
    /* JADX WARN: Code duplicated, block: B:146:0x0274  */
    /* JADX WARN: Code duplicated, block: B:149:0x0284  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:155:0x02db  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:164:0x0326  */
    /* JADX WARN: Code duplicated, block: B:166:0x0335  */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, E92 e92, long j, C8427vM c8427vM, float f, InterfaceC1967Sx1 interfaceC1967Sx1, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        E92 e92B;
        long j2;
        C8427vM c8427vM2;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        int i8;
        InterfaceC3170bi1 interfaceC3170bi1D;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC1967Sx1 c2175Ux1;
        C4506gi c4506gi;
        float f3;
        Object objQ;
        C1703Qj1 c1703Qj1;
        float f4;
        C4506gi c4506gi2;
        InterfaceC3170bi1 interfaceC3170bi3;
        float f5;
        boolean z;
        int i9;
        MM mmA;
        int i10;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        MP mp;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        E92 e93;
        C8427vM c8427vM3;
        long j3;
        float f6;
        InterfaceC1967Sx1 interfaceC1967Sx3;
        InterfaceC3170bi1 interfaceC3170bi4;
        BO1 bo1V;
        int i11;
        int i12;
        c7639sQ.d0(-686180218);
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i14 = i2 & 2;
        if (i14 == 0) {
            if ((i & 112) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                i3 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if ((i2 & 4) == 0) {
                    e92B = e92;
                    int i15 = c7639sQ.g(e92B) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    i3 |= i15;
                } else {
                    e92B = e92;
                }
                i3 |= i15;
            } else {
                e92B = e92;
            }
            if ((i & 7168) == 0) {
                j2 = j;
                if ((i2 & 8) == 0 || !c7639sQ.f(j2)) {
                    i12 = 1024;
                } else {
                    i12 = 2048;
                }
                i3 |= i12;
            } else {
                j2 = j;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    c8427vM2 = c8427vM;
                    int i16 = c7639sQ.g(c8427vM2) ? 16384 : 8192;
                    i3 |= i16;
                } else {
                    c8427vM2 = c8427vM;
                }
                i3 |= i16;
            } else {
                c8427vM2 = c8427vM;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((458752 & i) == 0) {
                    f2 = f;
                    if (c7639sQ.d(f2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    if (c7639sQ.g(interfaceC1967Sx1)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                if ((i & 29360128) == 0) {
                    if (c7639sQ.i(jn)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 23967451) == 4793490 || !c7639sQ.F()) {
                    c7639sQ.X();
                    i8 = i & 1;
                    interfaceC3170bi1D = C2527Yh1.b;
                    if (i8 != 0 || c7639sQ.D()) {
                        if (i13 != 0) {
                            interfaceC3170bi2 = interfaceC3170bi1D;
                        } else {
                            interfaceC3170bi2 = interfaceC3170bi1;
                        }
                        if (i14 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        if ((i2 & 4) != 0) {
                            c4506gi = C4506gi.a;
                            if (C4506gi.d() == EnumC7423rc1.V) {
                                c4506gi.a();
                                f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                            } else {
                                c4506gi.a();
                                f3 = C4506gi.b().P * 24;
                            }
                            i3 &= -897;
                            e92B = RW1.b(f3);
                        }
                        if ((i2 & 8) != 0) {
                            C4506gi.a.a();
                            j2 = C4506gi.c().h;
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            c8427vM2 = new C8427vM(C4506gi.c().j);
                            i3 &= -57345;
                        }
                        if (i4 != 0) {
                            f2 = 2;
                        }
                        if (i6 != 0) {
                            float f7 = AbstractC7156qc1.d;
                            c2175Ux1 = new C2175Ux1(f7, f7, f7, f7);
                        }
                        c7639sQ.s();
                        c7639sQ.b0(-1425250550);
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        c1703Qj1 = (C1703Qj1) objQ;
                        c7639sQ.r(false);
                        InterfaceC6123mk1 interfaceC6123mk1F = We3.f(c1703Qj1, c7639sQ);
                        if (interfaceC0035Ai1 == null && ((Boolean) interfaceC6123mk1F.getValue()).booleanValue()) {
                            f4 = 0.985f;
                        } else {
                            f4 = 1.0f;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1E = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
                        c4506gi2 = C4506gi.a;
                        EnumC7423rc1 enumC7423rc1D = C4506gi.d();
                        F91 f91C = C4506gi.c();
                        interfaceC3170bi3 = interfaceC3170bi2;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi2.a();
                            f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi2.a();
                            f5 = C4506gi.b().P * 24;
                        }
                        if (interfaceC0035Ai1 == null && ((Boolean) interfaceC6123mk1F.getValue()).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D2 = Va3.d(interfaceC3170bi1E, e92B, j2, c8427vM2, f2, enumC7423rc1D, f91C, f5, z);
                        if (interfaceC0035Ai1 != null) {
                            interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1L = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D2.k(interfaceC3170bi1D), c2175Ux1);
                        i9 = (i3 >> 12) & 7168;
                        mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                        i10 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        interfaceC1967Sx2 = c2175Ux1;
                        if (c7639sQ.a instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, mmA);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
                        c7639sQ.r(true);
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        e93 = e92B;
                        c8427vM3 = c8427vM2;
                        j3 = j2;
                        f6 = f2;
                        interfaceC1967Sx3 = interfaceC1967Sx2;
                        interfaceC3170bi4 = interfaceC3170bi3;
                    } else {
                        c7639sQ.V();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    c2175Ux1 = interfaceC1967Sx1;
                    c7639sQ.s();
                    c7639sQ.b0(-1425250550);
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    c1703Qj1 = (C1703Qj1) objQ;
                    c7639sQ.r(false);
                    InterfaceC6123mk1 interfaceC6123mk1F2 = We3.f(c1703Qj1, c7639sQ);
                    if (interfaceC0035Ai1 == null) {
                        f4 = 1.0f;
                    } else {
                        f4 = 1.0f;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1E2 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
                    c4506gi2 = C4506gi.a;
                    EnumC7423rc1 enumC7423rc1D2 = C4506gi.d();
                    F91 f91C2 = C4506gi.c();
                    interfaceC3170bi3 = interfaceC3170bi2;
                    if (C4506gi.d() == EnumC7423rc1.V) {
                        c4506gi2.a();
                        f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                    } else {
                        c4506gi2.a();
                        f5 = C4506gi.b().P * 24;
                    }
                    if (interfaceC0035Ai1 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D3 = Va3.d(interfaceC3170bi1E2, e92B, j2, c8427vM2, f2, enumC7423rc1D2, f91C2, f5, z);
                    if (interfaceC0035Ai1 != null) {
                        interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1L2 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D3.k(interfaceC3170bi1D), c2175Ux1);
                    i9 = (i3 >> 12) & 7168;
                    mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    i10 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L2);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    interfaceC1967Sx2 = c2175Ux1;
                    if (c7639sQ.a instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    e93 = e92B;
                    c8427vM3 = c8427vM2;
                    j3 = j2;
                    f6 = f2;
                    interfaceC1967Sx3 = interfaceC1967Sx2;
                    interfaceC3170bi4 = interfaceC3170bi3;
                } else {
                    c7639sQ.V();
                    interfaceC3170bi4 = interfaceC3170bi1;
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    e93 = e92B;
                    c8427vM3 = c8427vM2;
                    j3 = j2;
                    f6 = f2;
                    interfaceC1967Sx3 = interfaceC1967Sx1;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3198bp0(interfaceC3170bi4, interfaceC0035Ai2, e93, j3, c8427vM3, f6, interfaceC1967Sx3, jn, i, i2);
                }
            }
            i3 |= 196608;
            f2 = f;
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (c7639sQ.g(interfaceC1967Sx1)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            if ((i & 29360128) == 0) {
                if (c7639sQ.i(jn)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 23967451) == 4793490) {
                c7639sQ.X();
                i8 = i & 1;
                interfaceC3170bi1D = C2527Yh1.b;
                if (i8 != 0) {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f8 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f8, f8, f8, f8);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                } else {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f9 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f9, f9, f9, f9);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                }
                c7639sQ.s();
                c7639sQ.b0(-1425250550);
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk1F3 = We3.f(c1703Qj1, c7639sQ);
                if (interfaceC0035Ai1 == null) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                InterfaceC3170bi1 interfaceC3170bi1E3 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
                c4506gi2 = C4506gi.a;
                EnumC7423rc1 enumC7423rc1D3 = C4506gi.d();
                F91 f91C3 = C4506gi.c();
                interfaceC3170bi3 = interfaceC3170bi2;
                if (C4506gi.d() == EnumC7423rc1.V) {
                    c4506gi2.a();
                    f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                } else {
                    c4506gi2.a();
                    f5 = C4506gi.b().P * 24;
                }
                if (interfaceC0035Ai1 == null) {
                    z = false;
                } else {
                    z = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1D4 = Va3.d(interfaceC3170bi1E3, e92B, j2, c8427vM2, f2, enumC7423rc1D3, f91C3, f5, z);
                if (interfaceC0035Ai1 != null) {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
                }
                InterfaceC3170bi1 interfaceC3170bi1L3 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D4.k(interfaceC3170bi1D), c2175Ux1);
                i9 = (i3 >> 12) & 7168;
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                interfaceC1967Sx2 = c2175Ux1;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
                c7639sQ.r(true);
                interfaceC0035Ai2 = interfaceC0035Ai1;
                e93 = e92B;
                c8427vM3 = c8427vM2;
                j3 = j2;
                f6 = f2;
                interfaceC1967Sx3 = interfaceC1967Sx2;
                interfaceC3170bi4 = interfaceC3170bi3;
            } else {
                c7639sQ.X();
                i8 = i & 1;
                interfaceC3170bi1D = C2527Yh1.b;
                if (i8 != 0) {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f10 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f10, f10, f10, f10);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                } else {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f11 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f11, f11, f11, f11);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                }
                c7639sQ.s();
                c7639sQ.b0(-1425250550);
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk1F4 = We3.f(c1703Qj1, c7639sQ);
                if (interfaceC0035Ai1 == null) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                InterfaceC3170bi1 interfaceC3170bi1E4 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
                c4506gi2 = C4506gi.a;
                EnumC7423rc1 enumC7423rc1D4 = C4506gi.d();
                F91 f91C4 = C4506gi.c();
                interfaceC3170bi3 = interfaceC3170bi2;
                if (C4506gi.d() == EnumC7423rc1.V) {
                    c4506gi2.a();
                    f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                } else {
                    c4506gi2.a();
                    f5 = C4506gi.b().P * 24;
                }
                if (interfaceC0035Ai1 == null) {
                    z = false;
                } else {
                    z = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1D5 = Va3.d(interfaceC3170bi1E4, e92B, j2, c8427vM2, f2, enumC7423rc1D4, f91C4, f5, z);
                if (interfaceC0035Ai1 != null) {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
                }
                InterfaceC3170bi1 interfaceC3170bi1L4 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D5.k(interfaceC3170bi1D), c2175Ux1);
                i9 = (i3 >> 12) & 7168;
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L4);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                interfaceC1967Sx2 = c2175Ux1;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
                c7639sQ.r(true);
                interfaceC0035Ai2 = interfaceC0035Ai1;
                e93 = e92B;
                c8427vM3 = c8427vM2;
                j3 = j2;
                f6 = f2;
                interfaceC1967Sx3 = interfaceC1967Sx2;
                interfaceC3170bi4 = interfaceC3170bi3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3198bp0(interfaceC3170bi4, interfaceC0035Ai2, e93, j3, c8427vM3, f6, interfaceC1967Sx3, jn, i, i2);
            }
        }
        i3 |= 48;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                e92B = e92;
                if (c7639sQ.g(e92B)) {
                }
                i3 |= i15;
            } else {
                e92B = e92;
            }
            i3 |= i15;
        } else {
            e92B = e92;
        }
        if ((i & 7168) == 0) {
            j2 = j;
            if ((i2 & 8) == 0) {
                i12 = 1024;
            } else {
                i12 = 1024;
            }
            i3 |= i12;
        } else {
            j2 = j;
        }
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0) {
                c8427vM2 = c8427vM;
                if (c7639sQ.g(c8427vM2)) {
                }
                i3 |= i16;
            } else {
                c8427vM2 = c8427vM;
            }
            i3 |= i16;
        } else {
            c8427vM2 = c8427vM;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((458752 & i) == 0) {
                f2 = f;
                if (c7639sQ.d(f2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
            } else if ((i & 3670016) == 0) {
                if (c7639sQ.g(interfaceC1967Sx1)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            if ((i & 29360128) == 0) {
                if (c7639sQ.i(jn)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 23967451) == 4793490) {
                c7639sQ.X();
                i8 = i & 1;
                interfaceC3170bi1D = C2527Yh1.b;
                if (i8 != 0) {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f12 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f12, f12, f12, f12);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                } else {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f13 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f13, f13, f13, f13);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                }
                c7639sQ.s();
                c7639sQ.b0(-1425250550);
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk1F5 = We3.f(c1703Qj1, c7639sQ);
                if (interfaceC0035Ai1 == null) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                InterfaceC3170bi1 interfaceC3170bi1E5 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
                c4506gi2 = C4506gi.a;
                EnumC7423rc1 enumC7423rc1D5 = C4506gi.d();
                F91 f91C5 = C4506gi.c();
                interfaceC3170bi3 = interfaceC3170bi2;
                if (C4506gi.d() == EnumC7423rc1.V) {
                    c4506gi2.a();
                    f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                } else {
                    c4506gi2.a();
                    f5 = C4506gi.b().P * 24;
                }
                if (interfaceC0035Ai1 == null) {
                    z = false;
                } else {
                    z = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1D6 = Va3.d(interfaceC3170bi1E5, e92B, j2, c8427vM2, f2, enumC7423rc1D5, f91C5, f5, z);
                if (interfaceC0035Ai1 != null) {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
                }
                InterfaceC3170bi1 interfaceC3170bi1L5 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D6.k(interfaceC3170bi1D), c2175Ux1);
                i9 = (i3 >> 12) & 7168;
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L5);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                interfaceC1967Sx2 = c2175Ux1;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
                c7639sQ.r(true);
                interfaceC0035Ai2 = interfaceC0035Ai1;
                e93 = e92B;
                c8427vM3 = c8427vM2;
                j3 = j2;
                f6 = f2;
                interfaceC1967Sx3 = interfaceC1967Sx2;
                interfaceC3170bi4 = interfaceC3170bi3;
            } else {
                c7639sQ.X();
                i8 = i & 1;
                interfaceC3170bi1D = C2527Yh1.b;
                if (i8 != 0) {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f14 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f14, f14, f14, f14);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                } else {
                    if (i13 != 0) {
                        interfaceC3170bi2 = interfaceC3170bi1D;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i14 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    if ((i2 & 4) != 0) {
                        c4506gi = C4506gi.a;
                        if (C4506gi.d() == EnumC7423rc1.V) {
                            c4506gi.a();
                            f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                        } else {
                            c4506gi.a();
                            f3 = C4506gi.b().P * 24;
                        }
                        i3 &= -897;
                        e92B = RW1.b(f3);
                    }
                    if ((i2 & 8) != 0) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().h;
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        c8427vM2 = new C8427vM(C4506gi.c().j);
                        i3 &= -57345;
                    }
                    if (i4 != 0) {
                        f2 = 2;
                    }
                    if (i6 != 0) {
                        float f15 = AbstractC7156qc1.d;
                        c2175Ux1 = new C2175Ux1(f15, f15, f15, f15);
                    } else {
                        c2175Ux1 = interfaceC1967Sx1;
                    }
                }
                c7639sQ.s();
                c7639sQ.b0(-1425250550);
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj1 = (C1703Qj1) objQ;
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk1F6 = We3.f(c1703Qj1, c7639sQ);
                if (interfaceC0035Ai1 == null) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                InterfaceC3170bi1 interfaceC3170bi1E6 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
                c4506gi2 = C4506gi.a;
                EnumC7423rc1 enumC7423rc1D6 = C4506gi.d();
                F91 f91C6 = C4506gi.c();
                interfaceC3170bi3 = interfaceC3170bi2;
                if (C4506gi.d() == EnumC7423rc1.V) {
                    c4506gi2.a();
                    f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                } else {
                    c4506gi2.a();
                    f5 = C4506gi.b().P * 24;
                }
                if (interfaceC0035Ai1 == null) {
                    z = false;
                } else {
                    z = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1D7 = Va3.d(interfaceC3170bi1E6, e92B, j2, c8427vM2, f2, enumC7423rc1D6, f91C6, f5, z);
                if (interfaceC0035Ai1 != null) {
                    interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
                }
                InterfaceC3170bi1 interfaceC3170bi1L6 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D7.k(interfaceC3170bi1D), c2175Ux1);
                i9 = (i3 >> 12) & 7168;
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i10 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L6);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                interfaceC1967Sx2 = c2175Ux1;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
                c7639sQ.r(true);
                interfaceC0035Ai2 = interfaceC0035Ai1;
                e93 = e92B;
                c8427vM3 = c8427vM2;
                j3 = j2;
                f6 = f2;
                interfaceC1967Sx3 = interfaceC1967Sx2;
                interfaceC3170bi4 = interfaceC3170bi3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3198bp0(interfaceC3170bi4, interfaceC0035Ai2, e93, j3, c8427vM3, f6, interfaceC1967Sx3, jn, i, i2);
            }
        }
        i3 |= 196608;
        f2 = f;
        i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
        } else if ((i & 3670016) == 0) {
            if (c7639sQ.g(interfaceC1967Sx1)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i3 |= i7;
        }
        if ((i & 29360128) == 0) {
            if (c7639sQ.i(jn)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        if ((i3 & 23967451) == 4793490) {
            c7639sQ.X();
            i8 = i & 1;
            interfaceC3170bi1D = C2527Yh1.b;
            if (i8 != 0) {
                if (i13 != 0) {
                    interfaceC3170bi2 = interfaceC3170bi1D;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i14 != 0) {
                    interfaceC0035Ai1 = null;
                }
                if ((i2 & 4) != 0) {
                    c4506gi = C4506gi.a;
                    if (C4506gi.d() == EnumC7423rc1.V) {
                        c4506gi.a();
                        f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                    } else {
                        c4506gi.a();
                        f3 = C4506gi.b().P * 24;
                    }
                    i3 &= -897;
                    e92B = RW1.b(f3);
                }
                if ((i2 & 8) != 0) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().h;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    c8427vM2 = new C8427vM(C4506gi.c().j);
                    i3 &= -57345;
                }
                if (i4 != 0) {
                    f2 = 2;
                }
                if (i6 != 0) {
                    float f16 = AbstractC7156qc1.d;
                    c2175Ux1 = new C2175Ux1(f16, f16, f16, f16);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
            } else {
                if (i13 != 0) {
                    interfaceC3170bi2 = interfaceC3170bi1D;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i14 != 0) {
                    interfaceC0035Ai1 = null;
                }
                if ((i2 & 4) != 0) {
                    c4506gi = C4506gi.a;
                    if (C4506gi.d() == EnumC7423rc1.V) {
                        c4506gi.a();
                        f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                    } else {
                        c4506gi.a();
                        f3 = C4506gi.b().P * 24;
                    }
                    i3 &= -897;
                    e92B = RW1.b(f3);
                }
                if ((i2 & 8) != 0) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().h;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    c8427vM2 = new C8427vM(C4506gi.c().j);
                    i3 &= -57345;
                }
                if (i4 != 0) {
                    f2 = 2;
                }
                if (i6 != 0) {
                    float f17 = AbstractC7156qc1.d;
                    c2175Ux1 = new C2175Ux1(f17, f17, f17, f17);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
            }
            c7639sQ.s();
            c7639sQ.b0(-1425250550);
            objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c1703Qj1 = (C1703Qj1) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F7 = We3.f(c1703Qj1, c7639sQ);
            if (interfaceC0035Ai1 == null) {
                f4 = 1.0f;
            } else {
                f4 = 1.0f;
            }
            InterfaceC3170bi1 interfaceC3170bi1E7 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
            c4506gi2 = C4506gi.a;
            EnumC7423rc1 enumC7423rc1D7 = C4506gi.d();
            F91 f91C7 = C4506gi.c();
            interfaceC3170bi3 = interfaceC3170bi2;
            if (C4506gi.d() == EnumC7423rc1.V) {
                c4506gi2.a();
                f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
            } else {
                c4506gi2.a();
                f5 = C4506gi.b().P * 24;
            }
            if (interfaceC0035Ai1 == null) {
                z = false;
            } else {
                z = false;
            }
            InterfaceC3170bi1 interfaceC3170bi1D8 = Va3.d(interfaceC3170bi1E7, e92B, j2, c8427vM2, f2, enumC7423rc1D7, f91C7, f5, z);
            if (interfaceC0035Ai1 != null) {
                interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
            }
            InterfaceC3170bi1 interfaceC3170bi1L7 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D8.k(interfaceC3170bi1D), c2175Ux1);
            i9 = (i3 >> 12) & 7168;
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i10 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L7);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            interfaceC1967Sx2 = c2175Ux1;
            if (c7639sQ.a instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
            c7639sQ.r(true);
            interfaceC0035Ai2 = interfaceC0035Ai1;
            e93 = e92B;
            c8427vM3 = c8427vM2;
            j3 = j2;
            f6 = f2;
            interfaceC1967Sx3 = interfaceC1967Sx2;
            interfaceC3170bi4 = interfaceC3170bi3;
        } else {
            c7639sQ.X();
            i8 = i & 1;
            interfaceC3170bi1D = C2527Yh1.b;
            if (i8 != 0) {
                if (i13 != 0) {
                    interfaceC3170bi2 = interfaceC3170bi1D;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i14 != 0) {
                    interfaceC0035Ai1 = null;
                }
                if ((i2 & 4) != 0) {
                    c4506gi = C4506gi.a;
                    if (C4506gi.d() == EnumC7423rc1.V) {
                        c4506gi.a();
                        f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                    } else {
                        c4506gi.a();
                        f3 = C4506gi.b().P * 24;
                    }
                    i3 &= -897;
                    e92B = RW1.b(f3);
                }
                if ((i2 & 8) != 0) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().h;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    c8427vM2 = new C8427vM(C4506gi.c().j);
                    i3 &= -57345;
                }
                if (i4 != 0) {
                    f2 = 2;
                }
                if (i6 != 0) {
                    float f18 = AbstractC7156qc1.d;
                    c2175Ux1 = new C2175Ux1(f18, f18, f18, f18);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
            } else {
                if (i13 != 0) {
                    interfaceC3170bi2 = interfaceC3170bi1D;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i14 != 0) {
                    interfaceC0035Ai1 = null;
                }
                if ((i2 & 4) != 0) {
                    c4506gi = C4506gi.a;
                    if (C4506gi.d() == EnumC7423rc1.V) {
                        c4506gi.a();
                        f3 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
                    } else {
                        c4506gi.a();
                        f3 = C4506gi.b().P * 24;
                    }
                    i3 &= -897;
                    e92B = RW1.b(f3);
                }
                if ((i2 & 8) != 0) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().h;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    c8427vM2 = new C8427vM(C4506gi.c().j);
                    i3 &= -57345;
                }
                if (i4 != 0) {
                    f2 = 2;
                }
                if (i6 != 0) {
                    float f19 = AbstractC7156qc1.d;
                    c2175Ux1 = new C2175Ux1(f19, f19, f19, f19);
                } else {
                    c2175Ux1 = interfaceC1967Sx1;
                }
            }
            c7639sQ.s();
            c7639sQ.b0(-1425250550);
            objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = AbstractC1329Mu.a(c7639sQ);
            }
            c1703Qj1 = (C1703Qj1) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1F8 = We3.f(c1703Qj1, c7639sQ);
            if (interfaceC0035Ai1 == null) {
                f4 = 1.0f;
            } else {
                f4 = 1.0f;
            }
            InterfaceC3170bi1 interfaceC3170bi1E8 = AbstractC5040ih3.e(interfaceC3170bi2, ((Number) AbstractC3143bd.b(f4, null, "cardPress", null, c7639sQ, 3072, 22).getValue()).floatValue());
            c4506gi2 = C4506gi.a;
            EnumC7423rc1 enumC7423rc1D8 = C4506gi.d();
            F91 f91C8 = C4506gi.c();
            interfaceC3170bi3 = interfaceC3170bi2;
            if (C4506gi.d() == EnumC7423rc1.V) {
                c4506gi2.a();
                f5 = ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 34), new K10(20))).O;
            } else {
                c4506gi2.a();
                f5 = C4506gi.b().P * 24;
            }
            if (interfaceC0035Ai1 == null) {
                z = false;
            } else {
                z = false;
            }
            InterfaceC3170bi1 interfaceC3170bi1D9 = Va3.d(interfaceC3170bi1E8, e92B, j2, c8427vM2, f2, enumC7423rc1D8, f91C8, f5, z);
            if (interfaceC0035Ai1 != null) {
                interfaceC3170bi1D = a.d(interfaceC3170bi1D, c1703Qj1, null, false, null, null, interfaceC0035Ai1, 28);
            }
            InterfaceC3170bi1 interfaceC3170bi1L8 = androidx.compose.foundation.layout.a.l(interfaceC3170bi1D9.k(interfaceC3170bi1D), c2175Ux1);
            i9 = (i3 >> 12) & 7168;
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i10 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L8);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            interfaceC1967Sx2 = c2175Ux1;
            if (c7639sQ.a instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i9 >> 6) & 112) | 6));
            c7639sQ.r(true);
            interfaceC0035Ai2 = interfaceC0035Ai1;
            e93 = e92B;
            c8427vM3 = c8427vM2;
            j3 = j2;
            f6 = f2;
            interfaceC1967Sx3 = interfaceC1967Sx2;
            interfaceC3170bi4 = interfaceC3170bi3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3198bp0(interfaceC3170bi4, interfaceC0035Ai2, e93, j3, c8427vM3, f6, interfaceC1967Sx3, jn, i, i2);
        }
    }

    public static String c(String str, List list) {
        String strE = AbstractC6079mb1.e("Is phone pe '", str, "' naam ka koi app nahi mila.");
        String strE2 = AbstractC6079mb1.e("User se bolo: wo app khud ek baar khol ke dikha do. Jab wo screen pe aa jaye tab remember_app_name(spoken_name=\"", str, "\") chalao — main jo app samne hogi usko hamesha ke liye is naam se yaad rakh lungi, aur agli baar seedha khul jayegi.");
        return list.isEmpty() ? NK.g(strE, " Ho sakta hai us app ka asli naam ya package alag ho. ", strE2) : NK.h(AbstractC2868ab2.c(strE, " Milte-julte ye hain: ", AbstractC6552oM.Q(list, ", ", null, null, C3673dc.e0, 30), ". Pehle user se pucho ki inme se koi hai kya — haan bole to remember_app_name(spoken_name=\"", str), "\", app=\"<naam>\") chalao aur khol do. Agar koi nahi hai, to ", strE2);
    }

    public static final C5442kC1 d(EnumC4104fC1 enumC4104fC1) {
        int iOrdinal = enumC4104fC1.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new C5442kC1(Qh3.d(4282236555L), Qh3.d(4278718990L), Qh3.d(4278851346L), Qh3.d(4284470950L), "Venom", Ze3.b());
            }
            if (iOrdinal == 3) {
                return new C5442kC1(Qh3.d(4284190649L), Qh3.d(4278717716L), Qh3.d(4278915616L), Qh3.d(4286563583L), "Jarvis", AbstractC7188qi3.a());
            }
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            long j2 = C4506gi.c().f;
            long jD = Qh3.d(4279047204L);
            c4506gi.a();
            return new C5442kC1(j, j2, jD, C4506gi.c().l, "Maya", N73.b());
        }
        long jD2 = Qh3.d(4282098646L);
        long jD3 = Qh3.d(4278850078L);
        long jD4 = Qh3.d(4279048230L);
        long jD5 = Qh3.d(4283417591L);
        C6986pz0 c6986pz0B = Lg3.a;
        if (c6986pz0B == null) {
            C6450nz0 c6450nz0 = new C6450nz0("Rounded.Work", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i = ZJ2.a;
            C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
            C0724Gy1 c0724Gy1 = new C0724Gy1();
            c0724Gy1.i(20.0f, 6.0f);
            c0724Gy1.f(-4.0f);
            c0724Gy1.g(16.0f, 4.0f);
            c0724Gy1.d(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
            c0724Gy1.f(-4.0f);
            c0724Gy1.d(-1.11f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
            c0724Gy1.m(2.0f);
            c0724Gy1.g(4.0f, 6.0f);
            c0724Gy1.d(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
            c0724Gy1.g(2.0f, 19.0f);
            c0724Gy1.d(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
            c0724Gy1.f(16.0f);
            c0724Gy1.d(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
            c0724Gy1.g(22.0f, 8.0f);
            c0724Gy1.d(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
            c0724Gy1.b();
            c0724Gy1.i(14.0f, 6.0f);
            c0724Gy1.f(-4.0f);
            c0724Gy1.g(10.0f, 4.0f);
            c0724Gy1.f(4.0f);
            c0724Gy1.m(2.0f);
            c0724Gy1.b();
            C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
            c6986pz0B = c6450nz0.b();
            Lg3.a = c6986pz0B;
        }
        return new C5442kC1(jD2, jD3, jD4, jD5, "Friday", c6986pz0B);
    }

    public static String e(C1095Kn0 c1095Kn0, float f) {
        C0679Gn0 c0679Gn0 = c1095Kn0.b;
        int i = c0679Gn0.a;
        int i2 = c0679Gn0.b;
        int i3 = i + i2 + c0679Gn0.c;
        if (i3 < 1) {
            i3 = 1;
        }
        int iC = AbstractC0094Ax.C(c1095Kn0.a);
        if (iC == 0) {
            return null;
        }
        if (iC == 1) {
            String str = c1095Kn0.c;
            String str2 = AbstractC8011tn2.o(str) ? "ek aur saved awaaz" : str;
            String strValueOf = String.valueOf((i2 * 100) / i3);
            if (AbstractC8011tn2.o(str)) {
                str = "us";
            }
            return "Aapki aur '" + ((Object) str2) + "' ki saved awaaz bahut milti hai (pichhli " + i3 + " baar me " + ((Object) strValueOf) + "% barabar aayi), isliye kai baar pakka nahi hota ki aap hi ho. '" + ((Object) str) + " ki awaaz hatao' bolo, ya Voice Guardian page pe hata do.";
        }
        int i4 = c0679Gn0.a;
        if (iC != 2) {
            if (iC != 3) {
                throw new C6288nN();
            }
            return "Aapki awaaz sirf " + ((Object) String.valueOf((i4 * 100) / i3)) + "% baar pehchani jaati hai: saved awaaz kamzor hai. Voice Guardian page pe apni awaaz me 'Samples add karo' se 3 aur recordings jod do.";
        }
        String strValueOf2 = String.valueOf((i4 * 100) / i3);
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(0.4f)}, 1));
        StringBuilder sb = new StringBuilder("Aapki awaaz ");
        sb.append((Object) strValueOf2);
        sb.append("% baar hi strictness ");
        sb.append(str3);
        sb.append(" tak pahunchti hai, baaki baar thoda neeche reh jaati hai. Voice Guardian page pe recommended ");
        return NK.h(sb, str4, " laga do.");
    }
}
