package defpackage;

import androidx.compose.foundation.c;
import androidx.compose.foundation.layout.d;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.layout.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Nc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1364Nc2 {
    public static final float a = AbstractC1676Qc2.d;
    public static final float b;
    public static final long c;
    public static final float d;
    public static final float e;

    static {
        float f = AbstractC1676Qc2.c;
        b = f;
        c = AbstractC5143j53.a(f, AbstractC1676Qc2.b);
        d = AbstractC1676Qc2.a;
        e = 2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0179  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void a(float f, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C7875tI c7875tI, int i, InterfaceC0035Ai0 interfaceC0035Ai0, C0117Bc2 c0117Bc2, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i2, int i3) {
        int i4;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i10;
        int i11;
        InterfaceC3170bi1 interfaceC3170bi3;
        Object objQ;
        InterfaceC3170bi1 interfaceC3170bi4;
        C1703Qj1 c1703Qj2;
        boolean z2;
        InterfaceC3170bi1 interfaceC3170bi5;
        int i12;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        boolean z3;
        C1703Qj1 c1703Qj3;
        BO1 bo1V;
        int i13;
        int i14;
        c7639sQ.d0(-202044027);
        if ((i2 & 6) == 0) {
            i4 = (c7639sQ.d(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        int i15 = i3 & 4;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i4 |= c7639sQ.g(interfaceC3170bi2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i5 = i4 | 3072;
            if ((i2 & 24576) == 0) {
                if (c7639sQ.g(c7875tI)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i5 |= i14;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    i7 = i;
                    if (c7639sQ.e(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    if ((1572864 & i2) == 0) {
                        interfaceC0035Ai1 = interfaceC0035Ai0;
                        if (c7639sQ.i(interfaceC0035Ai1)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((12582912 & i2) == 0) {
                        if (c7639sQ.g(c0117Bc2)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i5 |= i13;
                    }
                    i11 = i5 | 100663296;
                    if ((38347923 & i11) == 38347922 || !c7639sQ.F()) {
                        c7639sQ.X();
                        if ((i2 & 1) != 0 || c7639sQ.D()) {
                            if (i15 != 0) {
                                interfaceC3170bi3 = C2527Yh1.b;
                            } else {
                                interfaceC3170bi3 = interfaceC3170bi2;
                            }
                            if (i6 != 0) {
                                i7 = 0;
                            }
                            if (i9 != 0) {
                                interfaceC0035Ai1 = null;
                            }
                            objQ = c7639sQ.Q();
                            if (objQ == C6300nQ.a) {
                                objQ = AbstractC1329Mu.a(c7639sQ);
                            }
                            interfaceC3170bi4 = interfaceC3170bi3;
                            c1703Qj2 = (C1703Qj1) objQ;
                            z2 = true;
                        } else {
                            c7639sQ.V();
                            z2 = z;
                            c1703Qj2 = c1703Qj1;
                            interfaceC3170bi4 = interfaceC3170bi2;
                        }
                        int i16 = i7;
                        InterfaceC0035Ai0 interfaceC0035Ai3 = interfaceC0035Ai1;
                        c7639sQ.s();
                        int i17 = i11 >> 6;
                        b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai3, c0117Bc2, c1703Qj2, i16, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i17) | (458752 & i17) | (i17 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                        interfaceC3170bi5 = interfaceC3170bi4;
                        i12 = i16;
                        interfaceC0035Ai2 = interfaceC0035Ai3;
                        z3 = z2;
                        c1703Qj3 = c1703Qj2;
                    } else {
                        c7639sQ.V();
                        c1703Qj3 = c1703Qj1;
                        interfaceC3170bi5 = interfaceC3170bi2;
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        i12 = i7;
                        z3 = z;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
                    }
                }
                i5 |= 1572864;
                interfaceC0035Ai1 = interfaceC0035Ai0;
                if ((12582912 & i2) == 0) {
                    if (c7639sQ.g(c0117Bc2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
                i11 = i5 | 100663296;
                if ((38347923 & i11) == 38347922) {
                    c7639sQ.X();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    } else {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    }
                    int i18 = i7;
                    InterfaceC0035Ai0 interfaceC0035Ai4 = interfaceC0035Ai1;
                    c7639sQ.s();
                    int i19 = i11 >> 6;
                    b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai4, c0117Bc2, c1703Qj2, i18, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                    interfaceC3170bi5 = interfaceC3170bi4;
                    i12 = i18;
                    interfaceC0035Ai2 = interfaceC0035Ai4;
                    z3 = z2;
                    c1703Qj3 = c1703Qj2;
                } else {
                    c7639sQ.X();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    } else {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    }
                    int i110 = i7;
                    InterfaceC0035Ai0 interfaceC0035Ai5 = interfaceC0035Ai1;
                    c7639sQ.s();
                    int i111 = i11 >> 6;
                    b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai5, c0117Bc2, c1703Qj2, i110, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                    interfaceC3170bi5 = interfaceC3170bi4;
                    i12 = i110;
                    interfaceC0035Ai2 = interfaceC0035Ai5;
                    z3 = z2;
                    c1703Qj3 = c1703Qj2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
                }
            }
            i5 |= 196608;
            i7 = i;
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    interfaceC0035Ai1 = interfaceC0035Ai0;
                    if (c7639sQ.i(interfaceC0035Ai1)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((12582912 & i2) == 0) {
                    if (c7639sQ.g(c0117Bc2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
                i11 = i5 | 100663296;
                if ((38347923 & i11) == 38347922) {
                    c7639sQ.X();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    } else {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    }
                    int i112 = i7;
                    InterfaceC0035Ai0 interfaceC0035Ai6 = interfaceC0035Ai1;
                    c7639sQ.s();
                    int i113 = i11 >> 6;
                    b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai6, c0117Bc2, c1703Qj2, i112, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                    interfaceC3170bi5 = interfaceC3170bi4;
                    i12 = i112;
                    interfaceC0035Ai2 = interfaceC0035Ai6;
                    z3 = z2;
                    c1703Qj3 = c1703Qj2;
                } else {
                    c7639sQ.X();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    } else {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    }
                    int i114 = i7;
                    InterfaceC0035Ai0 interfaceC0035Ai7 = interfaceC0035Ai1;
                    c7639sQ.s();
                    int i115 = i11 >> 6;
                    b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai7, c0117Bc2, c1703Qj2, i114, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                    interfaceC3170bi5 = interfaceC3170bi4;
                    i12 = i114;
                    interfaceC0035Ai2 = interfaceC0035Ai7;
                    z3 = z2;
                    c1703Qj3 = c1703Qj2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
                }
            }
            i5 |= 1572864;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            if ((12582912 & i2) == 0) {
                if (c7639sQ.g(c0117Bc2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
            i11 = i5 | 100663296;
            if ((38347923 & i11) == 38347922) {
                c7639sQ.X();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                } else {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                }
                int i116 = i7;
                InterfaceC0035Ai0 interfaceC0035Ai8 = interfaceC0035Ai1;
                c7639sQ.s();
                int i117 = i11 >> 6;
                b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai8, c0117Bc2, c1703Qj2, i116, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i117) | (458752 & i117) | (i117 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                interfaceC3170bi5 = interfaceC3170bi4;
                i12 = i116;
                interfaceC0035Ai2 = interfaceC0035Ai8;
                z3 = z2;
                c1703Qj3 = c1703Qj2;
            } else {
                c7639sQ.X();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                } else {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                }
                int i118 = i7;
                InterfaceC0035Ai0 interfaceC0035Ai9 = interfaceC0035Ai1;
                c7639sQ.s();
                int i119 = i11 >> 6;
                b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai9, c0117Bc2, c1703Qj2, i118, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i119) | (458752 & i119) | (i119 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                interfaceC3170bi5 = interfaceC3170bi4;
                i12 = i118;
                interfaceC0035Ai2 = interfaceC0035Ai9;
                z3 = z2;
                c1703Qj3 = c1703Qj2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
            }
        }
        i4 |= 384;
        interfaceC3170bi2 = interfaceC3170bi1;
        i5 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            if (c7639sQ.g(c7875tI)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i5 |= i14;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                i7 = i;
                if (c7639sQ.e(i7)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    interfaceC0035Ai1 = interfaceC0035Ai0;
                    if (c7639sQ.i(interfaceC0035Ai1)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((12582912 & i2) == 0) {
                    if (c7639sQ.g(c0117Bc2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i5 |= i13;
                }
                i11 = i5 | 100663296;
                if ((38347923 & i11) == 38347922) {
                    c7639sQ.X();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    } else {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    }
                    int i1110 = i7;
                    InterfaceC0035Ai0 interfaceC0035Ai10 = interfaceC0035Ai1;
                    c7639sQ.s();
                    int i1111 = i11 >> 6;
                    b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai10, c0117Bc2, c1703Qj2, i1110, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i1111) | (458752 & i1111) | (i1111 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                    interfaceC3170bi5 = interfaceC3170bi4;
                    i12 = i1110;
                    interfaceC0035Ai2 = interfaceC0035Ai10;
                    z3 = z2;
                    c1703Qj3 = c1703Qj2;
                } else {
                    c7639sQ.X();
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    } else {
                        if (i15 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            interfaceC0035Ai1 = null;
                        }
                        objQ = c7639sQ.Q();
                        if (objQ == C6300nQ.a) {
                            objQ = AbstractC1329Mu.a(c7639sQ);
                        }
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c1703Qj2 = (C1703Qj1) objQ;
                        z2 = true;
                    }
                    int i1112 = i7;
                    InterfaceC0035Ai0 interfaceC0035Ai11 = interfaceC0035Ai1;
                    c7639sQ.s();
                    int i1113 = i11 >> 6;
                    b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai11, c0117Bc2, c1703Qj2, i1112, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i1113) | (458752 & i1113) | (i1113 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                    interfaceC3170bi5 = interfaceC3170bi4;
                    i12 = i1112;
                    interfaceC0035Ai2 = interfaceC0035Ai11;
                    z3 = z2;
                    c1703Qj3 = c1703Qj2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
                }
            }
            i5 |= 1572864;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            if ((12582912 & i2) == 0) {
                if (c7639sQ.g(c0117Bc2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
            i11 = i5 | 100663296;
            if ((38347923 & i11) == 38347922) {
                c7639sQ.X();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                } else {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                }
                int i1114 = i7;
                InterfaceC0035Ai0 interfaceC0035Ai12 = interfaceC0035Ai1;
                c7639sQ.s();
                int i1115 = i11 >> 6;
                b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai12, c0117Bc2, c1703Qj2, i1114, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i1115) | (458752 & i1115) | (i1115 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                interfaceC3170bi5 = interfaceC3170bi4;
                i12 = i1114;
                interfaceC0035Ai2 = interfaceC0035Ai12;
                z3 = z2;
                c1703Qj3 = c1703Qj2;
            } else {
                c7639sQ.X();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                } else {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                }
                int i1116 = i7;
                InterfaceC0035Ai0 interfaceC0035Ai13 = interfaceC0035Ai1;
                c7639sQ.s();
                int i1117 = i11 >> 6;
                b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai13, c0117Bc2, c1703Qj2, i1116, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i1117) | (458752 & i1117) | (i1117 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                interfaceC3170bi5 = interfaceC3170bi4;
                i12 = i1116;
                interfaceC0035Ai2 = interfaceC0035Ai13;
                z3 = z2;
                c1703Qj3 = c1703Qj2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
            }
        }
        i5 |= 196608;
        i7 = i;
        i9 = i3 & 64;
        if (i9 != 0) {
            if ((1572864 & i2) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                if (c7639sQ.i(interfaceC0035Ai1)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((12582912 & i2) == 0) {
                if (c7639sQ.g(c0117Bc2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            }
            i11 = i5 | 100663296;
            if ((38347923 & i11) == 38347922) {
                c7639sQ.X();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                } else {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                }
                int i1118 = i7;
                InterfaceC0035Ai0 interfaceC0035Ai14 = interfaceC0035Ai1;
                c7639sQ.s();
                int i1119 = i11 >> 6;
                b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai14, c0117Bc2, c1703Qj2, i1118, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i1119) | (458752 & i1119) | (i1119 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                interfaceC3170bi5 = interfaceC3170bi4;
                i12 = i1118;
                interfaceC0035Ai2 = interfaceC0035Ai14;
                z3 = z2;
                c1703Qj3 = c1703Qj2;
            } else {
                c7639sQ.X();
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                } else {
                    if (i15 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        interfaceC0035Ai1 = null;
                    }
                    objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = AbstractC1329Mu.a(c7639sQ);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c1703Qj2 = (C1703Qj1) objQ;
                    z2 = true;
                }
                int i11110 = i7;
                InterfaceC0035Ai0 interfaceC0035Ai15 = interfaceC0035Ai1;
                c7639sQ.s();
                int i11111 = i11 >> 6;
                b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai15, c0117Bc2, c1703Qj2, i11110, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i11111) | (458752 & i11111) | (i11111 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
                interfaceC3170bi5 = interfaceC3170bi4;
                i12 = i11110;
                interfaceC0035Ai2 = interfaceC0035Ai15;
                z3 = z2;
                c1703Qj3 = c1703Qj2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
            }
        }
        i5 |= 1572864;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        if ((12582912 & i2) == 0) {
            if (c7639sQ.g(c0117Bc2)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i5 |= i13;
        }
        i11 = i5 | 100663296;
        if ((38347923 & i11) == 38347922) {
            c7639sQ.X();
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    interfaceC0035Ai1 = null;
                }
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c1703Qj2 = (C1703Qj1) objQ;
                z2 = true;
            } else {
                if (i15 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    interfaceC0035Ai1 = null;
                }
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c1703Qj2 = (C1703Qj1) objQ;
                z2 = true;
            }
            int i11112 = i7;
            InterfaceC0035Ai0 interfaceC0035Ai16 = interfaceC0035Ai1;
            c7639sQ.s();
            int i11113 = i11 >> 6;
            b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai16, c0117Bc2, c1703Qj2, i11112, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i11113) | (458752 & i11113) | (i11113 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
            interfaceC3170bi5 = interfaceC3170bi4;
            i12 = i11112;
            interfaceC0035Ai2 = interfaceC0035Ai16;
            z3 = z2;
            c1703Qj3 = c1703Qj2;
        } else {
            c7639sQ.X();
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    interfaceC0035Ai1 = null;
                }
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c1703Qj2 = (C1703Qj1) objQ;
                z2 = true;
            } else {
                if (i15 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    interfaceC0035Ai1 = null;
                }
                objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c1703Qj2 = (C1703Qj1) objQ;
                z2 = true;
            }
            int i11114 = i7;
            InterfaceC0035Ai0 interfaceC0035Ai17 = interfaceC0035Ai1;
            c7639sQ.s();
            int i11115 = i11 >> 6;
            b(f, interfaceC0139Bi0, interfaceC3170bi4, z2, interfaceC0035Ai17, c0117Bc2, c1703Qj2, i11114, ZF2.m(308249025, c7639sQ, new H80(c1703Qj2, c0117Bc2, z2, 3)), ZF2.m(-1843234110, c7639sQ, new C7689sc(z2, c0117Bc2, 6)), c7875tI, c7639sQ, (i11 & 14) | 905969664 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i11115) | (458752 & i11115) | (i11115 & 3670016) | ((i11 << 6) & 29360128), (i11 >> 12) & 14);
            interfaceC3170bi5 = interfaceC3170bi4;
            i12 = i11114;
            interfaceC0035Ai2 = interfaceC0035Ai17;
            z3 = z2;
            c1703Qj3 = c1703Qj2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0741Hc2(f, interfaceC0139Bi0, interfaceC3170bi5, z3, c7875tI, i12, interfaceC0035Ai2, c0117Bc2, c1703Qj3, i2, i3);
        }
    }

    public static final void b(float f, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C0117Bc2 c0117Bc2, C1703Qj1 c1703Qj1, int i, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, C7875tI c7875tI, C7639sQ c7639sQ, int i2, int i3) {
        int i4;
        int i5;
        c7639sQ.d0(1191170377);
        if ((i2 & 6) == 0) {
            i4 = (c7639sQ.d(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= c7639sQ.g(c0117Bc2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= c7639sQ.g(c1703Qj1) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= c7639sQ.e(i) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= c7639sQ.i(interfaceC0659Gi0) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= c7639sQ.i(interfaceC0659Gi1) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (c7639sQ.g(c7875tI) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i2 & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            boolean z2 = ((29360128 & i4) == 8388608) | ((((i5 & 14) ^ 6) > 4 && c7639sQ.g(c7875tI)) || (i5 & 6) == 4);
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C1572Pc2(f, i, interfaceC0035Ai0, c7875tI);
                c7639sQ.l0(objQ);
            }
            C1572Pc2 c1572Pc2 = (C1572Pc2) objQ;
            c1572Pc2.P = interfaceC0035Ai0;
            c1572Pc2.S = interfaceC0139Bi0;
            c1572Pc2.d(f);
            int i6 = ((i4 >> 3) & 1008) | ((i4 >> 6) & 57344);
            int i7 = i4 >> 9;
            c(c1572Pc2, interfaceC3170bi1, z, null, c1703Qj1, interfaceC0659Gi0, interfaceC0659Gi1, c7639sQ, i6 | (458752 & i7) | (i7 & 3670016));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0845Ic2(f, interfaceC0139Bi0, interfaceC3170bi1, z, interfaceC0035Ai0, c0117Bc2, c1703Qj1, i, interfaceC0659Gi0, interfaceC0659Gi1, c7875tI, i2, i3);
        }
    }

    public static final void c(C1572Pc2 c1572Pc2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C0117Bc2 c0117Bc2, C1703Qj1 c1703Qj1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        C0117Bc2 c0117Bc2E;
        C0117Bc2 c0117Bc3;
        c7639sQ.d0(-1303883986);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(c1572Pc2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.g(c1703Qj1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi1) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
            c0117Bc3 = c0117Bc2;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C0637Gc2 c0637Gc2 = C0637Gc2.a;
                i3 = i2 & (-7169);
                c0117Bc2E = C0637Gc2.e((AM) c7639sQ.l(BM.a));
            } else {
                c7639sQ.V();
                i3 = i2 & (-7169);
                c0117Bc2E = c0117Bc2;
            }
            c7639sQ.s();
            if (c1572Pc2.O < 0) {
                throw new IllegalArgumentException("steps should be >= 0".toString());
            }
            int i4 = i3 >> 3;
            d(interfaceC3170bi1, c1572Pc2, z, c1703Qj1, interfaceC0659Gi0, interfaceC0659Gi1, c7639sQ, (i3 & 896) | (i4 & 14) | ((i3 << 3) & 112) | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            c0117Bc3 = c0117Bc2E;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7426rd(c1572Pc2, interfaceC3170bi1, z, c0117Bc3, c1703Qj1, interfaceC0659Gi0, interfaceC0659Gi1, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:102:0x0269  */
    /* JADX WARN: Code duplicated, block: B:103:0x026d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0288  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x020b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0212  */
    /* JADX WARN: Code duplicated, block: B:92:0x0216  */
    /* JADX WARN: Code duplicated, block: B:97:0x0231  */
    public static final void d(InterfaceC3170bi1 interfaceC3170bi1, C1572Pc2 c1572Pc2, boolean z, C1703Qj1 c1703Qj1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, C7639sQ c7639sQ, int i) {
        int i2;
        C2527Yh1 c2527Yh1;
        InterfaceC3170bi1 suspendPointerInputElement;
        C6536oI c6536oI;
        InterfaceC2611Zc1 interfaceC2611Zc1;
        int i3;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z2;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        C2527Yh1 c2527Yh2;
        boolean zI;
        Object objQ;
        boolean z3;
        C1413Np c1413Np;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i4;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        int i5;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i6;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        char c2 = 2;
        c7639sQ.d0(1390990089);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(c1572Pc2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(c1703Qj1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0659Gi1) ? 131072 : 65536;
        }
        int i7 = i2;
        if ((i7 & 74899) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c1572Pc2.V = c7639sQ.l(CQ.l) == EnumC8144uI0.P;
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            boolean z4 = false;
            if (z) {
                C1260Mc2 c1260Mc2 = new C1260Mc2(c1572Pc2, null);
                C7613sJ1 c7613sJ1 = AbstractC2456Xp2.a;
                c2527Yh1 = c2527Yh3;
                suspendPointerInputElement = new SuspendPointerInputElement(c1572Pc2, c1703Qj1, null, c1260Mc2, 4);
            } else {
                c2527Yh1 = c2527Yh3;
                suspendPointerInputElement = c2527Yh1;
            }
            EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
            boolean z5 = c1572Pc2.V;
            boolean zBooleanValue = ((Boolean) c1572Pc2.Y.getValue()).booleanValue();
            boolean zI2 = c7639sQ.i(c1572Pc2);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (zI2 || objQ2 == c6536oI2) {
                objQ2 = new C8199uW(c1572Pc2, z4, c2);
                c7639sQ.l0(objQ2);
            }
            InterfaceC3170bi1 interfaceC3170bi1A = O20.a(c2527Yh1, c1572Pc2, enumC1855Rv1, z, c1703Qj1, zBooleanValue, (InterfaceC0659Gi0) objQ2, z5, 32);
            C7204qm2 c7204qm2 = AbstractC5709lC0.a;
            InterfaceC3170bi1 interfaceC3170bi1K = AbstractC5673l42.b(d.k(interfaceC3170bi1.k(MinimumInteractiveModifier.b), b, a, 0.0f, 0.0f, 12), false, new NV0(z, c1572Pc2, c2)).k(H1.b);
            float fH = c1572Pc2.R.h();
            C7875tI c7875tI = c1572Pc2.Q;
            C3876eM1 c3876eM1 = new C3876eM1(fH, new C7875tI(c7875tI.a, c7875tI.b), c1572Pc2.O);
            int i8 = 1;
            InterfaceC3170bi1 interfaceC3170bi1K2 = c.a(AbstractC5673l42.b(interfaceC3170bi1K, true, c3876eM1), z, c1703Qj1).k(suspendPointerInputElement).k(interfaceC3170bi1A);
            boolean zI3 = c7639sQ.i(c1572Pc2);
            Object objQ3 = c7639sQ.Q();
            if (zI3) {
                c6536oI = c6536oI2;
            } else {
                c6536oI = c6536oI2;
                if (objQ3 == c6536oI) {
                }
                interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ3;
                i3 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z2 = c7639sQ.a instanceof InterfaceC5041ii;
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c2527Yh2 = c2527Yh1;
                InterfaceC3170bi1 interfaceC3170bi1T = d.t(a.c(c2527Yh2, EnumC0221Cc2.O));
                zI = c7639sQ.i(c1572Pc2);
                objQ = c7639sQ.Q();
                if (!zI || objQ == c6536oI) {
                    z3 = false;
                    objQ = new C0949Jc2(c1572Pc2, 0 == true ? 1 : 0);
                    c7639sQ.l0(objQ);
                } else {
                    z3 = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1T, (InterfaceC0139Bi0) objQ);
                c1413Np = C8289uq0.O;
                interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, z3);
                i4 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                i5 = (i7 >> 3) & 14;
                interfaceC0659Gi0.i(c1572Pc2, c7639sQ, Integer.valueOf(((i7 >> 9) & 112) | i5));
                c7639sQ.r(true);
                InterfaceC3170bi1 interfaceC3170bi1C4 = a.c(c2527Yh2, EnumC0221Cc2.P);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                i6 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C4);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp2, ab1N3);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                interfaceC0659Gi1.i(c1572Pc2, c7639sQ, Integer.valueOf(i5 | ((i7 >> 12) & 112)));
                c7639sQ.r(true);
                c7639sQ.r(true);
            }
            objQ3 = new C2813aO0(c1572Pc2, i8);
            c7639sQ.l0(objQ3);
            interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ3;
            i3 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            } else {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c2527Yh2 = c2527Yh1;
            InterfaceC3170bi1 interfaceC3170bi1T2 = d.t(a.c(c2527Yh2, EnumC0221Cc2.O));
            zI = c7639sQ.i(c1572Pc2);
            objQ = c7639sQ.Q();
            if (zI) {
                z3 = false;
                objQ = new C0949Jc2(c1572Pc2, 0 == true ? 1 : 0);
                c7639sQ.l0(objQ);
            } else {
                z3 = false;
                objQ = new C0949Jc2(c1572Pc2, 0 == true ? 1 : 0);
                c7639sQ.l0(objQ);
            }
            InterfaceC3170bi1 interfaceC3170bi1E2 = a.e(interfaceC3170bi1T2, (InterfaceC0139Bi0) objQ);
            c1413Np = C8289uq0.O;
            interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, z3);
            i4 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            i5 = (i7 >> 3) & 14;
            interfaceC0659Gi0.i(c1572Pc2, c7639sQ, Integer.valueOf(((i7 >> 9) & 112) | i5));
            c7639sQ.r(true);
            InterfaceC3170bi1 interfaceC3170bi1C5 = a.c(c2527Yh2, EnumC0221Cc2.P);
            interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            i6 = c7639sQ.P;
            ab1N3 = c7639sQ.n();
            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1C5);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            } else {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            interfaceC0659Gi1.i(c1572Pc2, c7639sQ, Integer.valueOf(i5 | ((i7 >> 12) & 112)));
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0798Hr(interfaceC3170bi1, c1572Pc2, z, c1703Qj1, interfaceC0659Gi0, interfaceC0659Gi1, i, 5);
        }
    }

    public static final float e(float f, float f2, float f3, float[] fArr) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(ZF2.j(f2, f3, f4) - f);
                YB0 it = new ZB0(1, length, 1).iterator();
                while (it.Q) {
                    float f5 = fArr[it.a()];
                    float fAbs2 = Math.abs(ZF2.j(f2, f3, f5) - f);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f4 = f5;
                        fAbs = fAbs2;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? ZF2.j(f2, f3, fValueOf.floatValue()) : f;
    }
}
