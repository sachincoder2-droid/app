package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q93 {
    /* JADX WARN: Code duplicated, block: B:102:0x0120  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0152  */
    /* JADX WARN: Code duplicated, block: B:113:0x0162  */
    /* JADX WARN: Code duplicated, block: B:129:0x019f  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:156:0x0261  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x019f, please report this as an issue */
    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, E92 e92, long j, long j2, long j3, long j4, float f, WZ wz, C7639sQ c7639sQ, int i, int i2, int i3) {
        int i4;
        InterfaceC0555Fi0 interfaceC0555Fi4;
        int i5;
        InterfaceC0555Fi0 interfaceC0555Fi5;
        int i6;
        int i7;
        int i8;
        long jD;
        int i9;
        int i10;
        E92 e92A;
        long jD2;
        long jD3;
        float f2;
        int i11;
        WZ wz2;
        long j5;
        E92 e93;
        long j6;
        long j7;
        long j8;
        InterfaceC0555Fi0 interfaceC0555Fi6;
        InterfaceC0555Fi0 interfaceC0555Fi7;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0555Fi0 interfaceC0555Fi8;
        InterfaceC3170bi1 interfaceC3170bi3;
        InterfaceC0555Fi0 interfaceC0555Fi9;
        InterfaceC0555Fi0 interfaceC0555Fi10;
        E92 e94;
        long j9;
        long j10;
        long j11;
        long j12;
        float f3;
        WZ wz3;
        BO1 bo1V;
        int i12;
        int i13;
        c7639sQ.d0(-2081346864);
        if ((i & 6) == 0) {
            i4 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= c7639sQ.i(jn) ? 32 : 16;
        }
        int i14 = i4 | 384;
        int i15 = i3 & 8;
        if (i15 == 0) {
            if ((i & 3072) == 0) {
                interfaceC0555Fi4 = interfaceC0555Fi0;
                i14 |= c7639sQ.i(interfaceC0555Fi4) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    interfaceC0555Fi5 = interfaceC0555Fi1;
                    if (c7639sQ.i(interfaceC0555Fi5)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i14 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i14 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (c7639sQ.i(interfaceC0555Fi2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i14 |= i8;
                }
                if ((i & 1572864) == 0) {
                    if (c7639sQ.i(interfaceC0555Fi3)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i14 |= i13;
                }
                if ((i & 12582912) != 0) {
                    i14 |= ((i3 & 128) == 0 || !c7639sQ.g(e92)) ? 4194304 : 8388608;
                }
                if ((i & 100663296) != 0) {
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0 || !c7639sQ.f(j)) {
                        i12 = 33554432;
                    } else {
                        i12 = 67108864;
                    }
                    i14 |= i12;
                }
                if ((i & 805306368) == 0) {
                    i14 |= 268435456;
                }
                if ((i2 & 6) == 0) {
                    if ((i3 & 1024) == 0) {
                        jD = j3;
                        int i16 = c7639sQ.f(jD) ? 4 : 2;
                        i9 = i2 | i16;
                    } else {
                        jD = j3;
                    }
                    i9 = i2 | i16;
                } else {
                    jD = j3;
                    i9 = i2;
                }
                if ((i2 & 48) != 0) {
                    i9 |= ((i3 & 2048) == 0 || !c7639sQ.f(j4)) ? 16 : 32;
                }
                i10 = i9 | 3456;
                if ((306783379 & i14) != 306783378 && (i10 & 1171) == 1170 && c7639sQ.F()) {
                    c7639sQ.V();
                    interfaceC3170bi3 = interfaceC3170bi1;
                    e94 = e92;
                    j9 = j;
                    j12 = j4;
                    f3 = f;
                    wz3 = wz;
                    j11 = jD;
                    interfaceC0555Fi9 = interfaceC0555Fi5;
                    interfaceC0555Fi10 = interfaceC0555Fi2;
                    j10 = j2;
                } else {
                    c7639sQ.X();
                    if ((i & 1) != 0 || c7639sQ.D()) {
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        if (i15 != 0) {
                            interfaceC0555Fi4 = null;
                        }
                        if (i5 != 0) {
                            interfaceC0555Fi5 = null;
                        }
                        InterfaceC0555Fi0 interfaceC0555Fi11 = i7 == 0 ? interfaceC0555Fi2 : null;
                        if ((i3 & 128) != 0) {
                            float f4 = H8.a;
                            e92A = I92.a(XZ.a, c7639sQ);
                            i14 &= -29360129;
                        } else {
                            e92A = e92;
                        }
                        if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                            float f5 = H8.a;
                            int i17 = XZ.a;
                            jD2 = BM.d(38, c7639sQ);
                            i14 &= -234881025;
                        } else {
                            jD2 = j;
                        }
                        float f6 = H8.a;
                        long jD4 = BM.d(XZ.f, c7639sQ);
                        int i18 = (-1879048193) & i14;
                        if ((1024 & i3) != 0) {
                            jD = BM.d(XZ.b, c7639sQ);
                            i10 &= -15;
                        }
                        if ((2048 & i3) != 0) {
                            jD3 = BM.d(XZ.d, c7639sQ);
                            i10 &= -113;
                        } else {
                            jD3 = j4;
                        }
                        f2 = H8.a;
                        i11 = i18;
                        wz2 = new WZ(7);
                        j5 = jD;
                        e93 = e92A;
                        j6 = jD2;
                        j7 = jD4;
                        j8 = jD3;
                        interfaceC0555Fi6 = interfaceC0555Fi4;
                        interfaceC0555Fi7 = interfaceC0555Fi5;
                        interfaceC3170bi2 = c2527Yh1;
                        interfaceC0555Fi8 = interfaceC0555Fi11;
                    } else {
                        c7639sQ.V();
                        if ((i3 & 128) != 0) {
                            i14 &= -29360129;
                        }
                        if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                            i14 &= -234881025;
                        }
                        i11 = i14 & (-1879048193);
                        if ((1024 & i3) != 0) {
                            i10 &= -15;
                        }
                        if ((2048 & i3) != 0) {
                            i10 &= -113;
                        }
                        interfaceC3170bi2 = interfaceC3170bi1;
                        interfaceC0555Fi8 = interfaceC0555Fi2;
                        e93 = e92;
                        j6 = j;
                        j7 = j2;
                        j8 = j4;
                        f2 = f;
                        wz2 = wz;
                        interfaceC0555Fi6 = interfaceC0555Fi4;
                        j5 = jD;
                        interfaceC0555Fi7 = interfaceC0555Fi5;
                    }
                    c7639sQ.s();
                    U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
                    interfaceC3170bi3 = interfaceC3170bi2;
                    interfaceC0555Fi4 = interfaceC0555Fi6;
                    interfaceC0555Fi9 = interfaceC0555Fi7;
                    interfaceC0555Fi10 = interfaceC0555Fi8;
                    e94 = e93;
                    j9 = j6;
                    j10 = j7;
                    j11 = j5;
                    j12 = j8;
                    f3 = f2;
                    wz3 = wz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new L9(interfaceC0035Ai0, jn, interfaceC3170bi3, interfaceC0555Fi4, interfaceC0555Fi9, interfaceC0555Fi10, interfaceC0555Fi3, e94, j9, j10, j11, j12, f3, wz3, i, i2, i3);
                }
            }
            i14 |= 24576;
            interfaceC0555Fi5 = interfaceC0555Fi1;
            i7 = i3 & 32;
            if (i7 != 0) {
                i14 |= 196608;
            } else if ((i & 196608) == 0) {
                if (c7639sQ.i(interfaceC0555Fi2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i14 |= i8;
            }
            if ((i & 1572864) == 0) {
                if (c7639sQ.i(interfaceC0555Fi3)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i14 |= i13;
            }
            if ((i & 12582912) != 0) {
                i14 |= ((i3 & 128) == 0 || !c7639sQ.g(e92)) ? 4194304 : 8388608;
            }
            if ((i & 100663296) != 0) {
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                    i12 = 33554432;
                } else {
                    i12 = 33554432;
                }
                i14 |= i12;
            }
            if ((i & 805306368) == 0) {
                i14 |= 268435456;
            }
            if ((i2 & 6) == 0) {
                if ((i3 & 1024) == 0) {
                    jD = j3;
                    if (c7639sQ.f(jD)) {
                    }
                    i9 = i2 | i16;
                } else {
                    jD = j3;
                }
                i9 = i2 | i16;
            } else {
                jD = j3;
                i9 = i2;
            }
            if ((i2 & 48) != 0) {
                i9 |= ((i3 & 2048) == 0 || !c7639sQ.f(j4)) ? 16 : 32;
            }
            i10 = i9 | 3456;
            if ((306783379 & i14) != 306783378) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f7 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f8 = H8.a;
                        int i19 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f9 = H8.a;
                    long jD5 = BM.d(XZ.f, c7639sQ);
                    int i110 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i110;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD5;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh2;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                } else {
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f10 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f11 = H8.a;
                        int i111 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f12 = H8.a;
                    long jD6 = BM.d(XZ.f, c7639sQ);
                    int i112 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i112;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD6;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh3;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                }
                c7639sQ.s();
                U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
                interfaceC3170bi3 = interfaceC3170bi2;
                interfaceC0555Fi4 = interfaceC0555Fi6;
                interfaceC0555Fi9 = interfaceC0555Fi7;
                interfaceC0555Fi10 = interfaceC0555Fi8;
                e94 = e93;
                j9 = j6;
                j10 = j7;
                j11 = j5;
                j12 = j8;
                f3 = f2;
                wz3 = wz2;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f13 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f14 = H8.a;
                        int i113 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f15 = H8.a;
                    long jD7 = BM.d(XZ.f, c7639sQ);
                    int i114 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i114;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD7;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh4;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                } else {
                    C2527Yh1 c2527Yh5 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f16 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f17 = H8.a;
                        int i115 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f18 = H8.a;
                    long jD8 = BM.d(XZ.f, c7639sQ);
                    int i116 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i116;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD8;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh5;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                }
                c7639sQ.s();
                U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
                interfaceC3170bi3 = interfaceC3170bi2;
                interfaceC0555Fi4 = interfaceC0555Fi6;
                interfaceC0555Fi9 = interfaceC0555Fi7;
                interfaceC0555Fi10 = interfaceC0555Fi8;
                e94 = e93;
                j9 = j6;
                j10 = j7;
                j11 = j5;
                j12 = j8;
                f3 = f2;
                wz3 = wz2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new L9(interfaceC0035Ai0, jn, interfaceC3170bi3, interfaceC0555Fi4, interfaceC0555Fi9, interfaceC0555Fi10, interfaceC0555Fi3, e94, j9, j10, j11, j12, f3, wz3, i, i2, i3);
            }
        }
        i14 = i4 | 3456;
        interfaceC0555Fi4 = interfaceC0555Fi0;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & 24576) == 0) {
                interfaceC0555Fi5 = interfaceC0555Fi1;
                if (c7639sQ.i(interfaceC0555Fi5)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i14 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i14 |= 196608;
            } else if ((i & 196608) == 0) {
                if (c7639sQ.i(interfaceC0555Fi2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i14 |= i8;
            }
            if ((i & 1572864) == 0) {
                if (c7639sQ.i(interfaceC0555Fi3)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i14 |= i13;
            }
            if ((i & 12582912) != 0) {
                i14 |= ((i3 & 128) == 0 || !c7639sQ.g(e92)) ? 4194304 : 8388608;
            }
            if ((i & 100663296) != 0) {
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                    i12 = 33554432;
                } else {
                    i12 = 33554432;
                }
                i14 |= i12;
            }
            if ((i & 805306368) == 0) {
                i14 |= 268435456;
            }
            if ((i2 & 6) == 0) {
                if ((i3 & 1024) == 0) {
                    jD = j3;
                    if (c7639sQ.f(jD)) {
                    }
                    i9 = i2 | i16;
                } else {
                    jD = j3;
                }
                i9 = i2 | i16;
            } else {
                jD = j3;
                i9 = i2;
            }
            if ((i2 & 48) != 0) {
                i9 |= ((i3 & 2048) == 0 || !c7639sQ.f(j4)) ? 16 : 32;
            }
            i10 = i9 | 3456;
            if ((306783379 & i14) != 306783378) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    C2527Yh1 c2527Yh6 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f19 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f110 = H8.a;
                        int i117 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f111 = H8.a;
                    long jD9 = BM.d(XZ.f, c7639sQ);
                    int i118 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i118;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD9;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh6;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                } else {
                    C2527Yh1 c2527Yh7 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f112 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f113 = H8.a;
                        int i119 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f114 = H8.a;
                    long jD10 = BM.d(XZ.f, c7639sQ);
                    int i1110 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i1110;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD10;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh7;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                }
                c7639sQ.s();
                U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
                interfaceC3170bi3 = interfaceC3170bi2;
                interfaceC0555Fi4 = interfaceC0555Fi6;
                interfaceC0555Fi9 = interfaceC0555Fi7;
                interfaceC0555Fi10 = interfaceC0555Fi8;
                e94 = e93;
                j9 = j6;
                j10 = j7;
                j11 = j5;
                j12 = j8;
                f3 = f2;
                wz3 = wz2;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    C2527Yh1 c2527Yh8 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f115 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f116 = H8.a;
                        int i1111 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f117 = H8.a;
                    long jD11 = BM.d(XZ.f, c7639sQ);
                    int i1112 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i1112;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD11;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh8;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                } else {
                    C2527Yh1 c2527Yh9 = C2527Yh1.b;
                    if (i15 != 0) {
                        interfaceC0555Fi4 = null;
                    }
                    if (i5 != 0) {
                        interfaceC0555Fi5 = null;
                    }
                    if (i7 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        float f118 = H8.a;
                        e92A = I92.a(XZ.a, c7639sQ);
                        i14 &= -29360129;
                    } else {
                        e92A = e92;
                    }
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        float f119 = H8.a;
                        int i1113 = XZ.a;
                        jD2 = BM.d(38, c7639sQ);
                        i14 &= -234881025;
                    } else {
                        jD2 = j;
                    }
                    float f1110 = H8.a;
                    long jD12 = BM.d(XZ.f, c7639sQ);
                    int i1114 = (-1879048193) & i14;
                    if ((1024 & i3) != 0) {
                        jD = BM.d(XZ.b, c7639sQ);
                        i10 &= -15;
                    }
                    if ((2048 & i3) != 0) {
                        jD3 = BM.d(XZ.d, c7639sQ);
                        i10 &= -113;
                    } else {
                        jD3 = j4;
                    }
                    f2 = H8.a;
                    i11 = i1114;
                    wz2 = new WZ(7);
                    j5 = jD;
                    e93 = e92A;
                    j6 = jD2;
                    j7 = jD12;
                    j8 = jD3;
                    interfaceC0555Fi6 = interfaceC0555Fi4;
                    interfaceC0555Fi7 = interfaceC0555Fi5;
                    interfaceC3170bi2 = c2527Yh9;
                    interfaceC0555Fi8 = interfaceC0555Fi11;
                }
                c7639sQ.s();
                U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
                interfaceC3170bi3 = interfaceC3170bi2;
                interfaceC0555Fi4 = interfaceC0555Fi6;
                interfaceC0555Fi9 = interfaceC0555Fi7;
                interfaceC0555Fi10 = interfaceC0555Fi8;
                e94 = e93;
                j9 = j6;
                j10 = j7;
                j11 = j5;
                j12 = j8;
                f3 = f2;
                wz3 = wz2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new L9(interfaceC0035Ai0, jn, interfaceC3170bi3, interfaceC0555Fi4, interfaceC0555Fi9, interfaceC0555Fi10, interfaceC0555Fi3, e94, j9, j10, j11, j12, f3, wz3, i, i2, i3);
            }
        }
        i14 |= 24576;
        interfaceC0555Fi5 = interfaceC0555Fi1;
        i7 = i3 & 32;
        if (i7 != 0) {
            i14 |= 196608;
        } else if ((i & 196608) == 0) {
            if (c7639sQ.i(interfaceC0555Fi2)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i14 |= i8;
        }
        if ((i & 1572864) == 0) {
            if (c7639sQ.i(interfaceC0555Fi3)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i14 |= i13;
        }
        if ((i & 12582912) != 0) {
            i14 |= ((i3 & 128) == 0 || !c7639sQ.g(e92)) ? 4194304 : 8388608;
        }
        if ((i & 100663296) != 0) {
            if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                i12 = 33554432;
            } else {
                i12 = 33554432;
            }
            i14 |= i12;
        }
        if ((i & 805306368) == 0) {
            i14 |= 268435456;
        }
        if ((i2 & 6) == 0) {
            if ((i3 & 1024) == 0) {
                jD = j3;
                if (c7639sQ.f(jD)) {
                }
                i9 = i2 | i16;
            } else {
                jD = j3;
            }
            i9 = i2 | i16;
        } else {
            jD = j3;
            i9 = i2;
        }
        if ((i2 & 48) != 0) {
            i9 |= ((i3 & 2048) == 0 || !c7639sQ.f(j4)) ? 16 : 32;
        }
        i10 = i9 | 3456;
        if ((306783379 & i14) != 306783378) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                C2527Yh1 c2527Yh10 = C2527Yh1.b;
                if (i15 != 0) {
                    interfaceC0555Fi4 = null;
                }
                if (i5 != 0) {
                    interfaceC0555Fi5 = null;
                }
                if (i7 == 0) {
                }
                if ((i3 & 128) != 0) {
                    float f1111 = H8.a;
                    e92A = I92.a(XZ.a, c7639sQ);
                    i14 &= -29360129;
                } else {
                    e92A = e92;
                }
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                    float f1112 = H8.a;
                    int i1115 = XZ.a;
                    jD2 = BM.d(38, c7639sQ);
                    i14 &= -234881025;
                } else {
                    jD2 = j;
                }
                float f1113 = H8.a;
                long jD13 = BM.d(XZ.f, c7639sQ);
                int i1116 = (-1879048193) & i14;
                if ((1024 & i3) != 0) {
                    jD = BM.d(XZ.b, c7639sQ);
                    i10 &= -15;
                }
                if ((2048 & i3) != 0) {
                    jD3 = BM.d(XZ.d, c7639sQ);
                    i10 &= -113;
                } else {
                    jD3 = j4;
                }
                f2 = H8.a;
                i11 = i1116;
                wz2 = new WZ(7);
                j5 = jD;
                e93 = e92A;
                j6 = jD2;
                j7 = jD13;
                j8 = jD3;
                interfaceC0555Fi6 = interfaceC0555Fi4;
                interfaceC0555Fi7 = interfaceC0555Fi5;
                interfaceC3170bi2 = c2527Yh10;
                interfaceC0555Fi8 = interfaceC0555Fi11;
            } else {
                C2527Yh1 c2527Yh11 = C2527Yh1.b;
                if (i15 != 0) {
                    interfaceC0555Fi4 = null;
                }
                if (i5 != 0) {
                    interfaceC0555Fi5 = null;
                }
                if (i7 == 0) {
                }
                if ((i3 & 128) != 0) {
                    float f1114 = H8.a;
                    e92A = I92.a(XZ.a, c7639sQ);
                    i14 &= -29360129;
                } else {
                    e92A = e92;
                }
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                    float f1115 = H8.a;
                    int i1117 = XZ.a;
                    jD2 = BM.d(38, c7639sQ);
                    i14 &= -234881025;
                } else {
                    jD2 = j;
                }
                float f1116 = H8.a;
                long jD14 = BM.d(XZ.f, c7639sQ);
                int i1118 = (-1879048193) & i14;
                if ((1024 & i3) != 0) {
                    jD = BM.d(XZ.b, c7639sQ);
                    i10 &= -15;
                }
                if ((2048 & i3) != 0) {
                    jD3 = BM.d(XZ.d, c7639sQ);
                    i10 &= -113;
                } else {
                    jD3 = j4;
                }
                f2 = H8.a;
                i11 = i1118;
                wz2 = new WZ(7);
                j5 = jD;
                e93 = e92A;
                j6 = jD2;
                j7 = jD14;
                j8 = jD3;
                interfaceC0555Fi6 = interfaceC0555Fi4;
                interfaceC0555Fi7 = interfaceC0555Fi5;
                interfaceC3170bi2 = c2527Yh11;
                interfaceC0555Fi8 = interfaceC0555Fi11;
            }
            c7639sQ.s();
            U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
            interfaceC3170bi3 = interfaceC3170bi2;
            interfaceC0555Fi4 = interfaceC0555Fi6;
            interfaceC0555Fi9 = interfaceC0555Fi7;
            interfaceC0555Fi10 = interfaceC0555Fi8;
            e94 = e93;
            j9 = j6;
            j10 = j7;
            j11 = j5;
            j12 = j8;
            f3 = f2;
            wz3 = wz2;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                C2527Yh1 c2527Yh12 = C2527Yh1.b;
                if (i15 != 0) {
                    interfaceC0555Fi4 = null;
                }
                if (i5 != 0) {
                    interfaceC0555Fi5 = null;
                }
                if (i7 == 0) {
                }
                if ((i3 & 128) != 0) {
                    float f1117 = H8.a;
                    e92A = I92.a(XZ.a, c7639sQ);
                    i14 &= -29360129;
                } else {
                    e92A = e92;
                }
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                    float f1118 = H8.a;
                    int i1119 = XZ.a;
                    jD2 = BM.d(38, c7639sQ);
                    i14 &= -234881025;
                } else {
                    jD2 = j;
                }
                float f1119 = H8.a;
                long jD15 = BM.d(XZ.f, c7639sQ);
                int i11110 = (-1879048193) & i14;
                if ((1024 & i3) != 0) {
                    jD = BM.d(XZ.b, c7639sQ);
                    i10 &= -15;
                }
                if ((2048 & i3) != 0) {
                    jD3 = BM.d(XZ.d, c7639sQ);
                    i10 &= -113;
                } else {
                    jD3 = j4;
                }
                f2 = H8.a;
                i11 = i11110;
                wz2 = new WZ(7);
                j5 = jD;
                e93 = e92A;
                j6 = jD2;
                j7 = jD15;
                j8 = jD3;
                interfaceC0555Fi6 = interfaceC0555Fi4;
                interfaceC0555Fi7 = interfaceC0555Fi5;
                interfaceC3170bi2 = c2527Yh12;
                interfaceC0555Fi8 = interfaceC0555Fi11;
            } else {
                C2527Yh1 c2527Yh13 = C2527Yh1.b;
                if (i15 != 0) {
                    interfaceC0555Fi4 = null;
                }
                if (i5 != 0) {
                    interfaceC0555Fi5 = null;
                }
                if (i7 == 0) {
                }
                if ((i3 & 128) != 0) {
                    float f11110 = H8.a;
                    e92A = I92.a(XZ.a, c7639sQ);
                    i14 &= -29360129;
                } else {
                    e92A = e92;
                }
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                    float f11111 = H8.a;
                    int i11111 = XZ.a;
                    jD2 = BM.d(38, c7639sQ);
                    i14 &= -234881025;
                } else {
                    jD2 = j;
                }
                float f11112 = H8.a;
                long jD16 = BM.d(XZ.f, c7639sQ);
                int i11112 = (-1879048193) & i14;
                if ((1024 & i3) != 0) {
                    jD = BM.d(XZ.b, c7639sQ);
                    i10 &= -15;
                }
                if ((2048 & i3) != 0) {
                    jD3 = BM.d(XZ.d, c7639sQ);
                    i10 &= -113;
                } else {
                    jD3 = j4;
                }
                f2 = H8.a;
                i11 = i11112;
                wz2 = new WZ(7);
                j5 = jD;
                e93 = e92A;
                j6 = jD2;
                j7 = jD16;
                j8 = jD3;
                interfaceC0555Fi6 = interfaceC0555Fi4;
                interfaceC0555Fi7 = interfaceC0555Fi5;
                interfaceC3170bi2 = c2527Yh13;
                interfaceC0555Fi8 = interfaceC0555Fi11;
            }
            c7639sQ.s();
            U8.c(interfaceC0035Ai0, jn, interfaceC3170bi2, interfaceC0555Fi6, interfaceC0555Fi7, interfaceC0555Fi8, interfaceC0555Fi3, e93, j6, j7, j5, j8, f2, wz2, c7639sQ, i11 & 2147483646, i10 & 8190);
            interfaceC3170bi3 = interfaceC3170bi2;
            interfaceC0555Fi4 = interfaceC0555Fi6;
            interfaceC0555Fi9 = interfaceC0555Fi7;
            interfaceC0555Fi10 = interfaceC0555Fi8;
            e94 = e93;
            j9 = j6;
            j10 = j7;
            j11 = j5;
            j12 = j8;
            f3 = f2;
            wz3 = wz2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new L9(interfaceC0035Ai0, jn, interfaceC3170bi3, interfaceC0555Fi4, interfaceC0555Fi9, interfaceC0555Fi10, interfaceC0555Fi3, e94, j9, j10, j11, j12, f3, wz3, i, i2, i3);
        }
    }

    public static void b(float[] fArr, int i) {
        float fSqrt = (3.0f - ((float) Math.sqrt(5.0f))) * 3.1415927f;
        for (int i2 = 0; i2 < i; i2++) {
            float f = i2;
            float f2 = 1.0f - ((f / (i - 1.0f)) * 2.0f);
            float fSqrt2 = (float) Math.sqrt(AbstractC9316yf3.b(1.0f - (f2 * f2), 0.0f));
            int i3 = i2 * 3;
            double d = f * fSqrt;
            fArr[i3] = ((float) Math.cos(d)) * fSqrt2;
            fArr[i3 + 1] = f2;
            fArr[i3 + 2] = ((float) Math.sin(d)) * fSqrt2;
        }
    }

    public static float c(int i, int i2) {
        int i3 = (i2 * 668265263) + (i * 374761393);
        int i4 = ((i3 >>> 13) ^ i3) * 1274126177;
        return ((i4 ^ (i4 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f;
    }

    public static float d(float f, float f2, float f3, float f4, float f5, float f6, float f7, float[] fArr) {
        float f8 = (f3 * f4) + (f * f5);
        float f9 = (f3 * f5) + ((-f) * f4);
        float f10 = (f2 * f7) - (f9 * f6);
        float f11 = (f9 * f7) + (f2 * f6);
        fArr[0] = f8;
        fArr[1] = f10;
        return f11;
    }
}
