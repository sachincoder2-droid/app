package defpackage;

import android.media.audiofx.EnvironmentalReverb;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: if3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5030if3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0153  */
    /* JADX WARN: Code duplicated, block: B:104:0x0157  */
    /* JADX WARN: Code duplicated, block: B:107:0x016f  */
    /* JADX WARN: Code duplicated, block: B:109:0x017d  */
    /* JADX WARN: Code duplicated, block: B:113:0x018c  */
    /* JADX WARN: Code duplicated, block: B:115:0x019f  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00df  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void a(AbstractC5375jy1 abstractC5375jy1, String str, InterfaceC3170bi1 interfaceC3170bi1, X8 x8, InterfaceC6312nT interfaceC6312nT, float f, C0482Eq c0482Eq, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        X8 x9;
        int i4;
        InterfaceC6312nT interfaceC6312nT2;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        C0482Eq c0482Eq2;
        int i9;
        InterfaceC6312nT interfaceC6312nT3;
        float f3;
        C0482Eq c0482Eq3;
        InterfaceC3170bi1 interfaceC3170bi1B;
        C2497Ya c2497Ya;
        int i10;
        InterfaceC3170bi1 interfaceC3170bi1C;
        AB1 ab1N;
        C4643hD0 c4643hD0;
        MP mp;
        X8 x10;
        C0482Eq c0482Eq4;
        boolean z;
        Object objQ;
        BO1 bo1V;
        c7639sQ.d0(1142754848);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.i(abstractC5375jy1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                x9 = x8;
                i3 |= c7639sQ.g(x9) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    interfaceC6312nT2 = interfaceC6312nT;
                    if (c7639sQ.g(interfaceC6312nT2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (c7639sQ.d(f2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        if ((1572864 & i) == 0) {
                            c0482Eq2 = c0482Eq;
                            if (c7639sQ.g(c0482Eq2)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                        if ((599187 & i3) == 599186 || !c7639sQ.F()) {
                            if (i11 != 0) {
                                x9 = C8289uq0.S;
                            }
                            if (i4 != 0) {
                                interfaceC6312nT3 = C6044mT.b;
                            } else {
                                interfaceC6312nT3 = interfaceC6312nT2;
                            }
                            if (i6 != 0) {
                                f3 = 1.0f;
                            } else {
                                f3 = f2;
                            }
                            if (i8 != 0) {
                                c0482Eq3 = null;
                            } else {
                                c0482Eq3 = c0482Eq2;
                            }
                            interfaceC3170bi1B = C2527Yh1.b;
                            if (str != null) {
                                c7639sQ.b0(1040258775);
                                if ((i3 & 112) == 32) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                objQ = c7639sQ.Q();
                                if (z || objQ == C6300nQ.a) {
                                    objQ = new R8(str, 24);
                                    c7639sQ.l0(objQ);
                                }
                                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.b0(1040398089);
                                c7639sQ.r(false);
                            }
                            InterfaceC3170bi1 interfaceC3170bi1D = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                            c2497Ya = C2497Ya.h;
                            i10 = c7639sQ.P;
                            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                            ab1N = c7639sQ.n();
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0 = C4962iQ.b;
                            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD0);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                            mp = C4962iQ.g;
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                            }
                            c7639sQ.r(true);
                            x10 = x9;
                            c0482Eq4 = c0482Eq3;
                        } else {
                            c7639sQ.V();
                            x10 = x9;
                            interfaceC6312nT3 = interfaceC6312nT2;
                            f3 = f2;
                            c0482Eq4 = c0482Eq2;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                        }
                    }
                    i3 |= 1572864;
                    c0482Eq2 = c0482Eq;
                    if ((599187 & i3) == 599186) {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D2 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    } else {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D3 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                    }
                }
                i3 |= 196608;
                f2 = f;
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        c0482Eq2 = c0482Eq;
                        if (c7639sQ.g(c0482Eq2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((599187 & i3) == 599186) {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D4 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    } else {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D5 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D5);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                    }
                }
                i3 |= 1572864;
                c0482Eq2 = c0482Eq;
                if ((599187 & i3) == 599186) {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D6 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D6);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                } else {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D7 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D7);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                }
            }
            i3 |= 24576;
            interfaceC6312nT2 = interfaceC6312nT;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (c7639sQ.d(f2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        c0482Eq2 = c0482Eq;
                        if (c7639sQ.g(c0482Eq2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((599187 & i3) == 599186) {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D8 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D8);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    } else {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D9 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D9);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                    }
                }
                i3 |= 1572864;
                c0482Eq2 = c0482Eq;
                if ((599187 & i3) == 599186) {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D10 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D10);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                } else {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D11 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D11);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                }
            }
            i3 |= 196608;
            f2 = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    c0482Eq2 = c0482Eq;
                    if (c7639sQ.g(c0482Eq2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((599187 & i3) == 599186) {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D12 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D12);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                } else {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D13 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D13);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                }
            }
            i3 |= 1572864;
            c0482Eq2 = c0482Eq;
            if ((599187 & i3) == 599186) {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D14 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D14);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            } else {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D15 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D15);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
            }
        }
        i3 |= 3072;
        x9 = x8;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                interfaceC6312nT2 = interfaceC6312nT;
                if (c7639sQ.g(interfaceC6312nT2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (c7639sQ.d(f2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        c0482Eq2 = c0482Eq;
                        if (c7639sQ.g(c0482Eq2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((599187 & i3) == 599186) {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D16 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D16);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    } else {
                        if (i11 != 0) {
                            x9 = C8289uq0.S;
                        }
                        if (i4 != 0) {
                            interfaceC6312nT3 = C6044mT.b;
                        } else {
                            interfaceC6312nT3 = interfaceC6312nT2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f2;
                        }
                        if (i8 != 0) {
                            c0482Eq3 = null;
                        } else {
                            c0482Eq3 = c0482Eq2;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        if (str != null) {
                            c7639sQ.b0(1040258775);
                            if ((i3 & 112) == 32) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objQ = c7639sQ.Q();
                            if (z) {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            } else {
                                objQ = new R8(str, 24);
                                c7639sQ.l0(objQ);
                            }
                            interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(1040398089);
                            c7639sQ.r(false);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D17 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                        c2497Ya = C2497Ya.h;
                        i10 = c7639sQ.P;
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D17);
                        ab1N = c7639sQ.n();
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        } else {
                            AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                        }
                        c7639sQ.r(true);
                        x10 = x9;
                        c0482Eq4 = c0482Eq3;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                    }
                }
                i3 |= 1572864;
                c0482Eq2 = c0482Eq;
                if ((599187 & i3) == 599186) {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D18 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D18);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                } else {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D19 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D19);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                }
            }
            i3 |= 196608;
            f2 = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    c0482Eq2 = c0482Eq;
                    if (c7639sQ.g(c0482Eq2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((599187 & i3) == 599186) {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D110 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D110);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                } else {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D111 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D111);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                }
            }
            i3 |= 1572864;
            c0482Eq2 = c0482Eq;
            if ((599187 & i3) == 599186) {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D112 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D112);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            } else {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D113 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D113);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
            }
        }
        i3 |= 24576;
        interfaceC6312nT2 = interfaceC6312nT;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (c7639sQ.d(f2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    c0482Eq2 = c0482Eq;
                    if (c7639sQ.g(c0482Eq2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((599187 & i3) == 599186) {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D114 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D114);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                } else {
                    if (i11 != 0) {
                        x9 = C8289uq0.S;
                    }
                    if (i4 != 0) {
                        interfaceC6312nT3 = C6044mT.b;
                    } else {
                        interfaceC6312nT3 = interfaceC6312nT2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if (i8 != 0) {
                        c0482Eq3 = null;
                    } else {
                        c0482Eq3 = c0482Eq2;
                    }
                    interfaceC3170bi1B = C2527Yh1.b;
                    if (str != null) {
                        c7639sQ.b0(1040258775);
                        if ((i3 & 112) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objQ = c7639sQ.Q();
                        if (z) {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        } else {
                            objQ = new R8(str, 24);
                            c7639sQ.l0(objQ);
                        }
                        interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1040398089);
                        c7639sQ.r(false);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D115 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                    c2497Ya = C2497Ya.h;
                    i10 = c7639sQ.P;
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D115);
                    ab1N = c7639sQ.n();
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    } else {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    c7639sQ.r(true);
                    x10 = x9;
                    c0482Eq4 = c0482Eq3;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
                }
            }
            i3 |= 1572864;
            c0482Eq2 = c0482Eq;
            if ((599187 & i3) == 599186) {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D116 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D116);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            } else {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D117 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D117);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
            }
        }
        i3 |= 196608;
        f2 = f;
        i8 = i2 & 64;
        if (i8 != 0) {
            if ((1572864 & i) == 0) {
                c0482Eq2 = c0482Eq;
                if (c7639sQ.g(c0482Eq2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((599187 & i3) == 599186) {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D118 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D118);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            } else {
                if (i11 != 0) {
                    x9 = C8289uq0.S;
                }
                if (i4 != 0) {
                    interfaceC6312nT3 = C6044mT.b;
                } else {
                    interfaceC6312nT3 = interfaceC6312nT2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if (i8 != 0) {
                    c0482Eq3 = null;
                } else {
                    c0482Eq3 = c0482Eq2;
                }
                interfaceC3170bi1B = C2527Yh1.b;
                if (str != null) {
                    c7639sQ.b0(1040258775);
                    if ((i3 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objQ = c7639sQ.Q();
                    if (z) {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    } else {
                        objQ = new R8(str, 24);
                        c7639sQ.l0(objQ);
                    }
                    interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(1040398089);
                    c7639sQ.r(false);
                }
                InterfaceC3170bi1 interfaceC3170bi1D119 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
                c2497Ya = C2497Ya.h;
                i10 = c7639sQ.P;
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D119);
                ab1N = c7639sQ.n();
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                } else {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                }
                c7639sQ.r(true);
                x10 = x9;
                c0482Eq4 = c0482Eq3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
            }
        }
        i3 |= 1572864;
        c0482Eq2 = c0482Eq;
        if ((599187 & i3) == 599186) {
            if (i11 != 0) {
                x9 = C8289uq0.S;
            }
            if (i4 != 0) {
                interfaceC6312nT3 = C6044mT.b;
            } else {
                interfaceC6312nT3 = interfaceC6312nT2;
            }
            if (i6 != 0) {
                f3 = 1.0f;
            } else {
                f3 = f2;
            }
            if (i8 != 0) {
                c0482Eq3 = null;
            } else {
                c0482Eq3 = c0482Eq2;
            }
            interfaceC3170bi1B = C2527Yh1.b;
            if (str != null) {
                c7639sQ.b0(1040258775);
                if ((i3 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objQ = c7639sQ.Q();
                if (z) {
                    objQ = new R8(str, 24);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new R8(str, 24);
                    c7639sQ.l0(objQ);
                }
                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1040398089);
                c7639sQ.r(false);
            }
            InterfaceC3170bi1 interfaceC3170bi1D1110 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
            c2497Ya = C2497Ya.h;
            i10 = c7639sQ.P;
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D1110);
            ab1N = c7639sQ.n();
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            }
            c7639sQ.r(true);
            x10 = x9;
            c0482Eq4 = c0482Eq3;
        } else {
            if (i11 != 0) {
                x9 = C8289uq0.S;
            }
            if (i4 != 0) {
                interfaceC6312nT3 = C6044mT.b;
            } else {
                interfaceC6312nT3 = interfaceC6312nT2;
            }
            if (i6 != 0) {
                f3 = 1.0f;
            } else {
                f3 = f2;
            }
            if (i8 != 0) {
                c0482Eq3 = null;
            } else {
                c0482Eq3 = c0482Eq2;
            }
            interfaceC3170bi1B = C2527Yh1.b;
            if (str != null) {
                c7639sQ.b0(1040258775);
                if ((i3 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objQ = c7639sQ.Q();
                if (z) {
                    objQ = new R8(str, 24);
                    c7639sQ.l0(objQ);
                } else {
                    objQ = new R8(str, 24);
                    c7639sQ.l0(objQ);
                }
                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1B, false, (InterfaceC0139Bi0) objQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1040398089);
                c7639sQ.r(false);
            }
            InterfaceC3170bi1 interfaceC3170bi1D1111 = a.d(AbstractC7183qh3.b(interfaceC3170bi1.k(interfaceC3170bi1B)), abstractC5375jy1, x9, interfaceC6312nT3, f3, c0482Eq3, 2);
            c2497Ya = C2497Ya.h;
            i10 = c7639sQ.P;
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D1111);
            ab1N = c7639sQ.n();
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp);
            }
            c7639sQ.r(true);
            x10 = x9;
            c0482Eq4 = c0482Eq3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0095Ax0(abstractC5375jy1, str, interfaceC3170bi1, x10, interfaceC6312nT3, f3, c0482Eq4, i, i2);
        }
    }

    public static final void b(C6613ob c6613ob, String str, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC6312nT interfaceC6312nT, C7639sQ c7639sQ, int i, int i2) {
        C1413Np c1413Np = C8289uq0.S;
        InterfaceC6312nT interfaceC6312nT2 = (i2 & 16) != 0 ? C6044mT.b : interfaceC6312nT;
        boolean zG = c7639sQ.g(c6613ob);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            C1621Pp c1621Pp = new C1621Pp(c6613ob, 0L, Mf3.a(c6613ob.a.getWidth(), c6613ob.a.getHeight()));
            c1621Pp.h = 1;
            c7639sQ.l0(c1621Pp);
            objQ = c1621Pp;
        }
        a((C1621Pp) objQ, str, interfaceC3170bi1, c1413Np, interfaceC6312nT2, 1.0f, null, c7639sQ, i & 4194288, 0);
    }

    public static WX c(WU wu, PU pu, InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        if ((i & 1) != 0) {
            pu = O50.O;
        }
        WX wx = new WX(ZF2.l(wu, pu), true);
        wx.x0(1, wx, interfaceC0555Fi0);
        return wx;
    }

    public static C1563Pa1 d(int i) {
        if (i == 0) {
            return null;
        }
        try {
            EnvironmentalReverb environmentalReverb = new EnvironmentalReverb(0, i);
            environmentalReverb.setRoomLevel((short) -2200);
            environmentalReverb.setReverbLevel((short) -2600);
            environmentalReverb.setDecayTime(700);
            environmentalReverb.setDecayHFRatio((short) 400);
            environmentalReverb.setEnabled(true);
            if (environmentalReverb.getEnabled()) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("VENOM reverb ON session=" + i);
                return new C1563Pa1(environmentalReverb, 16);
            }
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("VENOM reverb REFUSED — attached to session " + i + " but stayed disabled (likely no insert effects on USAGE_VOICE_COMMUNICATION)");
            try {
                environmentalReverb.release();
            } catch (Throwable unused) {
            }
            return null;
        } catch (Throwable th) {
            File file3 = AbstractC3806e6.a;
            AbstractC7896tN0.l("VENOM reverb UNAVAILABLE — ", th.getClass().getSimpleName(), ": ", th.getMessage());
            return null;
        }
    }

    public static final C6986pz0 e() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Psychology", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        long j = C8427vM.b;
        C0453Ei2 c0453Ei2 = new C0453Ei2(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C1555Oy1(13.0f, 8.57f));
        arrayList.add(new C2075Ty1(-0.79f, 0.0f, -1.43f, 0.64f, -1.43f, 1.43f));
        arrayList.add(new C2595Yy1(0.64f, 1.43f, 1.43f, 1.43f));
        arrayList.add(new C2595Yy1(1.43f, -0.64f, 1.43f, -1.43f));
        arrayList.add(new C1763Qy1(13.79f, 8.57f, 13.0f, 8.57f));
        arrayList.add(C1140Ky1.c);
        C6450nz0.a(c6450nz0, arrayList, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C0453Ei2 c0453Ei3 = new C0453Ei2(j);
        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(13.21f, 3.0f);
        c0724Gy1C.d(-3.84f, -0.11f, -7.0f, 2.87f, -7.19f, 6.64f);
        c0724Gy1C.g(4.1f, 12.2f);
        c0724Gy1C.c(3.85f, 12.53f, 4.09f, 13.0f, 4.5f, 13.0f);
        c0724Gy1C.e(6.0f);
        c0724Gy1C.m(3.0f);
        c0724Gy1C.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1C.f(1.0f);
        c0724Gy1C.m(2.0f);
        c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1C.f(5.0f);
        c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1C.m(-3.68f);
        c0724Gy1C.d(2.44f, -1.16f, 4.1f, -3.68f, 4.0f, -6.58f);
        c0724Gy1C.c(19.86f, 6.12f, 16.82f, 3.11f, 13.21f, 3.0f);
        c0724Gy1C.b();
        c0724Gy1C.i(16.0f, 10.0f);
        c0724Gy1C.d(0.0f, 0.13f, -0.01f, 0.26f, -0.02f, 0.39f);
        c0724Gy1C.h(0.83f, 0.66f);
        c0724Gy1C.d(0.08f, 0.06f, 0.1f, 0.16f, 0.05f, 0.25f);
        c0724Gy1C.h(-0.8f, 1.39f);
        c0724Gy1C.d(-0.05f, 0.09f, -0.16f, 0.12f, -0.24f, 0.09f);
        c0724Gy1C.h(-0.99f, -0.4f);
        c0724Gy1C.d(-0.21f, 0.16f, -0.43f, 0.29f, -0.67f, 0.39f);
        c0724Gy1C.g(14.0f, 13.83f);
        c0724Gy1C.d(-0.01f, 0.1f, -0.1f, 0.17f, -0.2f, 0.17f);
        c0724Gy1C.f(-1.6f);
        c0724Gy1C.d(-0.1f, 0.0f, -0.18f, -0.07f, -0.2f, -0.17f);
        c0724Gy1C.h(-0.15f, -1.06f);
        c0724Gy1C.d(-0.25f, -0.1f, -0.47f, -0.23f, -0.68f, -0.39f);
        c0724Gy1C.h(-0.99f, 0.4f);
        c0724Gy1C.d(-0.09f, 0.03f, -0.2f, 0.0f, -0.25f, -0.09f);
        c0724Gy1C.h(-0.8f, -1.39f);
        c0724Gy1C.d(-0.05f, -0.08f, -0.03f, -0.19f, 0.05f, -0.25f);
        c0724Gy1C.h(0.84f, -0.66f);
        c0724Gy1C.c(10.01f, 10.26f, 10.0f, 10.13f, 10.0f, 10.0f);
        c0724Gy1C.d(0.0f, -0.13f, 0.02f, -0.27f, 0.04f, -0.39f);
        c0724Gy1C.g(9.19f, 8.95f);
        c0724Gy1C.d(-0.08f, -0.06f, -0.1f, -0.16f, -0.05f, -0.26f);
        c0724Gy1C.h(0.8f, -1.38f);
        c0724Gy1C.d(0.05f, -0.09f, 0.15f, -0.12f, 0.24f, -0.09f);
        c0724Gy1C.h(1.0f, 0.4f);
        c0724Gy1C.d(0.2f, -0.15f, 0.43f, -0.29f, 0.67f, -0.39f);
        c0724Gy1C.h(0.15f, -1.06f);
        c0724Gy1C.c(12.02f, 6.07f, 12.1f, 6.0f, 12.2f, 6.0f);
        c0724Gy1C.f(1.6f);
        c0724Gy1C.d(0.1f, 0.0f, 0.18f, 0.07f, 0.2f, 0.17f);
        c0724Gy1C.h(0.15f, 1.06f);
        c0724Gy1C.d(0.24f, 0.1f, 0.46f, 0.23f, 0.67f, 0.39f);
        c0724Gy1C.h(1.0f, -0.4f);
        c0724Gy1C.d(0.09f, -0.03f, 0.2f, 0.0f, 0.24f, 0.09f);
        c0724Gy1C.h(0.8f, 1.38f);
        c0724Gy1C.d(0.05f, 0.09f, 0.03f, 0.2f, -0.05f, 0.26f);
        c0724Gy1C.h(-0.85f, 0.66f);
        c0724Gy1C.c(15.99f, 9.73f, 16.0f, 9.86f, 16.0f, 10.0f);
        c0724Gy1C.b();
        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static C2020Tk2 f(WU wu, PU pu, int i, InterfaceC0555Fi0 interfaceC0555Fi0, int i2) {
        if ((i2 & 1) != 0) {
            pu = O50.O;
        }
        if ((i2 & 2) != 0) {
            i = 1;
        }
        PU puL = ZF2.l(wu, pu);
        C2020Tk2 fk0 = i == 2 ? new FK0(puL, interfaceC0555Fi0) : new C2020Tk2(puL, true);
        fk0.x0(i, fk0, interfaceC0555Fi0);
        return fk0;
    }

    public static final Object g(PU pu, InterfaceC0555Fi0 interfaceC0555Fi0) throws Throwable {
        J70 j70A;
        PU puH;
        Thread threadCurrentThread = Thread.currentThread();
        OU ou = Ki3.S;
        InterfaceC4978iU interfaceC4978iU = (InterfaceC4978iU) pu.N(ou);
        O50 o50 = O50.O;
        if (interfaceC4978iU == null) {
            j70A = AbstractC6511oB2.a();
            puH = ZF2.h(o50, pu.H(j70A), true);
            AX ax = AbstractC5651l00.a;
            if (puH != ax && puH.N(ou) == null) {
                puH = puH.H(ax);
            }
        } else {
            if (interfaceC4978iU instanceof J70) {
            }
            j70A = (J70) AbstractC6511oB2.a.get();
            puH = ZF2.h(o50, pu, true);
            AX ax2 = AbstractC5651l00.a;
            if (puH != ax2 && puH.N(ou) == null) {
                puH = puH.H(ax2);
            }
        }
        C1417Nq c1417Nq = new C1417Nq(puH, threadCurrentThread, j70A);
        c1417Nq.x0(1, c1417Nq, interfaceC0555Fi0);
        J70 j70 = c1417Nq.S;
        if (j70 != null) {
            int i = J70.S;
            j70.y0(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jA0 = j70 != null ? j70.A0() : Long.MAX_VALUE;
                if (c1417Nq.h0()) {
                    if (j70 != null) {
                        int i2 = J70.S;
                        j70.v0(false);
                    }
                    Object objF = AbstractC5659l13.f(c1417Nq.Z());
                    C5752lN c5752lN = objF instanceof C5752lN ? (C5752lN) objF : null;
                    if (c5752lN == null) {
                        return objF;
                    }
                    throw c5752lN.a;
                }
                LockSupport.parkNanos(c1417Nq, jA0);
            } catch (Throwable th) {
                if (j70 != null) {
                    int i3 = J70.S;
                    j70.v0(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c1417Nq.B(interruptedException);
        throw interruptedException;
    }

    public static final Object h(PU pu, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        PU puH = interfaceC4174fU.h();
        PU puH2 = !((Boolean) pu.C(Boolean.FALSE, MP.l0)).booleanValue() ? puH.H(pu) : ZF2.h(puH, pu, false);
        AbstractC7981tg3.g(puH2);
        if (puH2 == puH) {
            KZ1 kz1 = new KZ1(interfaceC4174fU, puH2);
            return Cc3.f(kz1, kz1, interfaceC0555Fi0);
        }
        Ki3 ki3 = Ki3.S;
        if (AbstractC2894ag3.b(puH2.N(ki3), puH.N(ki3))) {
            NG2 ng2 = new NG2(interfaceC4174fU, puH2);
            PU pu2 = ng2.Q;
            Object objE = AbstractC5957m73.e(pu2, null);
            try {
                return Cc3.f(ng2, ng2, interfaceC0555Fi0);
            } finally {
                AbstractC5957m73.b(pu2, objE);
            }
        }
        C4581h00 c4581h00 = new C4581h00(interfaceC4174fU, puH2);
        AbstractC5570kg3.d(interfaceC0555Fi0, c4581h00, c4581h00);
        do {
            atomicIntegerFieldUpdater = C4581h00.S;
            int i = atomicIntegerFieldUpdater.get(c4581h00);
            if (i != 0) {
                if (i != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                Object objF = AbstractC5659l13.f(c4581h00.Z());
                if (objF instanceof C5752lN) {
                    throw ((C5752lN) objF).a;
                }
                return objF;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(c4581h00, 0, 1));
        return XU.O;
    }
}
