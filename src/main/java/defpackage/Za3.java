package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.widget.TextView;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class Za3 {
    public static final void a(boolean z, C5533kZ0 c5533kZ0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-480868236);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c5533kZ0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            c7639sQ.b0(-2026609236);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C5303jh.b.m(applicationContext);
                c7639sQ.l0(objQ);
            }
            C5303jh c5303jh = (C5303jh) objQ;
            Object objI = AbstractC9355yo2.i(-2026607543, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C0754Hg(z, applicationContext, c5303jh, interfaceC6123mk1, null), Boolean.valueOf(z));
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new L4(z, c5533kZ0, i, 1);
                    return;
                }
                return;
            }
            AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(422925348, c7639sQ, new C0858Ig(c5533kZ0, interfaceC6123mk1, c5303jh, 0)), c7639sQ, 12582918, 126);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new L4(z, c5533kZ0, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:112:0x013c  */
    /* JADX WARN: Code duplicated, block: B:115:0x014a  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113 A[PHI: r4 r12 r22 r23
  0x0113: PHI (r4v9 java.lang.String) = (r4v4 java.lang.String), (r4v3 java.lang.String) binds: [B:114:0x0148, B:97:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r12v13 java.lang.String) = (r12v8 java.lang.String), (r12v7 java.lang.String) binds: [B:114:0x0148, B:97:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r22v2 java.lang.String) = (r22v0 java.lang.String), (r22v3 java.lang.String) binds: [B:114:0x0148, B:97:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x0113: PHI (r23v2 java.lang.String) = (r23v0 java.lang.String), (r23v3 java.lang.String) binds: [B:114:0x0148, B:97:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    public static final void b(String str, String str2, boolean z, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, String str4, String str5, String str6, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str7;
        String str8;
        String str9;
        String strI;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        int i5;
        String strI2;
        String strI3;
        String str10;
        String str11;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        BO1 bo1V;
        c7639sQ.d0(-2011556658);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                str7 = str3;
                int i6 = c7639sQ.g(str7) ? 2048 : 1024;
                i3 |= i6;
            } else {
                str7 = str3;
            }
            i3 |= i6;
        } else {
            str7 = str3;
        }
        if ((57344 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            if ((i2 & 32) == 0) {
                str8 = str4;
                int i7 = c7639sQ.g(str8) ? 131072 : 65536;
                i3 |= i7;
            } else {
                str8 = str4;
            }
            i3 |= i7;
        } else {
            str8 = str4;
        }
        int i8 = i2 & 64;
        if (i8 == 0) {
            if ((3670016 & i) == 0) {
                str9 = str5;
                i3 |= c7639sQ.g(str9) ? 1048576 : 524288;
            }
            if ((29360128 & i) == 0) {
                if ((i2 & 128) == 0) {
                    strI = str6;
                    int i9 = c7639sQ.g(strI) ? 8388608 : 4194304;
                    i3 |= i9;
                } else {
                    strI = str6;
                }
                i3 |= i9;
            } else {
                strI = str6;
            }
            i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i4 != 0) {
                if ((234881024 & i) == 0) {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    if (c7639sQ.i(interfaceC0035Ai2)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                    i3 |= i5;
                }
                if ((i3 & 191739611) == 38347922 || !c7639sQ.F()) {
                    c7639sQ.X();
                    if ((i & 1) != 0 || c7639sQ.D()) {
                        if ((i2 & 8) != 0) {
                            strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                        } else {
                            strI2 = str7;
                        }
                        if ((i2 & 32) != 0) {
                            strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                        } else {
                            strI3 = str8;
                        }
                        if (i8 != 0) {
                            str9 = null;
                        }
                        if ((i2 & 128) != 0) {
                            strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                        }
                        str10 = strI2;
                        str11 = strI3;
                        if (i4 != 0) {
                            interfaceC0035Ai3 = null;
                            str12 = str9;
                            str13 = strI;
                        }
                        c7639sQ.s();
                        C4506gi.a.a();
                        IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
                        str14 = str10;
                        str15 = str11;
                        str16 = str12;
                        str17 = str13;
                    } else {
                        c7639sQ.V();
                        str10 = str7;
                        str11 = str8;
                    }
                    str12 = str9;
                    str13 = strI;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    c7639sQ.s();
                    C4506gi.a.a();
                    IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
                    str14 = str10;
                    str15 = str11;
                    str16 = str12;
                    str17 = str13;
                } else {
                    c7639sQ.V();
                    str15 = str8;
                    str16 = str9;
                    str17 = strI;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    str14 = str7;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0526Fb(str, str2, z, str14, interfaceC0035Ai0, str15, str16, str17, interfaceC0035Ai3, i, i2);
                }
            }
            i3 |= 100663296;
            interfaceC0035Ai2 = interfaceC0035Ai1;
            if ((i3 & 191739611) == 38347922) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                }
                c7639sQ.s();
                C4506gi.a.a();
                IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
                str14 = str10;
                str15 = str11;
                str16 = str12;
                str17 = str13;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                }
                c7639sQ.s();
                C4506gi.a.a();
                IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
                str14 = str10;
                str15 = str11;
                str16 = str12;
                str17 = str13;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0526Fb(str, str2, z, str14, interfaceC0035Ai0, str15, str16, str17, interfaceC0035Ai3, i, i2);
            }
        }
        i3 |= 1572864;
        str9 = str5;
        if ((29360128 & i) == 0) {
            if ((i2 & 128) == 0) {
                strI = str6;
                if (c7639sQ.g(strI)) {
                }
                i3 |= i9;
            } else {
                strI = str6;
            }
            i3 |= i9;
        } else {
            strI = str6;
        }
        i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i4 != 0) {
            if ((234881024 & i) == 0) {
                interfaceC0035Ai2 = interfaceC0035Ai1;
                if (c7639sQ.i(interfaceC0035Ai2)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
                i3 |= i5;
            }
            if ((i3 & 191739611) == 38347922) {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                }
                c7639sQ.s();
                C4506gi.a.a();
                IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
                str14 = str10;
                str15 = str11;
                str16 = str12;
                str17 = str13;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                    } else {
                        strI2 = str7;
                    }
                    if ((i2 & 32) != 0) {
                        strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                    } else {
                        strI3 = str8;
                    }
                    if (i8 != 0) {
                        str9 = null;
                    }
                    if ((i2 & 128) != 0) {
                        strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                    }
                    str10 = strI2;
                    str11 = strI3;
                    if (i4 != 0) {
                        interfaceC0035Ai3 = null;
                        str12 = str9;
                        str13 = strI;
                    } else {
                        str12 = str9;
                        str13 = strI;
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                }
                c7639sQ.s();
                C4506gi.a.a();
                IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
                str14 = str10;
                str15 = str11;
                str16 = str12;
                str17 = str13;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0526Fb(str, str2, z, str14, interfaceC0035Ai0, str15, str16, str17, interfaceC0035Ai3, i, i2);
            }
        }
        i3 |= 100663296;
        interfaceC0035Ai2 = interfaceC0035Ai1;
        if ((i3 & 191739611) == 38347922) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                } else {
                    strI2 = str7;
                }
                if ((i2 & 32) != 0) {
                    strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                } else {
                    strI3 = str8;
                }
                if (i8 != 0) {
                    str9 = null;
                }
                if ((i2 & 128) != 0) {
                    strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                }
                str10 = strI2;
                str11 = strI3;
                if (i4 != 0) {
                    interfaceC0035Ai3 = null;
                    str12 = str9;
                    str13 = strI;
                } else {
                    str12 = str9;
                    str13 = strI;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                } else {
                    strI2 = str7;
                }
                if ((i2 & 32) != 0) {
                    strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                } else {
                    strI3 = str8;
                }
                if (i8 != 0) {
                    str9 = null;
                }
                if ((i2 & 128) != 0) {
                    strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                }
                str10 = strI2;
                str11 = strI3;
                if (i4 != 0) {
                    interfaceC0035Ai3 = null;
                    str12 = str9;
                    str13 = strI;
                } else {
                    str12 = str9;
                    str13 = strI;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                }
            }
            c7639sQ.s();
            C4506gi.a.a();
            IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
            str14 = str10;
            str15 = str11;
            str16 = str12;
            str17 = str13;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                } else {
                    strI2 = str7;
                }
                if ((i2 & 32) != 0) {
                    strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                } else {
                    strI3 = str8;
                }
                if (i8 != 0) {
                    str9 = null;
                }
                if ((i2 & 128) != 0) {
                    strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                }
                str10 = strI2;
                str11 = strI3;
                if (i4 != 0) {
                    interfaceC0035Ai3 = null;
                    str12 = str9;
                    str13 = strI;
                } else {
                    str12 = str9;
                    str13 = strI;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    strI2 = AbstractC5952m63.i(R.string.settings_core_perm_granted, c7639sQ);
                } else {
                    strI2 = str7;
                }
                if ((i2 & 32) != 0) {
                    strI3 = AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ);
                } else {
                    strI3 = str8;
                }
                if (i8 != 0) {
                    str9 = null;
                }
                if ((i2 & 128) != 0) {
                    strI = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
                }
                str10 = strI2;
                str11 = strI3;
                if (i4 != 0) {
                    interfaceC0035Ai3 = null;
                    str12 = str9;
                    str13 = strI;
                } else {
                    str12 = str9;
                    str13 = strI;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                }
            }
            c7639sQ.s();
            C4506gi.a.a();
            IH.f(a.q(d.d(C2527Yh1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), RW1.b(18), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-1636130494, c7639sQ, new C6778pB1(str12, z, str10, interfaceC0035Ai0, str, str2, str11, interfaceC0035Ai3, str13)), c7639sQ, 196614, 24);
            str14 = str10;
            str15 = str11;
            str16 = str12;
            str17 = str13;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0526Fb(str, str2, z, str14, interfaceC0035Ai0, str15, str16, str17, interfaceC0035Ai3, i, i2);
        }
    }

    public static final void c(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(643798185);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c7639sQ.b0(2121313816);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = R03.d(0);
                c7639sQ.l0(objQ);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ;
            c7639sQ.r(false);
            A03.a(interfaceC6289nN0, new C4585h1(interfaceC6289nN0, c8322uy1, 2), c7639sQ);
            I2 i3 = new I2(5);
            c7639sQ.b0(2121328836);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C0030Ah(7, c8322uy1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(i3, (InterfaceC0139Bi0) objQ2, c7639sQ, 56);
            I2 i4 = new I2(7);
            c7639sQ.b0(2121333658);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = new C0030Ah(8, c8322uy1);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            BU0 bu0G2 = AbstractC7837t83.g(i4, (InterfaceC0139Bi0) objQ3, c7639sQ, 56);
            c7639sQ.b0(2121351147);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = T03.h(null, H53.Y);
                c7639sQ.l0(objQ4);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ4;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C7313rB1(null, interfaceC6123mk1, context), Integer.valueOf(c8322uy1.h()));
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1495820063, c7639sQ, new C9148y3(context, interfaceC0035Ai0, c8322uy1, bu0G, interfaceC6123mk1, bu0G2)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 12, interfaceC0035Ai0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x0218  */
    /* JADX WARN: Code duplicated, block: B:98:0x0286  */
    public static final void d(C1033Jx2 c1033Jx2, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        C0513Ex2 c0513Ex2;
        String strC;
        String strC2;
        String str;
        String str2;
        String strI;
        String str3;
        C8322uy1 c8322uy1;
        InterfaceC6123mk1 interfaceC6123mk1;
        C8322uy1 c8322uy2;
        InterfaceC6123mk1 interfaceC6123mk2;
        c7639sQ.d0(-2019145565);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c1033Jx2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            AbstractC1344Mx2 abstractC1344Mx2T = C0675Gm0.t(c1033Jx2);
            c7639sQ.b0(-1747291475);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == obj) {
                objQ2 = T03.h(null, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-1747287326, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1747279815, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = R03.d(0);
                c7639sQ.l0(objI2);
            }
            C8322uy1 c8322uy3 = (C8322uy1) objI2;
            c7639sQ.r(false);
            InterfaceC0035Ai0 c8653wB1 = null;
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C0828Hy1.R, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C0828Hy1.S, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C0828Hy1.T, c7639sQ, 3080, 6);
            c7639sQ.b0(-1747258328);
            boolean zG = c7639sQ.g(abstractC1344Mx2T) | ((i3 & 14) == 4);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == obj) {
                Object c8385vB1 = new C8385vB1(abstractC1344Mx2T, c1033Jx2, interfaceC6123mk3, interfaceC6123mk4, null);
                c7639sQ.l0(c8385vB1);
                objQ3 = c8385vB1;
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, abstractC1344Mx2T);
            BU0 bu0G = AbstractC7837t83.g(new I2(6), new UX0(context, c1033Jx2, interfaceC0035Ai0, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk3), c7639sQ, 8);
            C0513Ex2 c0513Ex2R = (C0513Ex2) interfaceC6123mk3.getValue();
            if (c0513Ex2R != null) {
                c0513Ex2 = c0513Ex2R;
            } else if (abstractC1344Mx2T != null) {
                c0513Ex2R = C0675Gm0.r(abstractC1344Mx2T);
                c0513Ex2 = c0513Ex2R;
            } else {
                c0513Ex2 = null;
            }
            String strI2 = AbstractC5952m63.i(R.string.settings_core_perm_termux_title, c7639sQ);
            C1137Kx2 c1137Kx2 = C1137Kx2.f;
            if (AbstractC2894ag3.b(abstractC1344Mx2T, c1137Kx2)) {
                strC = PU1.c(c7639sQ, -1747156648, R.string.settings_core_perm_termux_not_installed, c7639sQ, false);
            } else {
                strC = abstractC1344Mx2T instanceof C1240Lx2 ? PU1.c(c7639sQ, -1747153034, R.string.settings_core_perm_termux_wrong_build, c7639sQ, false) : PU1.c(c7639sQ, -1747150382, R.string.settings_core_perm_termux_default, c7639sQ, false);
            }
            String str4 = strC;
            boolean zB = AbstractC2894ag3.b(abstractC1344Mx2T, C1137Kx2.e);
            if (AbstractC2894ag3.b(abstractC1344Mx2T, c1137Kx2)) {
                strC2 = PU1.c(c7639sQ, -1747143486, R.string.settings_core_get, c7639sQ, false);
            } else {
                strC2 = abstractC1344Mx2T instanceof C1240Lx2 ? PU1.c(c7639sQ, -1747140569, R.string.settings_core_perm_fix, c7639sQ, false) : PU1.c(c7639sQ, -1747138391, R.string.settings_core_perm_grant, c7639sQ, false);
            }
            String str5 = strC2;
            if (((String) interfaceC6123mk4.getValue()) != null) {
                str2 = (String) interfaceC6123mk4.getValue();
            } else if (c8322uy3.h() != 0) {
                str2 = "Testing: one command is on its way to Termux. This takes a few seconds.";
            } else {
                if (c0513Ex2 != null) {
                    str2 = c0513Ex2.a;
                } else {
                    str = null;
                }
                strI = AbstractC5952m63.i(R.string.settings_core_perm_test, c7639sQ);
                if (c8322uy3.h() == 0) {
                    if (c0513Ex2 != null) {
                        str3 = c0513Ex2.b;
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (str3.length() != 0) {
                        strI = str3;
                    }
                }
                String str6 = strI;
                if (c8322uy3.h() != 0) {
                    c8322uy1 = c8322uy3;
                    interfaceC6123mk1 = interfaceC6123mk3;
                    c8653wB1 = new C4894i90((C3639dU) wu, c8322uy1, interfaceC6123mk1, context);
                } else {
                    c8322uy1 = c8322uy3;
                    interfaceC6123mk1 = interfaceC6123mk3;
                    if (c0513Ex2 == null && c0513Ex2.c != 1) {
                        c8322uy2 = c8322uy1;
                        interfaceC6123mk2 = interfaceC6123mk1;
                        c8653wB1 = new C8653wB1(c0513Ex2, abstractC1344Mx2T, c1033Jx2, context, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk5, bu0G, interfaceC6123mk2, (C3639dU) wu, c8322uy2);
                    }
                    b(strI2, str4, zB, null, new C2133Un(abstractC1344Mx2T, c1033Jx2, context, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk5, bu0G, interfaceC6123mk2, (C3639dU) wu, c8322uy2), str5, str, str6, c8653wB1, c7639sQ, 0, 8);
                    if (AbstractC2894ag3.b(abstractC1344Mx2T, c1137Kx2)) {
                        B93.b(0, c7639sQ);
                    }
                }
                c8322uy2 = c8322uy1;
                interfaceC6123mk2 = interfaceC6123mk1;
                b(strI2, str4, zB, null, new C2133Un(abstractC1344Mx2T, c1033Jx2, context, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk5, bu0G, interfaceC6123mk2, (C3639dU) wu, c8322uy2), str5, str, str6, c8653wB1, c7639sQ, 0, 8);
                if (AbstractC2894ag3.b(abstractC1344Mx2T, c1137Kx2)) {
                    B93.b(0, c7639sQ);
                }
            }
            str = str2;
            strI = AbstractC5952m63.i(R.string.settings_core_perm_test, c7639sQ);
            if (c8322uy3.h() == 0) {
                if (c0513Ex2 != null) {
                    str3 = c0513Ex2.b;
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = "";
                }
                if (str3.length() != 0) {
                    strI = str3;
                }
            }
            String str7 = strI;
            if (c8322uy3.h() != 0) {
                c8322uy1 = c8322uy3;
                interfaceC6123mk1 = interfaceC6123mk3;
                c8653wB1 = new C4894i90((C3639dU) wu, c8322uy1, interfaceC6123mk1, context);
            } else {
                c8322uy1 = c8322uy3;
                interfaceC6123mk1 = interfaceC6123mk3;
                if (c0513Ex2 == null) {
                }
                b(strI2, str4, zB, null, new C2133Un(abstractC1344Mx2T, c1033Jx2, context, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk5, bu0G, interfaceC6123mk2, (C3639dU) wu, c8322uy2), str5, str, str7, c8653wB1, c7639sQ, 0, 8);
                if (AbstractC2894ag3.b(abstractC1344Mx2T, c1137Kx2)) {
                    B93.b(0, c7639sQ);
                }
            }
            c8322uy2 = c8322uy1;
            interfaceC6123mk2 = interfaceC6123mk1;
            b(strI2, str4, zB, null, new C2133Un(abstractC1344Mx2T, c1033Jx2, context, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk5, bu0G, interfaceC6123mk2, (C3639dU) wu, c8322uy2), str5, str, str7, c8653wB1, c7639sQ, 0, 8);
            if (AbstractC2894ag3.b(abstractC1344Mx2T, c1137Kx2)) {
                B93.b(0, c7639sQ);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(c1033Jx2, interfaceC0035Ai0, i, 5);
        }
    }

    public static final void e(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, C8322uy1 c8322uy1) {
        int iH = c8322uy1.h() + 1;
        c8322uy1.i(iH);
        interfaceC6123mk1.setValue(null);
        AbstractC5030if3.f(c3639dU, null, 0, new C8921xB1(context, iH, c8322uy1, interfaceC6123mk1, null), 3);
    }

    public static final void f(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(i);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void g(AbstractC1344Mx2 abstractC1344Mx2, C1033Jx2 c1033Jx2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, BU0 bu0, InterfaceC6123mk1 interfaceC6123mk4, C3639dU c3639dU, C8322uy1 c8322uy1, int i) {
        Object nu1;
        String strConcat;
        String str;
        C0513Ex2 c0513Ex2 = null;
        interfaceC6123mk1.setValue(null);
        int iC = AbstractC0094Ax.C(i);
        if (iC != 0) {
            boolean zD = true;
            if (iC == 1) {
                C0409Dx2 c0409Dx2 = C0409Dx2.a;
                interfaceC6123mk2.setValue(Boolean.valueOf(C0409Dx2.e(context)));
                interfaceC6123mk3.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
                try {
                    bu0.f("com.termux.permission.RUN_COMMAND");
                    nu1 = UG2.a;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    File file = AbstractC3806e6.a;
                    C1137Kx2 c1137Kx2 = C1137Kx2.b;
                    AbstractC3806e6.c(C0675Gm0.b0("tap", c1137Kx2, 0L, c1033Jx2, null));
                    interfaceC6123mk4.setValue(C0675Gm0.r(c1137Kx2));
                    return;
                }
                return;
            }
            if (iC == 6) {
                e(c3639dU, interfaceC6123mk4, context, c8322uy1);
                return;
            }
            if (((C0513Ex2) interfaceC6123mk4.getValue()) == null && abstractC1344Mx2 != null) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c(C0675Gm0.b0("tap", abstractC1344Mx2, 0L, c1033Jx2, null));
            }
            C0409Dx2 c0409Dx3 = C0409Dx2.a;
            switch (AbstractC0094Ax.C(i)) {
                case 0:
                case 1:
                case 6:
                    if (!zD) {
                        switch (AbstractC0094Ax.C(i)) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                break;
                            case 7:
                                c0513Ex2 = new C0513Ex2("The line is copied and Termux was opened. In Termux: press and hold on the screen, tap Paste, then Enter. When that is done, tap Test.", 7, "Test");
                                break;
                            case 8:
                                c0513Ex2 = new C0513Ex2("Termux was opened. Leave it running in the background, then tap Test.", 7, "Test");
                                break;
                            default:
                                throw new C6288nN();
                        }
                        if (c0513Ex2 != null) {
                            interfaceC6123mk4.setValue(c0513Ex2);
                            return;
                        }
                        return;
                    }
                    switch (AbstractC0094Ax.C(i)) {
                        case 0:
                        case 1:
                        case 6:
                            strConcat = "";
                            break;
                        case 2:
                            strConcat = "This phone would not open that page. Open Settings, then Apps, then Maya, then Permissions, by hand.";
                            break;
                        case 3:
                            strConcat = "No browser opened. Type this address into one: f-droid.org/packages/com.termux";
                            break;
                        case 4:
                            strConcat = "The download could not start from here. Get Termux from F-Droid instead: f-droid.org/packages/com.termux (not the Play Store version).";
                            break;
                        case 5:
                            strConcat = "This phone would not open Termux's page. Open Settings, then Apps, then Termux, and uninstall it there.";
                            break;
                        case 7:
                            strConcat = "That could not be done from here. Open Termux yourself and type this line, then Enter: ".concat("mkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings");
                            break;
                        case 8:
                            strConcat = "Termux could not be opened from here. Open it yourself, then come back and tap Test.";
                            break;
                        default:
                            throw new C6288nN();
                    }
                    interfaceC6123mk1.setValue(strConcat);
                case 2:
                    zD = C0409Dx2.d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)));
                    break;
                case 3:
                    zD = C0409Dx2.d(context, new Intent("android.intent.action.VIEW", Uri.parse("https://f-droid.org/packages/com.termux/")));
                    break;
                case 4:
                    C3770dy2 c3770dy2 = C3770dy2.a;
                    C3770dy2.j(context, C0409Dx2.a(context));
                    break;
                case 5:
                    zD = C0409Dx2.d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", "com.termux", null)));
                    break;
                case 7:
                    zD = C0409Dx2.g(context);
                    break;
                case 8:
                    C1556Oy2 c1556Oy2 = C1556Oy2.a;
                    zD = C1556Oy2.k(context);
                    break;
                default:
                    throw new C6288nN();
            }
            File file3 = AbstractC3806e6.a;
            switch (i) {
                case 1:
                    str = "NONE";
                    break;
                case 2:
                    str = "ASK";
                    break;
                case 3:
                    str = "APP_SETTINGS";
                    break;
                case 4:
                    str = "GET_TERMUX";
                    break;
                case 5:
                    str = "DOWNLOAD_TERMUX";
                    break;
                case 6:
                    str = "REMOVE_TERMUX";
                    break;
                case 7:
                    str = "TEST";
                    break;
                case 8:
                    str = "PASTE_LINE";
                    break;
                case 9:
                    str = "OPEN_TERMUX";
                    break;
                default:
                    throw null;
            }
            AbstractC3806e6.c("TERMUX cure " + str + " opened=" + zD);
            if (!zD) {
                switch (AbstractC0094Ax.C(i)) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    case 7:
                        c0513Ex2 = new C0513Ex2("The line is copied and Termux was opened. In Termux: press and hold on the screen, tap Paste, then Enter. When that is done, tap Test.", 7, "Test");
                        break;
                    case 8:
                        c0513Ex2 = new C0513Ex2("Termux was opened. Leave it running in the background, then tap Test.", 7, "Test");
                        break;
                    default:
                        throw new C6288nN();
                }
                if (c0513Ex2 != null) {
                    interfaceC6123mk4.setValue(c0513Ex2);
                    return;
                }
                return;
            }
            switch (AbstractC0094Ax.C(i)) {
                case 0:
                case 1:
                case 6:
                    strConcat = "";
                    break;
                case 2:
                    strConcat = "This phone would not open that page. Open Settings, then Apps, then Maya, then Permissions, by hand.";
                    break;
                case 3:
                    strConcat = "No browser opened. Type this address into one: f-droid.org/packages/com.termux";
                    break;
                case 4:
                    strConcat = "The download could not start from here. Get Termux from F-Droid instead: f-droid.org/packages/com.termux (not the Play Store version).";
                    break;
                case 5:
                    strConcat = "This phone would not open Termux's page. Open Settings, then Apps, then Termux, and uninstall it there.";
                    break;
                case 7:
                    strConcat = "That could not be done from here. Open Termux yourself and type this line, then Enter: ".concat("mkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings");
                    break;
                case 8:
                    strConcat = "Termux could not be opened from here. Open it yourself, then come back and tap Test.";
                    break;
                default:
                    throw new C6288nN();
            }
            interfaceC6123mk1.setValue(strConcat);
        }
    }

    public static UJ1 h(TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new UJ1(AbstractC4369gB2.c(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = AbstractC3833eB2.a(textView);
        int iD = AbstractC3833eB2.d(textView);
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (textView.getInputType() & 15) != 3) {
            boolean z = textView.getLayoutDirection() == 1;
            switch (textView.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    textDirectionHeuristic = !z ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(AbstractC4369gB2.b(AbstractC4101fB2.a(textView.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new UJ1(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static void i(TextView textView, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC4369gB2.d(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void j(TextView textView, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }
}
