package defpackage;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.focus.b;

/* JADX INFO: renamed from: ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3395ca extends AbstractC1386Ni0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3395ca(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.W = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        ContentCaptureSession contentCaptureSessionA;
        EnumC0647Gf0 enumC0647Gf0;
        UG2 ug2;
        C5319jk1 c5319jk1;
        C5319jk1 c5319jk2;
        C8241uf0 c8241uf0;
        C5319jk1 c5319jk3;
        int i;
        Object[] objArr;
        long[] jArr;
        EnumC0647Gf0 enumC0647Gf1;
        int i2;
        Object[] objArr2;
        long[] jArr2;
        EnumC0647Gf0 enumC0647Gf2;
        C8266uk1 c8266uk1;
        C5319jk1 c5319jk4;
        C8241uf0 c8241uf1;
        Object[] objArr3;
        long[] jArr3;
        int i3;
        Object[] objArr4;
        long[] jArr4;
        C8266uk1 c8266uk2;
        long[] jArr5;
        EnumC0647Gf0 enumC0647Gf3;
        UG2 ug3;
        EnumC0647Gf0 enumC0647Gf4 = EnumC0647Gf0.Q;
        UG2 ug4 = UG2.a;
        Object obj = this.P;
        switch (this.W) {
            case 0:
                QS qs = null;
                View view = (View) obj;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30) {
                    HL2.a(view, 1);
                }
                if (i4 >= 29 && (contentCaptureSessionA = GL2.a(view)) != null) {
                    qs = new QS(contentCaptureSessionA, view);
                }
                return qs;
            case 1:
                C6608oa c6608oa = (C6608oa) obj;
                if (c6608oa.isFocused() || c6608oa.hasFocus()) {
                    c6608oa.clearFocus();
                }
                return ug4;
            case 2:
                return ((C6608oa) obj).t();
            case 3:
                C8241uf0 c8241uf2 = (C8241uf0) obj;
                C5319jk1 c5319jk5 = c8241uf2.e;
                Object[] objArr5 = c5319jk5.b;
                long[] jArr6 = c5319jk5.a;
                int length = jArr6.length - 2;
                char c = 7;
                C5319jk1 c5319jk6 = c8241uf2.c;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr6[i5];
                        c5319jk1 = c5319jk5;
                        if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) ((InterfaceC0127Bf0) objArr5[(i5 << 3) + i7]);
                                    AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai1.O;
                                    objArr4 = objArr5;
                                    if (abstractC2902ai1B.a0) {
                                        C8266uk1 c8266uk3 = null;
                                        while (abstractC2902ai1B != null) {
                                            C8266uk1 c8266uk4 = c8266uk3;
                                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                                c5319jk6.a((C0751Hf0) abstractC2902ai1B);
                                            } else {
                                                if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                                    AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1B).c0;
                                                    jArr5 = jArr6;
                                                    int i8 = 0;
                                                    while (abstractC2902ai2 != null) {
                                                        UG2 ug5 = ug4;
                                                        if ((abstractC2902ai2.Q & 1024) != 0) {
                                                            i8++;
                                                            if (i8 == 1) {
                                                                enumC0647Gf4 = enumC0647Gf4;
                                                                abstractC2902ai1B = abstractC2902ai2;
                                                            } else {
                                                                C8266uk1 c8266uk5 = c8266uk4 == null ? new C8266uk1(new AbstractC2902ai1[16]) : c8266uk4;
                                                                if (abstractC2902ai1B != null) {
                                                                    c8266uk5.c(abstractC2902ai1B);
                                                                    abstractC2902ai1B = null;
                                                                }
                                                                c8266uk5.c(abstractC2902ai2);
                                                                c8266uk4 = c8266uk5;
                                                                i8 = i8;
                                                            }
                                                        } else {
                                                            enumC0647Gf4 = enumC0647Gf4;
                                                        }
                                                        abstractC2902ai2 = abstractC2902ai2.T;
                                                        ug4 = ug5;
                                                        enumC0647Gf4 = enumC0647Gf4;
                                                    }
                                                    enumC0647Gf3 = enumC0647Gf4;
                                                    ug3 = ug4;
                                                    if (i8 == 1) {
                                                        c8266uk3 = c8266uk4;
                                                    }
                                                    jArr6 = jArr5;
                                                    ug4 = ug3;
                                                    enumC0647Gf4 = enumC0647Gf3;
                                                }
                                                c8266uk3 = c8266uk4;
                                                abstractC2902ai1B = S03.b(c8266uk3);
                                                jArr6 = jArr5;
                                                ug4 = ug3;
                                                enumC0647Gf4 = enumC0647Gf3;
                                            }
                                            enumC0647Gf3 = enumC0647Gf4;
                                            ug3 = ug4;
                                            jArr5 = jArr6;
                                            c8266uk3 = c8266uk4;
                                            abstractC2902ai1B = S03.b(c8266uk3);
                                            jArr6 = jArr5;
                                            ug4 = ug3;
                                            enumC0647Gf4 = enumC0647Gf3;
                                        }
                                        enumC0647Gf4 = enumC0647Gf4;
                                        ug4 = ug4;
                                        jArr4 = jArr6;
                                        AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai1.O;
                                        if (!abstractC2902ai3.a0) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        C8266uk1 c8266uk6 = new C8266uk1(new AbstractC2902ai1[16]);
                                        AbstractC2902ai1 abstractC2902ai4 = abstractC2902ai3.T;
                                        if (abstractC2902ai4 == null) {
                                            S03.a(c8266uk6, abstractC2902ai3);
                                        } else {
                                            c8266uk6.c(abstractC2902ai4);
                                        }
                                        while (c8266uk6.m()) {
                                            AbstractC2902ai1 abstractC2902ai1B2 = (AbstractC2902ai1) c8266uk6.o(c8266uk6.Q - 1);
                                            if ((abstractC2902ai1B2.R & 1024) == 0) {
                                                S03.a(c8266uk6, abstractC2902ai1B2);
                                            } else {
                                                while (abstractC2902ai1B2 != null) {
                                                    if ((abstractC2902ai1B2.Q & 1024) != 0) {
                                                        C8266uk1 c8266uk7 = null;
                                                        while (abstractC2902ai1B2 != null) {
                                                            if (abstractC2902ai1B2 instanceof C0751Hf0) {
                                                                c5319jk6.a((C0751Hf0) abstractC2902ai1B2);
                                                            } else {
                                                                if ((abstractC2902ai1B2.Q & 1024) != 0 && (abstractC2902ai1B2 instanceof AbstractC5260jY)) {
                                                                    AbstractC2902ai1 abstractC2902ai5 = ((AbstractC5260jY) abstractC2902ai1B2).c0;
                                                                    int i9 = 0;
                                                                    while (abstractC2902ai5 != null) {
                                                                        if ((abstractC2902ai5.Q & 1024) != 0) {
                                                                            i9++;
                                                                            if (i9 == 1) {
                                                                                c8266uk6 = c8266uk6;
                                                                                abstractC2902ai1B2 = abstractC2902ai5;
                                                                            } else {
                                                                                if (c8266uk7 == null) {
                                                                                    c8266uk7 = new C8266uk1(new AbstractC2902ai1[16]);
                                                                                }
                                                                                if (abstractC2902ai1B2 != null) {
                                                                                    c8266uk7.c(abstractC2902ai1B2);
                                                                                    abstractC2902ai1B2 = null;
                                                                                }
                                                                                c8266uk7.c(abstractC2902ai5);
                                                                            }
                                                                        } else {
                                                                            c8266uk6 = c8266uk6;
                                                                        }
                                                                        abstractC2902ai5 = abstractC2902ai5.T;
                                                                        c8266uk6 = c8266uk6;
                                                                    }
                                                                    c8266uk2 = c8266uk6;
                                                                    if (i9 == 1) {
                                                                    }
                                                                    c8266uk6 = c8266uk2;
                                                                }
                                                                abstractC2902ai1B2 = S03.b(c8266uk7);
                                                                c8266uk6 = c8266uk2;
                                                            }
                                                            c8266uk2 = c8266uk6;
                                                            abstractC2902ai1B2 = S03.b(c8266uk7);
                                                            c8266uk6 = c8266uk2;
                                                        }
                                                    }
                                                    abstractC2902ai1B2 = abstractC2902ai1B2.T;
                                                    c8266uk6 = c8266uk6;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    j >>= 8;
                                    i7++;
                                    objArr5 = objArr4;
                                    jArr6 = jArr4;
                                    ug4 = ug4;
                                    enumC0647Gf4 = enumC0647Gf4;
                                } else {
                                    objArr4 = objArr5;
                                }
                                jArr4 = jArr6;
                                j >>= 8;
                                i7++;
                                objArr5 = objArr4;
                                jArr6 = jArr4;
                                ug4 = ug4;
                                enumC0647Gf4 = enumC0647Gf4;
                            }
                            enumC0647Gf0 = enumC0647Gf4;
                            ug2 = ug4;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i3 = 1;
                            if (i6 == 8) {
                            }
                        } else {
                            enumC0647Gf0 = enumC0647Gf4;
                            ug2 = ug4;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i3 = 1;
                        }
                        if (i5 != length) {
                            i5 += i3;
                            c5319jk5 = c5319jk1;
                            objArr5 = objArr3;
                            jArr6 = jArr3;
                            ug4 = ug2;
                            enumC0647Gf4 = enumC0647Gf0;
                            c = 7;
                        }
                    }
                } else {
                    enumC0647Gf0 = enumC0647Gf4;
                    ug2 = ug4;
                    c5319jk1 = c5319jk5;
                }
                c5319jk1.b();
                C5319jk1 c5319jk7 = c8241uf2.d;
                Object[] objArr6 = c5319jk7.b;
                long[] jArr7 = c5319jk7.a;
                int length2 = jArr7.length - 2;
                C5319jk1 c5319jk8 = c8241uf2.f;
                if (length2 >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j2 = jArr7[i10];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j2 & 255) < 128) {
                                    InterfaceC6634of0 interfaceC6634of0 = (InterfaceC6634of0) objArr6[(i10 << 3) + i12];
                                    AbstractC2902ai1 abstractC2902ai6 = (AbstractC2902ai1) interfaceC6634of0;
                                    objArr2 = objArr6;
                                    AbstractC2902ai1 abstractC2902ai1B3 = abstractC2902ai6.O;
                                    jArr2 = jArr7;
                                    if (abstractC2902ai1B3.a0) {
                                        EnumC0647Gf0 enumC0647Gf5 = enumC0647Gf0;
                                        boolean z = false;
                                        boolean z2 = true;
                                        C0751Hf0 c0751Hf0 = null;
                                        C8266uk1 c8266uk8 = null;
                                        while (abstractC2902ai1B3 != null) {
                                            EnumC0647Gf0 enumC0647Gf6 = enumC0647Gf5;
                                            if (abstractC2902ai1B3 instanceof C0751Hf0) {
                                                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B3;
                                                if (c0751Hf0 != null) {
                                                    z = true;
                                                }
                                                if (c5319jk6.c(c0751Hf1)) {
                                                    c5319jk8.a(c0751Hf1);
                                                    z2 = false;
                                                }
                                                c0751Hf0 = c0751Hf1;
                                            } else {
                                                if ((abstractC2902ai1B3.Q & 1024) != 0 && (abstractC2902ai1B3 instanceof AbstractC5260jY)) {
                                                    AbstractC2902ai1 abstractC2902ai7 = ((AbstractC5260jY) abstractC2902ai1B3).c0;
                                                    c5319jk4 = c5319jk1;
                                                    int i13 = 0;
                                                    while (abstractC2902ai7 != null) {
                                                        C8241uf0 c8241uf3 = c8241uf2;
                                                        if ((abstractC2902ai7.Q & 1024) != 0) {
                                                            i13++;
                                                            if (i13 == 1) {
                                                                c5319jk7 = c5319jk7;
                                                                abstractC2902ai1B3 = abstractC2902ai7;
                                                            } else {
                                                                C8266uk1 c8266uk9 = c8266uk8 == null ? new C8266uk1(new AbstractC2902ai1[16]) : c8266uk8;
                                                                if (abstractC2902ai1B3 != null) {
                                                                    c8266uk9.c(abstractC2902ai1B3);
                                                                    abstractC2902ai1B3 = null;
                                                                }
                                                                c8266uk9.c(abstractC2902ai7);
                                                                c8266uk8 = c8266uk9;
                                                                i13 = i13;
                                                            }
                                                        } else {
                                                            c5319jk7 = c5319jk7;
                                                        }
                                                        abstractC2902ai7 = abstractC2902ai7.T;
                                                        c8241uf2 = c8241uf3;
                                                        c5319jk7 = c5319jk7;
                                                    }
                                                    c5319jk7 = c5319jk7;
                                                    c8241uf1 = c8241uf2;
                                                    if (i13 != 1) {
                                                        abstractC2902ai1B3 = S03.b(c8266uk8);
                                                    }
                                                }
                                                enumC0647Gf5 = enumC0647Gf6;
                                                c5319jk1 = c5319jk4;
                                                c8241uf2 = c8241uf1;
                                                c5319jk7 = c5319jk7;
                                            }
                                            c8241uf1 = c8241uf2;
                                            c5319jk4 = c5319jk1;
                                            abstractC2902ai1B3 = S03.b(c8266uk8);
                                            enumC0647Gf5 = enumC0647Gf6;
                                            c5319jk1 = c5319jk4;
                                            c8241uf2 = c8241uf1;
                                            c5319jk7 = c5319jk7;
                                        }
                                        c5319jk7 = c5319jk7;
                                        enumC0647Gf2 = enumC0647Gf5;
                                        c8241uf2 = c8241uf2;
                                        c5319jk1 = c5319jk1;
                                        AbstractC2902ai1 abstractC2902ai8 = abstractC2902ai6.O;
                                        if (!abstractC2902ai8.a0) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        C8266uk1 c8266uk10 = new C8266uk1(new AbstractC2902ai1[16]);
                                        AbstractC2902ai1 abstractC2902ai9 = abstractC2902ai8.T;
                                        if (abstractC2902ai9 == null) {
                                            S03.a(c8266uk10, abstractC2902ai8);
                                        } else {
                                            c8266uk10.c(abstractC2902ai9);
                                        }
                                        while (c8266uk10.m()) {
                                            AbstractC2902ai1 abstractC2902ai1B4 = (AbstractC2902ai1) c8266uk10.o(c8266uk10.Q - 1);
                                            if ((abstractC2902ai1B4.R & 1024) == 0) {
                                                S03.a(c8266uk10, abstractC2902ai1B4);
                                            } else {
                                                while (true) {
                                                    if (abstractC2902ai1B4 != null) {
                                                        if ((abstractC2902ai1B4.Q & 1024) != 0) {
                                                            C8266uk1 c8266uk11 = null;
                                                            while (abstractC2902ai1B4 != null) {
                                                                if (abstractC2902ai1B4 instanceof C0751Hf0) {
                                                                    C0751Hf0 c0751Hf2 = (C0751Hf0) abstractC2902ai1B4;
                                                                    if (c0751Hf0 != null) {
                                                                        z = true;
                                                                    }
                                                                    if (c5319jk6.c(c0751Hf2)) {
                                                                        c5319jk8.a(c0751Hf2);
                                                                        z2 = false;
                                                                    }
                                                                    c0751Hf0 = c0751Hf2;
                                                                } else {
                                                                    if ((abstractC2902ai1B4.Q & 1024) != 0 && (abstractC2902ai1B4 instanceof AbstractC5260jY)) {
                                                                        AbstractC2902ai1 abstractC2902ai10 = ((AbstractC5260jY) abstractC2902ai1B4).c0;
                                                                        int i14 = 0;
                                                                        while (abstractC2902ai10 != null) {
                                                                            if ((abstractC2902ai10.Q & 1024) != 0) {
                                                                                i14++;
                                                                                if (i14 == 1) {
                                                                                    abstractC2902ai1B4 = abstractC2902ai10;
                                                                                } else {
                                                                                    if (c8266uk11 == null) {
                                                                                        c8266uk11 = new C8266uk1(new AbstractC2902ai1[16]);
                                                                                    }
                                                                                    if (abstractC2902ai1B4 != null) {
                                                                                        c8266uk11.c(abstractC2902ai1B4);
                                                                                        abstractC2902ai1B4 = null;
                                                                                    }
                                                                                    c8266uk11.c(abstractC2902ai10);
                                                                                }
                                                                                abstractC2902ai10 = abstractC2902ai10.T;
                                                                                c8266uk10 = c8266uk10;
                                                                            }
                                                                            abstractC2902ai10 = abstractC2902ai10.T;
                                                                            c8266uk10 = c8266uk10;
                                                                        }
                                                                        c8266uk1 = c8266uk10;
                                                                        if (i14 == 1) {
                                                                        }
                                                                        c8266uk10 = c8266uk1;
                                                                    }
                                                                    abstractC2902ai1B4 = S03.b(c8266uk11);
                                                                    c8266uk10 = c8266uk1;
                                                                }
                                                                c8266uk1 = c8266uk10;
                                                                abstractC2902ai1B4 = S03.b(c8266uk11);
                                                                c8266uk10 = c8266uk1;
                                                            }
                                                        } else {
                                                            abstractC2902ai1B4 = abstractC2902ai1B4.T;
                                                            c8266uk10 = c8266uk10;
                                                        }
                                                    }
                                                }
                                            }
                                            c8266uk10 = c8266uk10;
                                        }
                                        if (z2) {
                                            interfaceC6634of0.Z(z ? AbstractC9445z83.b(interfaceC6634of0) : c0751Hf0 != null ? c0751Hf0.R0() : enumC0647Gf2);
                                        }
                                    } else {
                                        EnumC0647Gf0 enumC0647Gf7 = enumC0647Gf0;
                                        interfaceC6634of0.Z(enumC0647Gf7);
                                        enumC0647Gf2 = enumC0647Gf7;
                                    }
                                    j2 >>= 8;
                                    i12++;
                                    objArr6 = objArr2;
                                    jArr7 = jArr2;
                                    enumC0647Gf0 = enumC0647Gf2;
                                    c5319jk1 = c5319jk1;
                                    c8241uf2 = c8241uf2;
                                    c5319jk7 = c5319jk7;
                                } else {
                                    objArr2 = objArr6;
                                    jArr2 = jArr7;
                                    enumC0647Gf2 = enumC0647Gf0;
                                }
                                j2 >>= 8;
                                i12++;
                                objArr6 = objArr2;
                                jArr7 = jArr2;
                                enumC0647Gf0 = enumC0647Gf2;
                                c5319jk1 = c5319jk1;
                                c8241uf2 = c8241uf2;
                                c5319jk7 = c5319jk7;
                            }
                            c5319jk2 = c5319jk7;
                            objArr = objArr6;
                            jArr = jArr7;
                            c8241uf0 = c8241uf2;
                            c5319jk3 = c5319jk1;
                            enumC0647Gf1 = enumC0647Gf0;
                            i2 = 1;
                            if (i11 == 8) {
                            }
                        } else {
                            c5319jk2 = c5319jk7;
                            objArr = objArr6;
                            jArr = jArr7;
                            c8241uf0 = c8241uf2;
                            c5319jk3 = c5319jk1;
                            enumC0647Gf1 = enumC0647Gf0;
                            i2 = 1;
                        }
                        if (i10 != length2) {
                            i10 += i2;
                            objArr6 = objArr;
                            jArr7 = jArr;
                            enumC0647Gf0 = enumC0647Gf1;
                            c5319jk1 = c5319jk3;
                            c8241uf2 = c8241uf0;
                            c5319jk7 = c5319jk2;
                        }
                    }
                } else {
                    c5319jk2 = c5319jk7;
                    c8241uf0 = c8241uf2;
                    c5319jk3 = c5319jk1;
                }
                c5319jk2.b();
                Object[] objArr7 = c5319jk6.b;
                long[] jArr8 = c5319jk6.a;
                int length3 = jArr8.length - 2;
                if (length3 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j3 = jArr8[i15];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length3)) >>> 31);
                            for (int i17 = 0; i17 < i16; i17++) {
                                if ((j3 & 255) < 128) {
                                    C0751Hf0 c0751Hf3 = (C0751Hf0) objArr7[(i15 << 3) + i17];
                                    if (c0751Hf3.a0) {
                                        EnumC0647Gf0 enumC0647Gf0R0 = c0751Hf3.R0();
                                        c0751Hf3.U0();
                                        if (enumC0647Gf0R0 != c0751Hf3.R0() || c5319jk8.c(c0751Hf3)) {
                                            AbstractC9445z83.c(c0751Hf3);
                                        }
                                    }
                                }
                                j3 >>= 8;
                            }
                            i = 1;
                            if (i16 == 8) {
                            }
                        } else {
                            i = 1;
                        }
                        if (i15 != length3) {
                            i15 += i;
                        }
                    }
                }
                c5319jk6.b();
                c5319jk8.b();
                c8241uf0.b.a();
                if (!c5319jk3.g()) {
                    Cf3.d("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!c5319jk2.g()) {
                    Cf3.d("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (c5319jk6.g()) {
                    return ug2;
                }
                Cf3.d("Unprocessed FocusTarget nodes");
                throw null;
            case 4:
                b bVar = (b) obj;
                if (bVar.f.R0() == enumC0647Gf4) {
                    bVar.c.a();
                }
                return ug4;
            case 5:
                return C3937eb1.y((C3937eb1) obj);
            case 6:
                return C3937eb1.y((C3937eb1) obj);
            case 7:
                ((C0068Aq1) obj).f();
                return ug4;
            case 8:
                ((C0068Aq1) obj).f();
                return ug4;
            case 9:
                C7811t32 c7811t32 = (C7811t32) obj;
                c7811t32.b();
                c7811t32.i();
                return ug4;
            default:
                ((C7811t32) obj).k();
                return ug4;
        }
    }
}
