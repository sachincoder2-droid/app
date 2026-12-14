package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public abstract class Zg3 {
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, C9224yK0 c9224yK0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, InterfaceC7451ri interfaceC7451ri, W8 w8, C6060mX c6060mX, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        InterfaceC3170bi1 interfaceC3170bi2;
        int i3;
        C9224yK0 c9224yK1;
        InterfaceC1967Sx1 c2175Ux1;
        int i4;
        InterfaceC7451ri interfaceC7451ri2;
        int i5;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        C9224yK0 c9224yK0A;
        InterfaceC7451ri interfaceC7451ri3;
        InterfaceC3170bi1 interfaceC3170bi4;
        C9224yK0 c9224yK2;
        int i7;
        boolean z3;
        InterfaceC7451ri interfaceC7451ri4;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        W8 w9;
        C6060mX c6060mXC;
        boolean z4;
        C9224yK0 c9224yK3;
        InterfaceC1967Sx1 interfaceC1967Sx3;
        boolean z5;
        InterfaceC7451ri interfaceC7451ri5;
        W8 w10;
        C6060mX c6060mX2;
        boolean z6;
        BO1 bo1V;
        int i8;
        c7639sQ.d0(-740714857);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            interfaceC3170bi2 = interfaceC3170bi1;
        } else if ((i & 6) == 0) {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = (c7639sQ.g(interfaceC3170bi2) ? 4 : 2) | i;
        } else {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                c9224yK1 = c9224yK0;
                int i10 = c7639sQ.g(c9224yK1) ? 32 : 16;
                i3 |= i10;
            } else {
                c9224yK1 = c9224yK0;
            }
            i3 |= i10;
        } else {
            c9224yK1 = c9224yK0;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                c2175Ux1 = interfaceC1967Sx1;
                i3 |= c7639sQ.g(c2175Ux1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i3 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    interfaceC7451ri2 = interfaceC7451ri;
                    int i12 = c7639sQ.g(interfaceC7451ri2) ? 16384 : 8192;
                    i4 |= i12;
                } else {
                    interfaceC7451ri2 = interfaceC7451ri;
                }
                i4 |= i12;
            } else {
                interfaceC7451ri2 = interfaceC7451ri;
            }
            i5 = 196608 | i4;
            if ((1572864 & i) == 0) {
                i5 = 720896 | i4;
            }
            i6 = 12582912 | i5;
            if ((100663296 & i) == 0) {
                if (c7639sQ.i(interfaceC0139Bi0)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i6 |= i8;
            }
            if ((38347923 & i6) == 38347922 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    if (i9 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if ((i2 & 2) != 0) {
                        c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                        i6 &= -113;
                    } else {
                        c9224yK0A = c9224yK1;
                    }
                    if (i11 != 0) {
                        float f = 0;
                        c2175Ux1 = new C2175Ux1(f, f, f, f);
                    }
                    if ((i2 & 16) != 0) {
                        interfaceC7451ri3 = AbstractC8255ui.c;
                        i6 &= -57345;
                    } else {
                        interfaceC7451ri3 = interfaceC7451ri2;
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c9224yK2 = c9224yK0A;
                    i7 = i6 & (-3670017);
                    z3 = false;
                    interfaceC7451ri4 = interfaceC7451ri3;
                    interfaceC1967Sx2 = c2175Ux1;
                    w9 = C8289uq0.a0;
                    c6060mXC = Bh3.c(c7639sQ);
                    z4 = true;
                } else {
                    c7639sQ.V();
                    if ((i2 & 2) != 0) {
                        i6 &= -113;
                    }
                    if ((i2 & 16) != 0) {
                        i6 &= -57345;
                    }
                    i7 = i6 & (-3670017);
                    z3 = z;
                    w9 = w8;
                    c6060mXC = c6060mX;
                    z4 = z2;
                    interfaceC3170bi4 = interfaceC3170bi2;
                    c9224yK2 = c9224yK1;
                    interfaceC1967Sx2 = c2175Ux1;
                    interfaceC7451ri4 = interfaceC7451ri2;
                }
                c7639sQ.s();
                AbstractC6379nh3.a(interfaceC3170bi4, c9224yK2, interfaceC1967Sx2, z3, true, c6060mXC, z4, 0, w9, interfaceC7451ri4, null, null, interfaceC0139Bi0, c7639sQ, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016) | ((i7 << 9) & 234881024) | ((i7 << 15) & 1879048192), (i7 >> 18) & 896, 3200);
                interfaceC3170bi2 = interfaceC3170bi4;
                c9224yK3 = c9224yK2;
                interfaceC1967Sx3 = interfaceC1967Sx2;
                z5 = z3;
                interfaceC7451ri5 = interfaceC7451ri4;
                w10 = w9;
                c6060mX2 = c6060mXC;
                z6 = z4;
            } else {
                c7639sQ.V();
                z5 = z;
                c6060mX2 = c6060mX;
                z6 = z2;
                c9224yK3 = c9224yK1;
                interfaceC1967Sx3 = c2175Ux1;
                interfaceC7451ri5 = interfaceC7451ri2;
                w10 = w8;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3465cp0(interfaceC3170bi2, c9224yK3, interfaceC1967Sx3, z5, interfaceC7451ri5, w10, c6060mX2, z6, interfaceC0139Bi0, i, i2, 1);
            }
        }
        i3 |= 384;
        c2175Ux1 = interfaceC1967Sx1;
        i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                interfaceC7451ri2 = interfaceC7451ri;
                if (c7639sQ.g(interfaceC7451ri2)) {
                }
                i4 |= i12;
            } else {
                interfaceC7451ri2 = interfaceC7451ri;
            }
            i4 |= i12;
        } else {
            interfaceC7451ri2 = interfaceC7451ri;
        }
        i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        i6 = 12582912 | i5;
        if ((100663296 & i) == 0) {
            if (c7639sQ.i(interfaceC0139Bi0)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i6 |= i8;
        }
        if ((38347923 & i6) == 38347922) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i11 != 0) {
                    float f2 = 0;
                    c2175Ux1 = new C2175Ux1(f2, f2, f2, f2);
                }
                if ((i2 & 16) != 0) {
                    interfaceC7451ri3 = AbstractC8255ui.c;
                    i6 &= -57345;
                } else {
                    interfaceC7451ri3 = interfaceC7451ri2;
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                interfaceC7451ri4 = interfaceC7451ri3;
                interfaceC1967Sx2 = c2175Ux1;
                w9 = C8289uq0.a0;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            } else {
                if (i9 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i11 != 0) {
                    float f3 = 0;
                    c2175Ux1 = new C2175Ux1(f3, f3, f3, f3);
                }
                if ((i2 & 16) != 0) {
                    interfaceC7451ri3 = AbstractC8255ui.c;
                    i6 &= -57345;
                } else {
                    interfaceC7451ri3 = interfaceC7451ri2;
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                interfaceC7451ri4 = interfaceC7451ri3;
                interfaceC1967Sx2 = c2175Ux1;
                w9 = C8289uq0.a0;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            }
            c7639sQ.s();
            AbstractC6379nh3.a(interfaceC3170bi4, c9224yK2, interfaceC1967Sx2, z3, true, c6060mXC, z4, 0, w9, interfaceC7451ri4, null, null, interfaceC0139Bi0, c7639sQ, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016) | ((i7 << 9) & 234881024) | ((i7 << 15) & 1879048192), (i7 >> 18) & 896, 3200);
            interfaceC3170bi2 = interfaceC3170bi4;
            c9224yK3 = c9224yK2;
            interfaceC1967Sx3 = interfaceC1967Sx2;
            z5 = z3;
            interfaceC7451ri5 = interfaceC7451ri4;
            w10 = w9;
            c6060mX2 = c6060mXC;
            z6 = z4;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i11 != 0) {
                    float f4 = 0;
                    c2175Ux1 = new C2175Ux1(f4, f4, f4, f4);
                }
                if ((i2 & 16) != 0) {
                    interfaceC7451ri3 = AbstractC8255ui.c;
                    i6 &= -57345;
                } else {
                    interfaceC7451ri3 = interfaceC7451ri2;
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                interfaceC7451ri4 = interfaceC7451ri3;
                interfaceC1967Sx2 = c2175Ux1;
                w9 = C8289uq0.a0;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            } else {
                if (i9 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i11 != 0) {
                    float f5 = 0;
                    c2175Ux1 = new C2175Ux1(f5, f5, f5, f5);
                }
                if ((i2 & 16) != 0) {
                    interfaceC7451ri3 = AbstractC8255ui.c;
                    i6 &= -57345;
                } else {
                    interfaceC7451ri3 = interfaceC7451ri2;
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                interfaceC7451ri4 = interfaceC7451ri3;
                interfaceC1967Sx2 = c2175Ux1;
                w9 = C8289uq0.a0;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            }
            c7639sQ.s();
            AbstractC6379nh3.a(interfaceC3170bi4, c9224yK2, interfaceC1967Sx2, z3, true, c6060mXC, z4, 0, w9, interfaceC7451ri4, null, null, interfaceC0139Bi0, c7639sQ, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016) | ((i7 << 9) & 234881024) | ((i7 << 15) & 1879048192), (i7 >> 18) & 896, 3200);
            interfaceC3170bi2 = interfaceC3170bi4;
            c9224yK3 = c9224yK2;
            interfaceC1967Sx3 = interfaceC1967Sx2;
            z5 = z3;
            interfaceC7451ri5 = interfaceC7451ri4;
            w10 = w9;
            c6060mX2 = c6060mXC;
            z6 = z4;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3465cp0(interfaceC3170bi2, c9224yK3, interfaceC1967Sx3, z5, interfaceC7451ri5, w10, c6060mX2, z6, interfaceC0139Bi0, i, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00df  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x0166  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, C9224yK0 c9224yK0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, InterfaceC6916pi interfaceC6916pi, C1309Mp c1309Mp, C6060mX c6060mX, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        InterfaceC3170bi1 interfaceC3170bi2;
        int i3;
        C9224yK0 c9224yK1;
        InterfaceC1967Sx1 c2175Ux1;
        int i4;
        int i5;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        C9224yK0 c9224yK0A;
        InterfaceC3170bi1 interfaceC3170bi4;
        C9224yK0 c9224yK2;
        int i7;
        boolean z3;
        C1309Mp c1309Mp2;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        C6060mX c6060mXC;
        boolean z4;
        C9224yK0 c9224yK3;
        InterfaceC1967Sx1 interfaceC1967Sx3;
        boolean z5;
        C1309Mp c1309Mp3;
        C6060mX c6060mX2;
        boolean z6;
        BO1 bo1V;
        int i8;
        int i9;
        c7639sQ.d0(-1724297413);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            interfaceC3170bi2 = interfaceC3170bi1;
        } else if ((i & 6) == 0) {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = (c7639sQ.g(interfaceC3170bi2) ? 4 : 2) | i;
        } else {
            interfaceC3170bi2 = interfaceC3170bi1;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                c9224yK1 = c9224yK0;
                int i11 = c7639sQ.g(c9224yK1) ? 32 : 16;
                i3 |= i11;
            } else {
                c9224yK1 = c9224yK0;
            }
            i3 |= i11;
        } else {
            c9224yK1 = c9224yK0;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                c2175Ux1 = interfaceC1967Sx1;
                i3 |= c7639sQ.g(c2175Ux1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i3 | 3072;
            if ((i & 24576) == 0) {
                if (c7639sQ.g(interfaceC6916pi)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            i5 = 196608 | i4;
            if ((1572864 & i) == 0) {
                i5 = 720896 | i4;
            }
            i6 = 12582912 | i5;
            if ((100663296 & i) == 0) {
                if (c7639sQ.i(interfaceC0139Bi0)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i6 |= i8;
            }
            if ((38347923 & i6) == 38347922 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if ((i2 & 2) != 0) {
                        c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                        i6 &= -113;
                    } else {
                        c9224yK0A = c9224yK1;
                    }
                    if (i12 != 0) {
                        float f = 0;
                        c2175Ux1 = new C2175Ux1(f, f, f, f);
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c9224yK2 = c9224yK0A;
                    i7 = i6 & (-3670017);
                    z3 = false;
                    c1309Mp2 = C8289uq0.X;
                    interfaceC1967Sx2 = c2175Ux1;
                    c6060mXC = Bh3.c(c7639sQ);
                    z4 = true;
                } else {
                    c7639sQ.V();
                    if ((i2 & 2) != 0) {
                        i6 &= -113;
                    }
                    i7 = i6 & (-3670017);
                    z3 = z;
                    c1309Mp2 = c1309Mp;
                    c6060mXC = c6060mX;
                    z4 = z2;
                    interfaceC3170bi4 = interfaceC3170bi2;
                    c9224yK2 = c9224yK1;
                    interfaceC1967Sx2 = c2175Ux1;
                }
                c7639sQ.s();
                AbstractC6379nh3.a(interfaceC3170bi4, c9224yK2, interfaceC1967Sx2, z3, false, c6060mXC, z4, 0, null, null, c1309Mp2, interfaceC6916pi, interfaceC0139Bi0, c7639sQ, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016), ((i7 >> 15) & 14) | ((i7 >> 9) & 112) | ((i7 >> 18) & 896), 896);
                interfaceC3170bi2 = interfaceC3170bi4;
                c9224yK3 = c9224yK2;
                interfaceC1967Sx3 = interfaceC1967Sx2;
                z5 = z3;
                c1309Mp3 = c1309Mp2;
                c6060mX2 = c6060mXC;
                z6 = z4;
            } else {
                c7639sQ.V();
                z5 = z;
                c1309Mp3 = c1309Mp;
                c6060mX2 = c6060mX;
                z6 = z2;
                c9224yK3 = c9224yK1;
                interfaceC1967Sx3 = c2175Ux1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3465cp0(interfaceC3170bi2, c9224yK3, interfaceC1967Sx3, z5, interfaceC6916pi, c1309Mp3, c6060mX2, z6, interfaceC0139Bi0, i, i2, 2);
            }
        }
        i3 |= 384;
        c2175Ux1 = interfaceC1967Sx1;
        i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            if (c7639sQ.g(interfaceC6916pi)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i4 |= i9;
        }
        i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        i6 = 12582912 | i5;
        if ((100663296 & i) == 0) {
            if (c7639sQ.i(interfaceC0139Bi0)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i6 |= i8;
        }
        if ((38347923 & i6) == 38347922) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i12 != 0) {
                    float f2 = 0;
                    c2175Ux1 = new C2175Ux1(f2, f2, f2, f2);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                c1309Mp2 = C8289uq0.X;
                interfaceC1967Sx2 = c2175Ux1;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i12 != 0) {
                    float f3 = 0;
                    c2175Ux1 = new C2175Ux1(f3, f3, f3, f3);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                c1309Mp2 = C8289uq0.X;
                interfaceC1967Sx2 = c2175Ux1;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            }
            c7639sQ.s();
            AbstractC6379nh3.a(interfaceC3170bi4, c9224yK2, interfaceC1967Sx2, z3, false, c6060mXC, z4, 0, null, null, c1309Mp2, interfaceC6916pi, interfaceC0139Bi0, c7639sQ, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016), ((i7 >> 15) & 14) | ((i7 >> 9) & 112) | ((i7 >> 18) & 896), 896);
            interfaceC3170bi2 = interfaceC3170bi4;
            c9224yK3 = c9224yK2;
            interfaceC1967Sx3 = interfaceC1967Sx2;
            z5 = z3;
            c1309Mp3 = c1309Mp2;
            c6060mX2 = c6060mXC;
            z6 = z4;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i12 != 0) {
                    float f4 = 0;
                    c2175Ux1 = new C2175Ux1(f4, f4, f4, f4);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                c1309Mp2 = C8289uq0.X;
                interfaceC1967Sx2 = c2175Ux1;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if ((i2 & 2) != 0) {
                    c9224yK0A = AbstractC9492zK0.a(c7639sQ);
                    i6 &= -113;
                } else {
                    c9224yK0A = c9224yK1;
                }
                if (i12 != 0) {
                    float f5 = 0;
                    c2175Ux1 = new C2175Ux1(f5, f5, f5, f5);
                }
                interfaceC3170bi4 = interfaceC3170bi3;
                c9224yK2 = c9224yK0A;
                i7 = i6 & (-3670017);
                z3 = false;
                c1309Mp2 = C8289uq0.X;
                interfaceC1967Sx2 = c2175Ux1;
                c6060mXC = Bh3.c(c7639sQ);
                z4 = true;
            }
            c7639sQ.s();
            AbstractC6379nh3.a(interfaceC3170bi4, c9224yK2, interfaceC1967Sx2, z3, false, c6060mXC, z4, 0, null, null, c1309Mp2, interfaceC6916pi, interfaceC0139Bi0, c7639sQ, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016), ((i7 >> 15) & 14) | ((i7 >> 9) & 112) | ((i7 >> 18) & 896), 896);
            interfaceC3170bi2 = interfaceC3170bi4;
            c9224yK3 = c9224yK2;
            interfaceC1967Sx3 = interfaceC1967Sx2;
            z5 = z3;
            c1309Mp3 = c1309Mp2;
            c6060mX2 = c6060mXC;
            z6 = z4;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3465cp0(interfaceC3170bi2, c9224yK3, interfaceC1967Sx3, z5, interfaceC6916pi, c1309Mp3, c6060mX2, z6, interfaceC0139Bi0, i, i2, 2);
        }
    }

    public static final void c(long j, EnumC1855Rv1 enumC1855Rv1) {
        if (enumC1855Rv1 == EnumC1855Rv1.O) {
            if (C5772lS.h(j) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (C5772lS.i(j) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
    }

    public static final void d(String str) {
        throw new IllegalArgumentException(str);
    }

    public static void e(int i, int i2) {
        String strR;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strR = AbstractC2899ah3.r("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(AbstractC6494o8.j("negative size: ", i2));
                }
                strR = AbstractC2899ah3.r("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strR);
        }
    }

    public static void f(int i, int i2, int i3) {
        String strH;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strH = h(i, "start index", i3);
            } else {
                strH = (i2 < 0 || i2 > i3) ? h(i2, "end index", i3) : AbstractC2899ah3.r("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strH);
        }
    }

    public static void g(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static String h(int i, String str, int i2) {
        if (i < 0) {
            return AbstractC2899ah3.r("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return AbstractC2899ah3.r("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("negative size: ", i2));
    }
}
