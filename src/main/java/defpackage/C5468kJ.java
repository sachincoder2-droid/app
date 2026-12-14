package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: kJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5468kJ {
    public static volatile String e;
    public static volatile int f;
    public final Context a;
    public final C2240Vn2 b;
    public final InterfaceC0555Fi0 c;
    public static final C7191qj1 d = new C7191qj1(23);
    public static final C3639dU g = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final List h = AbstractC6820pM.i(".png", ".jpg", ".jpeg", ".webp");
    public static final List i = AbstractC6820pM.i(".log", ".diff", ".patch", ".lock", ".sql", ".graphql", ".vue", ".svelte", ".astro", ".scss", ".sass", ".less", ".tsx", ".jsx", ".dart", ".swift");

    public C5468kJ(Context context, C2240Vn2 c2240Vn2, C6762p8 c6762p8) {
        this.a = context;
        this.b = c2240Vn2;
        this.c = c6762p8;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final Object a(C5468kJ c5468kJ, C3064bK c3064bK, String str, List list, C4410gM c4410gM, LJ lj, InterfaceC4174fU interfaceC4174fU) {
        C4398gJ c4398gJ;
        C3064bK c3064bK2;
        String str2;
        List list2;
        C4410gM c4410gM2;
        LJ lj2;
        List list3;
        C5468kJ c5468kJ2;
        C4410gM c4410gM3;
        C5468kJ c5468kJ3;
        C3064bK c3064bK3;
        String str3;
        List list4;
        C4410gM c4410gM4;
        LJ lj3;
        String strC;
        C5468kJ c5468kJ4 = c5468kJ;
        c5468kJ.getClass();
        if (interfaceC4174fU instanceof C4398gJ) {
            c4398gJ = (C4398gJ) interfaceC4174fU;
            int i2 = c4398gJ.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4398gJ.Z = i2 - Integer.MIN_VALUE;
            } else {
                c4398gJ = new C4398gJ(c5468kJ4, interfaceC4174fU);
            }
        } else {
            c4398gJ = new C4398gJ(c5468kJ4, interfaceC4174fU);
        }
        Object objN = c4398gJ.X;
        XU xu = XU.O;
        int i3 = c4398gJ.Z;
        if (i3 == 0) {
            Gg3.i(objN);
            if (!c5468kJ4.b.l()) {
                return new C3862eJ("Sub-agent brain set nahi hai - Settings > Sub-agents me ek provider daal do.");
            }
            C3302cC2 c3302cC2 = C3302cC2.a;
            if (C3302cC2.a()) {
                c3064bK2 = c3064bK;
                str2 = str;
                list2 = list;
                c4410gM2 = c4410gM;
            } else {
                try {
                    WM0 wm0V = WM0.w.v(c5468kJ4.a);
                    c4398gJ.R = c5468kJ4;
                    c3064bK2 = c3064bK;
                    try {
                        c4398gJ.S = c3064bK2;
                        str2 = str;
                        try {
                            c4398gJ.T = str2;
                            list2 = list;
                            try {
                                c4398gJ.U = list2;
                                c4410gM2 = c4410gM;
                                try {
                                    c4398gJ.V = c4410gM2;
                                    lj2 = lj;
                                    try {
                                        c4398gJ.W = lj2;
                                        c4398gJ.Z = 1;
                                        objN = wm0V.n(c4398gJ);
                                        if (objN == xu) {
                                            return xu;
                                        }
                                        list3 = list2;
                                        c5468kJ2 = c5468kJ4;
                                        c4410gM3 = c4410gM2;
                                        ((Boolean) objN).getClass();
                                        c4410gM4 = c4410gM3;
                                        c3064bK3 = c3064bK2;
                                        list4 = list3;
                                        str3 = str2;
                                        c5468kJ3 = c5468kJ2;
                                        lj3 = lj2;
                                        C3302cC2 c3302cC3 = C3302cC2.a;
                                        strC = C3302cC2.c("codeChatSystem", new C5911ly1[0]);
                                        if (strC == null) {
                                            return new C3862eJ("Coding chat abhi nahi chal sakti - iske instructions is phone pe nahi aaye. Thodi der baad phir bhejo.");
                                        }
                                        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                                        C4666hJ c4666hJ = new C4666hJ(c5468kJ3, c3064bK3, list4, str3, strC, c4410gM4, lj3, null);
                                        c4398gJ.R = null;
                                        c4398gJ.S = null;
                                        c4398gJ.T = null;
                                        c4398gJ.U = null;
                                        c4398gJ.V = null;
                                        c4398gJ.W = null;
                                        c4398gJ.Z = 2;
                                        objN = AbstractC5030if3.h(executorC8203uX, c4666hJ, c4398gJ);
                                        if (objN == xu) {
                                            return xu;
                                        }
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable unused2) {
                                    lj2 = lj;
                                }
                            } catch (Throwable unused3) {
                                c4410gM2 = c4410gM;
                            }
                        } catch (Throwable unused4) {
                            list2 = list;
                            c4410gM2 = c4410gM;
                            lj2 = lj;
                            c5468kJ3 = c5468kJ4;
                            c3064bK3 = c3064bK2;
                            str3 = str2;
                            list4 = list2;
                            c4410gM4 = c4410gM2;
                            lj3 = lj2;
                            C3302cC2 c3302cC4 = C3302cC2.a;
                            strC = C3302cC2.c("codeChatSystem", new C5911ly1[0]);
                            if (strC == null) {
                                return new C3862eJ("Coding chat abhi nahi chal sakti - iske instructions is phone pe nahi aaye. Thodi der baad phir bhejo.");
                            }
                            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                            C4666hJ c4666hJ2 = new C4666hJ(c5468kJ3, c3064bK3, list4, str3, strC, c4410gM4, lj3, null);
                            c4398gJ.R = null;
                            c4398gJ.S = null;
                            c4398gJ.T = null;
                            c4398gJ.U = null;
                            c4398gJ.V = null;
                            c4398gJ.W = null;
                            c4398gJ.Z = 2;
                            objN = AbstractC5030if3.h(executorC8203uX2, c4666hJ2, c4398gJ);
                            if (objN == xu) {
                                return xu;
                            }
                            return objN;
                        }
                    } catch (Throwable unused5) {
                        str2 = str;
                        list2 = list;
                        c4410gM2 = c4410gM;
                        lj2 = lj;
                        c5468kJ3 = c5468kJ4;
                        c3064bK3 = c3064bK2;
                        str3 = str2;
                        list4 = list2;
                        c4410gM4 = c4410gM2;
                        lj3 = lj2;
                        C3302cC2 c3302cC5 = C3302cC2.a;
                        strC = C3302cC2.c("codeChatSystem", new C5911ly1[0]);
                        if (strC == null) {
                            return new C3862eJ("Coding chat abhi nahi chal sakti - iske instructions is phone pe nahi aaye. Thodi der baad phir bhejo.");
                        }
                        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                        C4666hJ c4666hJ3 = new C4666hJ(c5468kJ3, c3064bK3, list4, str3, strC, c4410gM4, lj3, null);
                        c4398gJ.R = null;
                        c4398gJ.S = null;
                        c4398gJ.T = null;
                        c4398gJ.U = null;
                        c4398gJ.V = null;
                        c4398gJ.W = null;
                        c4398gJ.Z = 2;
                        objN = AbstractC5030if3.h(executorC8203uX3, c4666hJ3, c4398gJ);
                        if (objN == xu) {
                            return xu;
                        }
                        return objN;
                    }
                } catch (Throwable unused6) {
                    c3064bK2 = c3064bK;
                }
            }
            lj2 = lj;
            c5468kJ3 = c5468kJ4;
            c3064bK3 = c3064bK2;
            str3 = str2;
            list4 = list2;
            c4410gM4 = c4410gM2;
            lj3 = lj2;
            C3302cC2 c3302cC6 = C3302cC2.a;
            strC = C3302cC2.c("codeChatSystem", new C5911ly1[0]);
            if (strC == null) {
                return new C3862eJ("Coding chat abhi nahi chal sakti - iske instructions is phone pe nahi aaye. Thodi der baad phir bhejo.");
            }
            ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
            C4666hJ c4666hJ4 = new C4666hJ(c5468kJ3, c3064bK3, list4, str3, strC, c4410gM4, lj3, null);
            c4398gJ.R = null;
            c4398gJ.S = null;
            c4398gJ.T = null;
            c4398gJ.U = null;
            c4398gJ.V = null;
            c4398gJ.W = null;
            c4398gJ.Z = 2;
            objN = AbstractC5030if3.h(executorC8203uX4, c4666hJ4, c4398gJ);
            if (objN == xu) {
                return xu;
            }
        } else if (i3 == 1) {
            LJ lj4 = c4398gJ.W;
            C4410gM c4410gM5 = c4398gJ.V;
            list3 = c4398gJ.U;
            str2 = c4398gJ.T;
            C3064bK c3064bK4 = c4398gJ.S;
            c5468kJ2 = c4398gJ.R;
            try {
                Gg3.i(objN);
                lj2 = lj4;
                c4410gM3 = c4410gM5;
                c3064bK2 = c3064bK4;
                try {
                    ((Boolean) objN).getClass();
                    c4410gM4 = c4410gM3;
                    c3064bK3 = c3064bK2;
                    list4 = list3;
                    str3 = str2;
                    c5468kJ3 = c5468kJ2;
                } catch (Throwable unused7) {
                    list2 = list3;
                    C5468kJ c5468kJ5 = c5468kJ2;
                    c4410gM2 = c4410gM3;
                    c5468kJ4 = c5468kJ5;
                    c5468kJ3 = c5468kJ4;
                    c3064bK3 = c3064bK2;
                    str3 = str2;
                    list4 = list2;
                    c4410gM4 = c4410gM2;
                }
            } catch (Throwable unused8) {
                lj2 = lj4;
                c5468kJ4 = c5468kJ2;
                c4410gM2 = c4410gM5;
                c3064bK2 = c3064bK4;
                list2 = list3;
            }
            lj3 = lj2;
            C3302cC2 c3302cC7 = C3302cC2.a;
            strC = C3302cC2.c("codeChatSystem", new C5911ly1[0]);
            if (strC == null) {
                return new C3862eJ("Coding chat abhi nahi chal sakti - iske instructions is phone pe nahi aaye. Thodi der baad phir bhejo.");
            }
            ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
            C4666hJ c4666hJ5 = new C4666hJ(c5468kJ3, c3064bK3, list4, str3, strC, c4410gM4, lj3, null);
            c4398gJ.R = null;
            c4398gJ.S = null;
            c4398gJ.T = null;
            c4398gJ.U = null;
            c4398gJ.V = null;
            c4398gJ.W = null;
            c4398gJ.Z = 2;
            objN = AbstractC5030if3.h(executorC8203uX5, c4666hJ5, c4398gJ);
            if (objN == xu) {
                return xu;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objN);
        }
        return objN;
    }
}
