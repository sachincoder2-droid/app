package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: zu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9647zu2 {
    public static final Set a = B52.i("mp4", "mkv", "3gp", "webm", "mov", "avi");

    public static final void a(JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        int i3 = 1;
        c7639sQ.d0(1387260321);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh1, AbstractC7156qc1.e, c7639sQ, c2527Yh1, 1.0f);
            Ki3 ki3 = AbstractC8255ui.a;
            int i4 = ((i2 << 9) & 7168) | 54;
            MM mmA = KM.a(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.a0, c7639sQ, 6);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i4 >> 6) & 112) | 6));
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new CK0(jn, i, i3);
        }
    }

    public static final void b(String str, String str2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1293032950);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ZA2 za2S = C6536oI.S();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ, i3 & 14, 0, 65530);
            c7639sQ.b0(-2130279003);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            if (str2 != null) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.a));
                ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            }
            c7639sQ.r(false);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7352rL0(i, 7, str, str2);
        }
    }

    public static final void c(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-666035268);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC3248c11.a(str, interfaceC0035Ai0, d.d(C2527Yh1.b, 1.0f), null, false, 0L, c7639sQ, (i2 & 14) | 384 | (i2 & 112), 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MY0(str, interfaceC0035Ai0, i, 5);
        }
    }

    public static final void d(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-2080386998);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC3248c11.c(str, interfaceC0035Ai0, d.d(C2527Yh1.b, 1.0f), null, false, 0L, c7639sQ, (i2 & 14) | 384 | (i2 & 112), 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new MY0(str, interfaceC0035Ai0, i, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x00cc, please report this as an issue */
    public static final void e(C6986pz0 c6986pz0, String str, String str2, Float f, long j, InterfaceC0659Gi0 interfaceC0659Gi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str3;
        int i4;
        Float f2;
        int i5;
        long j2;
        int i6;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        int i7;
        Float f3;
        long j3;
        Float f4;
        String str4;
        long j4;
        InterfaceC0659Gi0 interfaceC0659Gi2;
        String str5;
        InterfaceC0659Gi0 interfaceC0659Gi3;
        BO1 bo1V;
        c7639sQ.d0(1818815173);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 896) == 0) {
                str3 = str2;
                i3 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    f2 = f;
                    if (c7639sQ.g(f2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((57344 & i) == 0) {
                    if ((i2 & 16) == 0) {
                        j2 = j;
                        int i9 = c7639sQ.f(j2) ? 16384 : 8192;
                        i3 |= i9;
                    } else {
                        j2 = j;
                    }
                    i3 |= i9;
                } else {
                    j2 = j;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((458752 & i) == 0) {
                        interfaceC0659Gi1 = interfaceC0659Gi0;
                        if (c7639sQ.i(interfaceC0659Gi1)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 374491) == 74898 || !c7639sQ.F()) {
                        c7639sQ.X();
                        if ((i & 1) != 0 || c7639sQ.D()) {
                            if (i8 != 0) {
                                str3 = null;
                            }
                            f3 = i4 == 0 ? f2 : null;
                            if ((i2 & 16) != 0) {
                                C4506gi.a.a();
                                j3 = C4506gi.c().k;
                            } else {
                                j3 = j2;
                            }
                            if (i6 != 0) {
                                f4 = f3;
                                interfaceC0659Gi2 = CP.a;
                                str4 = str3;
                                j4 = j3;
                            } else {
                                f4 = f3;
                                str4 = str3;
                                j4 = j3;
                            }
                            c7639sQ.s();
                            IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                            str5 = str4;
                            f2 = f4;
                            j2 = j4;
                            interfaceC0659Gi3 = interfaceC0659Gi2;
                        } else {
                            c7639sQ.V();
                            str4 = str3;
                            f4 = f2;
                            j4 = j2;
                        }
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                        c7639sQ.s();
                        IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                        str5 = str4;
                        f2 = f4;
                        j2 = j4;
                        interfaceC0659Gi3 = interfaceC0659Gi2;
                    } else {
                        c7639sQ.V();
                        str5 = str3;
                        interfaceC0659Gi3 = interfaceC0659Gi1;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
                    }
                }
                i3 |= 196608;
                interfaceC0659Gi1 = interfaceC0659Gi0;
                if ((i3 & 374491) == 74898) {
                    c7639sQ.X();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    } else {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    }
                    c7639sQ.s();
                    IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                    str5 = str4;
                    f2 = f4;
                    j2 = j4;
                    interfaceC0659Gi3 = interfaceC0659Gi2;
                } else {
                    c7639sQ.X();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    } else {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    }
                    c7639sQ.s();
                    IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                    str5 = str4;
                    f2 = f4;
                    j2 = j4;
                    interfaceC0659Gi3 = interfaceC0659Gi2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    if (c7639sQ.f(j2)) {
                    }
                    i3 |= i9;
                } else {
                    j2 = j;
                }
                i3 |= i9;
            } else {
                j2 = j;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((458752 & i) == 0) {
                    interfaceC0659Gi1 = interfaceC0659Gi0;
                    if (c7639sQ.i(interfaceC0659Gi1)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i3 & 374491) == 74898) {
                    c7639sQ.X();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    } else {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    }
                    c7639sQ.s();
                    IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                    str5 = str4;
                    f2 = f4;
                    j2 = j4;
                    interfaceC0659Gi3 = interfaceC0659Gi2;
                } else {
                    c7639sQ.X();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    } else {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    }
                    c7639sQ.s();
                    IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                    str5 = str4;
                    f2 = f4;
                    j2 = j4;
                    interfaceC0659Gi3 = interfaceC0659Gi2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
                }
            }
            i3 |= 196608;
            interfaceC0659Gi1 = interfaceC0659Gi0;
            if ((i3 & 374491) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                } else {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                }
                c7639sQ.s();
                IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                str5 = str4;
                f2 = f4;
                j2 = j4;
                interfaceC0659Gi3 = interfaceC0659Gi2;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                } else {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                }
                c7639sQ.s();
                IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                str5 = str4;
                f2 = f4;
                j2 = j4;
                interfaceC0659Gi3 = interfaceC0659Gi2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
            }
        }
        i3 |= 384;
        str3 = str2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                f2 = f;
                if (c7639sQ.g(f2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    if (c7639sQ.f(j2)) {
                    }
                    i3 |= i9;
                } else {
                    j2 = j;
                }
                i3 |= i9;
            } else {
                j2 = j;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((458752 & i) == 0) {
                    interfaceC0659Gi1 = interfaceC0659Gi0;
                    if (c7639sQ.i(interfaceC0659Gi1)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i3 & 374491) == 74898) {
                    c7639sQ.X();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    } else {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    }
                    c7639sQ.s();
                    IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                    str5 = str4;
                    f2 = f4;
                    j2 = j4;
                    interfaceC0659Gi3 = interfaceC0659Gi2;
                } else {
                    c7639sQ.X();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    } else {
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i4 == 0) {
                        }
                        if ((i2 & 16) != 0) {
                            C4506gi.a.a();
                            j3 = C4506gi.c().k;
                        } else {
                            j3 = j2;
                        }
                        if (i6 != 0) {
                            f4 = f3;
                            interfaceC0659Gi2 = CP.a;
                            str4 = str3;
                            j4 = j3;
                        } else {
                            f4 = f3;
                            str4 = str3;
                            j4 = j3;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                        }
                    }
                    c7639sQ.s();
                    IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                    str5 = str4;
                    f2 = f4;
                    j2 = j4;
                    interfaceC0659Gi3 = interfaceC0659Gi2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
                }
            }
            i3 |= 196608;
            interfaceC0659Gi1 = interfaceC0659Gi0;
            if ((i3 & 374491) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                } else {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                }
                c7639sQ.s();
                IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                str5 = str4;
                f2 = f4;
                j2 = j4;
                interfaceC0659Gi3 = interfaceC0659Gi2;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                } else {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                }
                c7639sQ.s();
                IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                str5 = str4;
                f2 = f4;
                j2 = j4;
                interfaceC0659Gi3 = interfaceC0659Gi2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                if (c7639sQ.f(j2)) {
                }
                i3 |= i9;
            } else {
                j2 = j;
            }
            i3 |= i9;
        } else {
            j2 = j;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((458752 & i) == 0) {
                interfaceC0659Gi1 = interfaceC0659Gi0;
                if (c7639sQ.i(interfaceC0659Gi1)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i3 & 374491) == 74898) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                } else {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                }
                c7639sQ.s();
                IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                str5 = str4;
                f2 = f4;
                j2 = j4;
                interfaceC0659Gi3 = interfaceC0659Gi2;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                } else {
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i4 == 0) {
                    }
                    if ((i2 & 16) != 0) {
                        C4506gi.a.a();
                        j3 = C4506gi.c().k;
                    } else {
                        j3 = j2;
                    }
                    if (i6 != 0) {
                        f4 = f3;
                        interfaceC0659Gi2 = CP.a;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                    }
                }
                c7639sQ.s();
                IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
                str5 = str4;
                f2 = f4;
                j2 = j4;
                interfaceC0659Gi3 = interfaceC0659Gi2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
            }
        }
        i3 |= 196608;
        interfaceC0659Gi1 = interfaceC0659Gi0;
        if ((i3 & 374491) == 74898) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    str3 = null;
                }
                if (i4 == 0) {
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().k;
                } else {
                    j3 = j2;
                }
                if (i6 != 0) {
                    f4 = f3;
                    interfaceC0659Gi2 = CP.a;
                    str4 = str3;
                    j4 = j3;
                } else {
                    f4 = f3;
                    str4 = str3;
                    j4 = j3;
                    interfaceC0659Gi2 = interfaceC0659Gi1;
                }
            } else {
                if (i8 != 0) {
                    str3 = null;
                }
                if (i4 == 0) {
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().k;
                } else {
                    j3 = j2;
                }
                if (i6 != 0) {
                    f4 = f3;
                    interfaceC0659Gi2 = CP.a;
                    str4 = str3;
                    j4 = j3;
                } else {
                    f4 = f3;
                    str4 = str3;
                    j4 = j3;
                    interfaceC0659Gi2 = interfaceC0659Gi1;
                }
            }
            c7639sQ.s();
            IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
            str5 = str4;
            f2 = f4;
            j2 = j4;
            interfaceC0659Gi3 = interfaceC0659Gi2;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    str3 = null;
                }
                if (i4 == 0) {
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().k;
                } else {
                    j3 = j2;
                }
                if (i6 != 0) {
                    f4 = f3;
                    interfaceC0659Gi2 = CP.a;
                    str4 = str3;
                    j4 = j3;
                } else {
                    f4 = f3;
                    str4 = str3;
                    j4 = j3;
                    interfaceC0659Gi2 = interfaceC0659Gi1;
                }
            } else {
                if (i8 != 0) {
                    str3 = null;
                }
                if (i4 == 0) {
                }
                if ((i2 & 16) != 0) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().k;
                } else {
                    j3 = j2;
                }
                if (i6 != 0) {
                    f4 = f3;
                    interfaceC0659Gi2 = CP.a;
                    str4 = str3;
                    j4 = j3;
                } else {
                    f4 = f3;
                    str4 = str3;
                    j4 = j3;
                    interfaceC0659Gi2 = interfaceC0659Gi1;
                }
            }
            c7639sQ.s();
            IH.f(d.d(C2527Yh1.b, 1.0f), null, null, null, null, ZF2.m(-351077831, c7639sQ, new C8843wu2(str4, f4, interfaceC0659Gi2, c6986pz0, j4, str)), c7639sQ, 196614, 30);
            str5 = str4;
            f2 = f4;
            j2 = j4;
            interfaceC0659Gi3 = interfaceC0659Gi2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new G91(c6986pz0, str, str5, f2, j2, interfaceC0659Gi3, i, i2);
        }
    }

    public static final void f(List list, List list2, C7639sQ c7639sQ, int i) {
        boolean z;
        int i2 = i;
        int i3 = 4;
        c7639sQ.d0(-1855589190);
        if (list.isEmpty() || Build.VERSION.SDK_INT < 29) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7064qG(i2, 2, list, list2);
                return;
            }
            return;
        }
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        ZB0 zb0E = AbstractC6820pM.e(list);
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0E.iterator();
        while (true) {
            z = false;
            if (!it.Q) {
                break;
            }
            Object next = it.next();
            String str = (String) AbstractC6552oM.L(((Number) next).intValue(), list2);
            if (str == null) {
                str = "";
            }
            if (AbstractC8011tn2.u(str, "image/", false) || AbstractC8011tn2.u(str, "video/", false) || str.length() == 0) {
                arrayList.add(next);
            }
        }
        List listL0 = AbstractC6552oM.l0(arrayList, 4);
        if (listL0.isEmpty()) {
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C7064qG(i2, 3, list, list2);
                return;
            }
            return;
        }
        InterfaceC6123mk1 interfaceC6123mk1L = T03.l(Q50.O, list, new C9379yu2(listL0, context, list, list2, null), c7639sQ, 582);
        if (((List) interfaceC6123mk1L.getValue()).isEmpty()) {
            BO1 bo1V3 = c7639sQ.v();
            if (bo1V3 != null) {
                bo1V3.d = new C7064qG(i2, i3, list, list2);
                return;
            }
            return;
        }
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ, 6);
        int i4 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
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
        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(-1725063775);
        for (C6613ob c6613ob : (List) interfaceC6123mk1L.getValue()) {
            C8770wd3 c8770wd3 = C6044mT.a;
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 64);
            C4506gi.a.a();
            AbstractC5030if3.b(c6613ob, null, AbstractC7183qh3.a(interfaceC3170bi1L, RW1.b(C4506gi.b().P * 14)), c8770wd3, c7639sQ, 24632, 232);
            i2 = i2;
            z = z;
        }
        int i5 = i2;
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, z, true);
        if (bo1G != null) {
            bo1G.d = new C7064qG(i5, 5, list, list2);
        }
    }
}
