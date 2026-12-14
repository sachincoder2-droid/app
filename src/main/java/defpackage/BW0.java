package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class BW0 {
    public final WU a;
    public final C2240Vn2 b;
    public final C9644zu c;
    public final FT d;
    public final HW0 e;
    public final S12 f;
    public final C5991mF2 g;
    public final InterfaceC0763Hi0 h;
    public final InterfaceC0139Bi0 i;
    public final InterfaceC0139Bi0 j;
    public volatile C2020Tk2 k;
    public volatile String l;
    public volatile C4682hN m;
    public final AtomicReference n = new AtomicReference(EnumC6325nW0.Q);
    public volatile String o = "";

    public BW0(C3639dU c3639dU, C2240Vn2 c2240Vn2, C9644zu c9644zu, FT ft, HW0 hw0, S12 s12, C5991mF2 c5991mF2, T71 t71, C11 c11, C11 c12) {
        this.a = c3639dU;
        this.b = c2240Vn2;
        this.c = c9644zu;
        this.d = ft;
        this.e = hw0;
        this.f = s12;
        this.g = c5991mF2;
        this.h = t71;
        this.i = c11;
        this.j = c12;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:112:0x0215  */
    /* JADX WARN: Code duplicated, block: B:116:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x010d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
    public static final Object a(BW0 bw0, DW0 dw0, InterfaceC4174fU interfaceC4174fU) {
        C9540zW0 c9540zW0;
        DW0 dw1;
        C5625ku c5625ku;
        HW0 hw0;
        String strB;
        String strA;
        JW0 jw0;
        String string;
        int i;
        BW0 bw1;
        JW0 jw1;
        IW0 iw0;
        Object obj;
        IW0 iw1;
        String str;
        BW0 bw2 = bw0;
        bw0.getClass();
        if (interfaceC4174fU instanceof C9540zW0) {
            c9540zW0 = (C9540zW0) interfaceC4174fU;
            int i2 = c9540zW0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9540zW0.V = i2 - Integer.MIN_VALUE;
            } else {
                c9540zW0 = new C9540zW0(bw2, interfaceC4174fU);
            }
        } else {
            c9540zW0 = new C9540zW0(bw2, interfaceC4174fU);
        }
        Object objA = c9540zW0.T;
        XU xu = XU.O;
        switch (c9540zW0.V) {
            case 0:
                Gg3.i(objA);
                C9644zu c9644zu = bw2.c;
                c9540zW0.R = bw2;
                dw1 = dw0;
                c9540zW0.S = dw1;
                c9540zW0.V = 1;
                objA = c9644zu.a(c9540zW0);
                obj = xu;
                if (objA != xu) {
                    c5625ku = (C5625ku) objA;
                    hw0 = bw2.e;
                    strB = AbstractC0707Gu0.b(dw1.a);
                    strA = dw1.a();
                    synchronized (hw0) {
                        string = UUID.randomUUID().toString();
                        jw0 = new JW0(string, strB, strA, "running", Q50.O, "", System.currentTimeMillis(), null);
                        C2544Yl2 c2544Yl2 = hw0.d;
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, jw0);
                        AbstractC5030if3.f(hw0.b, null, 0, new GW0(hw0, null), 3);
                    }
                    bw2.l = string;
                    File file = AbstractC3806e6.a;
                    AbstractC7896tN0.l("==== MARKETING ", AbstractC0707Gu0.b(dw1.a), ": ", dw1.a());
                    i = dw1.a;
                    if (i != 0) {
                        throw null;
                    }
                    if (i != 9 || i == 10 || i == 11 || i == 12) {
                        c9540zW0.R = bw2;
                        c9540zW0.S = jw0;
                        c9540zW0.V = 2;
                        objA = bw2.p(dw1, c5625ku, string, c9540zW0);
                        obj = xu;
                        if (objA != xu) {
                            bw1 = bw2;
                            jw1 = jw0;
                            iw0 = (IW0) objA;
                            iw1 = iw0;
                            if (iw1.c) {
                                str = "partial";
                            } else if (iw1.b) {
                                str = "done";
                            } else {
                                str = "failed";
                            }
                            bw1.e.d(jw1.a, str, iw1.d);
                            bw1.l = null;
                            File file2 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                            obj = iw1;
                        }
                    } else {
                        if (i == 0) {
                            throw null;
                        }
                        if (i == 13 || i == 14) {
                            c9540zW0.R = bw2;
                            c9540zW0.S = jw0;
                            c9540zW0.V = 3;
                            objA = bw2.n(dw1, c5625ku, c9540zW0);
                            obj = xu;
                            if (objA != xu) {
                                bw1 = bw2;
                                jw1 = jw0;
                                iw0 = (IW0) objA;
                                iw1 = iw0;
                                if (iw1.c) {
                                    str = "partial";
                                } else if (iw1.b) {
                                    str = "done";
                                } else {
                                    str = "failed";
                                }
                                bw1.e.d(jw1.a, str, iw1.d);
                                bw1.l = null;
                                File file3 = AbstractC3806e6.a;
                                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                obj = iw1;
                            }
                        } else {
                            if (i == 0) {
                                throw null;
                            }
                            if (i == 1 || i == 15 || i == 16) {
                                c9540zW0.R = bw2;
                                c9540zW0.S = jw0;
                                c9540zW0.V = 4;
                                objA = bw2.o(dw1, c5625ku, c9540zW0);
                                obj = xu;
                                if (objA != xu) {
                                    bw1 = bw2;
                                    jw1 = jw0;
                                    iw0 = (IW0) objA;
                                    iw1 = iw0;
                                    if (iw1.c) {
                                        str = "partial";
                                    } else if (iw1.b) {
                                        str = "done";
                                    } else {
                                        str = "failed";
                                    }
                                    bw1.e.d(jw1.a, str, iw1.d);
                                    bw1.l = null;
                                    File file4 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                    obj = iw1;
                                }
                            } else if (i == 17) {
                                c9540zW0.R = bw2;
                                c9540zW0.S = jw0;
                                c9540zW0.V = 5;
                                objA = bw2.l(dw1, c5625ku, c9540zW0);
                                obj = xu;
                                if (objA != xu) {
                                    bw1 = bw2;
                                    jw1 = jw0;
                                    iw0 = (IW0) objA;
                                    iw1 = iw0;
                                    if (iw1.c) {
                                        str = "partial";
                                    } else if (iw1.b) {
                                        str = "done";
                                    } else {
                                        str = "failed";
                                    }
                                    bw1.e.d(jw1.a, str, iw1.d);
                                    bw1.l = null;
                                    File file5 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                    obj = iw1;
                                }
                            } else if (i == 18) {
                                c9540zW0.R = bw2;
                                c9540zW0.S = jw0;
                                c9540zW0.V = 6;
                                objA = bw2.k(dw1, c5625ku, c9540zW0);
                                obj = xu;
                                if (objA != xu) {
                                    bw1 = bw2;
                                    jw1 = jw0;
                                    iw0 = (IW0) objA;
                                    iw1 = iw0;
                                    if (iw1.c) {
                                        str = "partial";
                                    } else if (iw1.b) {
                                        str = "done";
                                    } else {
                                        str = "failed";
                                    }
                                    bw1.e.d(jw1.a, str, iw1.d);
                                    bw1.l = null;
                                    File file6 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                    obj = iw1;
                                }
                            } else if (i == 6) {
                                c9540zW0.R = bw2;
                                c9540zW0.S = jw0;
                                c9540zW0.V = 7;
                                objA = bw2.e(dw1, c5625ku, string, c9540zW0);
                                obj = xu;
                                if (objA != xu) {
                                    bw1 = bw2;
                                    jw1 = jw0;
                                    iw0 = (IW0) objA;
                                    iw1 = iw0;
                                    if (iw1.c) {
                                        str = "partial";
                                    } else if (iw1.b) {
                                        str = "done";
                                    } else {
                                        str = "failed";
                                    }
                                    bw1.e.d(jw1.a, str, iw1.d);
                                    bw1.l = null;
                                    File file7 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                    obj = iw1;
                                }
                            } else if (i == 7) {
                                c9540zW0.R = bw2;
                                c9540zW0.S = jw0;
                                c9540zW0.V = 8;
                                objA = bw2.g(dw1, c5625ku, c9540zW0);
                                obj = xu;
                                if (objA != xu) {
                                    bw1 = bw2;
                                    jw1 = jw0;
                                    iw0 = (IW0) objA;
                                    iw1 = iw0;
                                    if (iw1.c) {
                                        str = "partial";
                                    } else if (iw1.b) {
                                        str = "done";
                                    } else {
                                        str = "failed";
                                    }
                                    bw1.e.d(jw1.a, str, iw1.d);
                                    bw1.l = null;
                                    File file8 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                    obj = iw1;
                                }
                            } else {
                                c9540zW0.R = bw2;
                                c9540zW0.S = jw0;
                                c9540zW0.V = 9;
                                objA = bw2.m(dw1, c5625ku, c9540zW0);
                                obj = xu;
                                if (objA != xu) {
                                    bw1 = bw2;
                                    jw1 = jw0;
                                    iw0 = (IW0) objA;
                                    iw1 = iw0;
                                    if (iw1.c) {
                                        str = "partial";
                                    } else if (iw1.b) {
                                        str = "done";
                                    } else {
                                        str = "failed";
                                    }
                                    bw1.e.d(jw1.a, str, iw1.d);
                                    bw1.l = null;
                                    File file9 = AbstractC3806e6.a;
                                    AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                                    obj = iw1;
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                DW0 dw2 = (DW0) c9540zW0.S;
                BW0 bw3 = c9540zW0.R;
                Gg3.i(objA);
                dw1 = dw2;
                bw2 = bw3;
                c5625ku = (C5625ku) objA;
                hw0 = bw2.e;
                strB = AbstractC0707Gu0.b(dw1.a);
                strA = dw1.a();
                synchronized (hw0) {
                    string = UUID.randomUUID().toString();
                    jw0 = new JW0(string, strB, strA, "running", Q50.O, "", System.currentTimeMillis(), null);
                    C2544Yl2 c2544Yl3 = hw0.d;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, jw0);
                    AbstractC5030if3.f(hw0.b, null, 0, new GW0(hw0, null), 3);
                    bw2.l = string;
                    File file10 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("==== MARKETING ", AbstractC0707Gu0.b(dw1.a), ": ", dw1.a());
                    i = dw1.a;
                    if (i != 0) {
                        throw null;
                    }
                    if (i != 9) {
                        c9540zW0.R = bw2;
                        c9540zW0.S = jw0;
                        c9540zW0.V = 2;
                        objA = bw2.p(dw1, c5625ku, string, c9540zW0);
                        obj = xu;
                        if (objA != xu) {
                            bw1 = bw2;
                            jw1 = jw0;
                            iw0 = (IW0) objA;
                            iw1 = iw0;
                            if (iw1.c) {
                                str = "partial";
                            } else if (iw1.b) {
                                str = "done";
                            } else {
                                str = "failed";
                            }
                            bw1.e.d(jw1.a, str, iw1.d);
                            bw1.l = null;
                            File file11 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                            obj = iw1;
                        }
                    } else {
                        c9540zW0.R = bw2;
                        c9540zW0.S = jw0;
                        c9540zW0.V = 2;
                        objA = bw2.p(dw1, c5625ku, string, c9540zW0);
                        obj = xu;
                        if (objA != xu) {
                            bw1 = bw2;
                            jw1 = jw0;
                            iw0 = (IW0) objA;
                            iw1 = iw0;
                            if (iw1.c) {
                                str = "partial";
                            } else if (iw1.b) {
                                str = "done";
                            } else {
                                str = "failed";
                            }
                            bw1.e.d(jw1.a, str, iw1.d);
                            bw1.l = null;
                            File file12 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                            obj = iw1;
                        }
                    }
                    return obj;
                }
            case 2:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file13 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 3:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file14 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 4:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file15 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 5:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file16 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 6:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file17 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 7:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file18 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 8:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file19 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            case 9:
                jw1 = (JW0) c9540zW0.S;
                bw1 = c9540zW0.R;
                Gg3.i(objA);
                iw0 = (IW0) objA;
                iw1 = iw0;
                if (iw1.c) {
                    str = "partial";
                } else if (iw1.b) {
                    str = "done";
                } else {
                    str = "failed";
                }
                bw1.e.d(jw1.a, str, iw1.d);
                bw1.l = null;
                File file110 = AbstractC3806e6.a;
                AbstractC7896tN0.l("MARKETING FINISH ", str, ": ", AbstractC5868ln2.p0(160, iw1.d));
                obj = iw1;
                return obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object c(BW0 bw0, C4706hT c4706hT, C6580oT c6580oT, EnumC6848pT enumC6848pT, int i, boolean z, AbstractC4710hU abstractC4710hU, int i2) {
        return bw0.b(c4706hT, c6580oT, enumC6848pT, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z, abstractC4710hU);
    }

    public static IW0 h(DW0 dw0, String str) {
        return new IW0(dw0, false, false, str, "", Q50.O, false);
    }

    public static String i(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        int i = 0;
        while (true) {
            char c = ' ';
            if (i >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == ' ' || cCharAt == '-') {
                c = cCharAt;
            }
            arrayList.add(Character.valueOf(c));
            i++;
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC6552oM.Q(arrayList, "", null, null, null, 62), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strP0 = AbstractC5868ln2.p0(50, AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62));
        if (strP0.length() == 0) {
            strP0 = "workflow";
        }
        return "n8n - " + ((Object) strP0);
    }

    public static String q(XS xs) {
        StringBuilder sb = new StringBuilder();
        sb.append(xs.c.P + " ka draft ban gaya (" + xs.d.P + "), Content tab me save hai.\n");
        String str = xs.f;
        if (!AbstractC8011tn2.o(str)) {
            AbstractC2951au1.i("Hook: ", str, "\n", sb);
        }
        for (GY1 gy1 : AbstractC6552oM.l0(xs.l, 6)) {
            StringBuilder sbB = AbstractC2868ab2.b("Scene ", gy1.a, ": ");
            sbB.append(gy1.b);
            sb.append(sbB.toString());
            String str2 = gy1.d;
            if (!AbstractC8011tn2.o(str2)) {
                sb.append(" | VO: ".concat(str2));
            }
            sb.append('\n');
        }
        int i = 0;
        for (Object obj : xs.k) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C9568zc2 c9568zc2 = (C9568zc2) obj;
            String str3 = c9568zc2.a;
            String str4 = c9568zc2.b;
            StringBuilder sbK = AbstractC0094Ax.k("Slide ", i2, ": ", str3, AbstractC8011tn2.o(str4) ? "" : " - ".concat(str4));
            sbK.append("\n");
            sb.append(sbK.toString());
            i = i2;
        }
        String str5 = xs.g;
        if (!AbstractC8011tn2.o(str5)) {
            AbstractC2951au1.i("Caption: ", str5, "\n", sb);
        }
        String str6 = xs.j;
        if (!AbstractC8011tn2.o(str6)) {
            AbstractC2951au1.i("Brief (shuru ka hissa, poora Marketing screen pe hai): ", AbstractC5868ln2.p0(500, str6), "\n", sb);
        }
        String str7 = xs.i;
        if (!AbstractC8011tn2.o(str7)) {
            AbstractC2951au1.i("CTA: ", str7, "\n", sb);
        }
        if (!xs.h.isEmpty()) {
            AbstractC2951au1.i("Hashtags: ", AbstractC6552oM.Q(xs.h, " ", null, null, null, 62), "\n", sb);
        }
        sb.append("Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
        return AbstractC5868ln2.p0(1400, sb.toString());
    }

    public static XS r(C7116qT c7116qT, long j, long j2) {
        EnumC8723wT enumC8723wT = EnumC8723wT.R;
        return new XS(0L, j, c7116qT.a, c7116qT.b, c7116qT.e, c7116qT.f, c7116qT.g, c7116qT.h, c7116qT.i, c7116qT.j, c7116qT.k, c7116qT.l, c7116qT.c, enumC8723wT, j2, 0L, 0L, 0L, 0L, Q50.O);
    }

    public static String s(C0785Hn2 c0785Hn2) {
        String strP0;
        String str;
        String str2;
        if (c0785Hn2.d) {
            strP0 = AbstractC5868ln2.p0(120, c0785Hn2.c());
            str = "AI provider abhi busy hai (";
            str2 = ") - thodi der me dobara try karo.";
        } else {
            strP0 = AbstractC5868ln2.p0(120, c0785Hn2.c());
            str = "AI brain ne jawab nahi diya (";
            str2 = ") - Settings me sub-agent key check karo.";
        }
        return AbstractC6079mb1.e(str, strP0, str2);
    }

    /* JADX WARN: Code duplicated, block: B:405:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:? A[LOOP:1: B:69:0x0232->B:407:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0238  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f9 -> B:29:0x0105). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:405:0x0249
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.C4706hT r61, defpackage.C6580oT r62, defpackage.EnumC6848pT r63, int r64, boolean r65, defpackage.InterfaceC4174fU r66) {
        /*
            Method dump skipped, instruction units count: 2530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BW0.b(hT, oT, pT, int, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, InterfaceC4174fU interfaceC4174fU) {
        C6861pW0 c6861pW0;
        Object nu1;
        BW0 bw0;
        C4682hN c4682hN;
        if (interfaceC4174fU instanceof C6861pW0) {
            c6861pW0 = (C6861pW0) interfaceC4174fU;
            int i = c6861pW0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6861pW0.V = i - Integer.MIN_VALUE;
            } else {
                c6861pW0 = new C6861pW0(this, interfaceC4174fU);
            }
        } else {
            c6861pW0 = new C6861pW0(this, interfaceC4174fU);
        }
        Object objA = c6861pW0.T;
        XU xu = XU.O;
        int i2 = c6861pW0.V;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    c4682hN = c6861pW0.S;
                    bw0 = c6861pW0.R;
                    Gg3.i(objA);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objA);
                }
                nu1 = (IW0) objA;
                return (IW0) (nu1 instanceof NU1 ? null : nu1);
            }
            Gg3.i(objA);
            C4682hN c4682hN2 = this.m;
            if (c4682hN2 == null) {
                return null;
            }
            C7129qW0 c7129qW0 = new C7129qW0(c4682hN2, null);
            c6861pW0.R = this;
            c6861pW0.S = c4682hN2;
            c6861pW0.V = 1;
            Object objQ = AbstractC6885pb3.q(j, c7129qW0, c6861pW0);
            if (objQ == xu) {
                return xu;
            }
            bw0 = this;
            objA = objQ;
            c4682hN = c4682hN2;
            IW0 iw0 = (IW0) objA;
            if (iw0 != null) {
                return iw0;
            }
            AtomicReference atomicReference = bw0.n;
            EnumC6325nW0 enumC6325nW0 = EnumC6325nW0.O;
            EnumC6325nW0 enumC6325nW1 = EnumC6325nW0.Q;
            while (!atomicReference.compareAndSet(enumC6325nW0, enumC6325nW1)) {
                if (atomicReference.get() != enumC6325nW0) {
                    c6861pW0.R = null;
                    c6861pW0.S = null;
                    c6861pW0.V = 2;
                    objA = c4682hN.A(c6861pW0);
                    if (objA == xu) {
                        return xu;
                    }
                    nu1 = (IW0) objA;
                    return (IW0) (nu1 instanceof NU1 ? null : nu1);
                }
            }
            return null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0367  */
    /* JADX WARN: Code duplicated, block: B:103:0x0380  */
    /* JADX WARN: Code duplicated, block: B:106:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:112:0x0405 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x0406  */
    /* JADX WARN: Code duplicated, block: B:118:0x0450  */
    /* JADX WARN: Code duplicated, block: B:120:0x0456  */
    /* JADX WARN: Code duplicated, block: B:121:0x0459  */
    /* JADX WARN: Code duplicated, block: B:124:0x045f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0489  */
    /* JADX WARN: Code duplicated, block: B:132:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:133:0x04be  */
    /* JADX WARN: Code duplicated, block: B:137:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:139:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x0533  */
    /* JADX WARN: Code duplicated, block: B:147:0x0577  */
    /* JADX WARN: Code duplicated, block: B:152:0x0592  */
    /* JADX WARN: Code duplicated, block: B:155:0x05a1 A[LOOP:4: B:153:0x059b->B:155:0x05a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:159:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:161:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:163:0x0616  */
    /* JADX WARN: Code duplicated, block: B:165:0x0620  */
    /* JADX WARN: Code duplicated, block: B:166:0x0623  */
    /* JADX WARN: Code duplicated, block: B:171:0x0651 A[LOOP:5: B:169:0x064b->B:171:0x0651, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0565 A[EDGE_INSN: B:180:0x0565->B:144:0x0565 BREAK  A[LOOP:2: B:135:0x04c5->B:143:0x0542], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0542 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0586 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0571 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x029c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x02e7 A[EDGE_INSN: B:197:0x02e7->B:77:0x02e7 BREAK  A[LOOP:9: B:63:0x02ae->B:76:0x02e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0137  */
    /* JADX WARN: Code duplicated, block: B:29:0x0182 A[LOOP:0: B:27:0x017c->B:29:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0196  */
    /* JADX WARN: Code duplicated, block: B:34:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:36:0x01e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x0200  */
    /* JADX WARN: Code duplicated, block: B:42:0x0208  */
    /* JADX WARN: Code duplicated, block: B:43:0x020b  */
    /* JADX WARN: Code duplicated, block: B:45:0x020f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0232 A[LOOP:6: B:46:0x022c->B:48:0x0232, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0264 A[LOOP:7: B:50:0x0262->B:51:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0276  */
    /* JADX WARN: Code duplicated, block: B:57:0x028e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x02db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:82:0x0303  */
    /* JADX WARN: Code duplicated, block: B:84:0x0311  */
    /* JADX WARN: Code duplicated, block: B:85:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x031f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0322  */
    /* JADX WARN: Code duplicated, block: B:90:0x032f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0332  */
    /* JADX WARN: Code duplicated, block: B:94:0x0335  */
    /* JADX WARN: Code duplicated, block: B:96:0x0338  */
    /* JADX WARN: Code duplicated, block: B:97:0x0343  */
    /* JADX WARN: Code duplicated, block: B:98:0x034f  */
    /* JADX WARN: Code duplicated, block: B:99:0x035b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0406 -> B:114:0x0411). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.DW0 r48, defpackage.C5625ku r49, java.lang.String r50, defpackage.InterfaceC4174fU r51) {
        /*
            Method dump skipped, instruction units count: 1650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BW0.e(DW0, ku, java.lang.String, fU):java.lang.Object");
    }

    public final synchronized void f() {
        try {
            C2020Tk2 c2020Tk2 = this.k;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.k = null;
            String str = this.l;
            if (str != null) {
                this.e.d(str, "cancelled", "User ne cancel kiya.");
            }
            this.l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:58:0x0182  */
    /* JADX WARN: Code duplicated, block: B:60:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0163, please report this as an issue */
    public final Object g(DW0 dw0, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C7664sW0 c7664sW0;
        C5625ku c5625ku2;
        BW0 bw0;
        DW0 dw1;
        XS xs;
        C7383rT c7383rT;
        C7116qT c7116qT;
        String str;
        String str2;
        EnumC8723wT enumC8723wT;
        EnumC8723wT enumC8723wT2;
        XS xsA;
        FT ft;
        XS xs2;
        DW0 dw2;
        BW0 bw1;
        String str3;
        DW0 dw3 = dw0;
        if (interfaceC4174fU instanceof C7664sW0) {
            c7664sW0 = (C7664sW0) interfaceC4174fU;
            int i = c7664sW0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7664sW0.W = i - Integer.MIN_VALUE;
            } else {
                c7664sW0 = new C7664sW0(this, interfaceC4174fU);
            }
        } else {
            c7664sW0 = new C7664sW0(this, interfaceC4174fU);
        }
        Object objH = c7664sW0.U;
        XU xu = XU.O;
        int i2 = c7664sW0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                C5625ku c5625ku3 = (C5625ku) c7664sW0.T;
                DW0 dw4 = c7664sW0.S;
                BW0 bw2 = c7664sW0.R;
                Gg3.i(objH);
                bw0 = bw2;
                c5625ku2 = c5625ku3;
                dw3 = dw4;
            } else if (i2 == 2) {
                xs = (XS) c7664sW0.T;
                dw1 = c7664sW0.S;
                BW0 bw3 = c7664sW0.R;
                Gg3.i(objH);
                bw0 = bw3;
                c7383rT = (C7383rT) objH;
                if (c7383rT == null) {
                    str3 = bw0.o;
                    if (AbstractC8011tn2.o(str3)) {
                        str3 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
                    }
                    return h(dw1, str3);
                }
                c7116qT = (C7116qT) AbstractC6552oM.I(c7383rT.c);
                str = xs.e;
                if (AbstractC8011tn2.o(str)) {
                    str = c7116qT.e;
                }
                String str4 = str;
                str2 = c7116qT.f;
                if (AbstractC8011tn2.o(str2)) {
                    str2 = xs.f;
                }
                String str5 = str2;
                String str6 = c7116qT.g;
                List list = c7116qT.h;
                String str7 = c7116qT.i;
                String str8 = c7116qT.j;
                List list2 = c7116qT.k;
                List list3 = c7116qT.l;
                C0675Gm0 c0675Gm0 = EnumC8723wT.Q;
                enumC8723wT = xs.n;
                c0675Gm0.getClass();
                if (enumC8723wT != EnumC8723wT.T || enumC8723wT == EnumC8723wT.U) {
                    enumC8723wT2 = EnumC8723wT.S;
                } else {
                    enumC8723wT2 = enumC8723wT;
                }
                xsA = XS.a(xs, 0L, str4, str5, str6, list, str7, str8, list2, list3, enumC8723wT2, 0L, 0L, System.currentTimeMillis(), 0L, 0L, null, 970767);
                if (!xsA.c()) {
                    String str9 = "Model ne " + xs.c.P + " ka poora content nahi diya - dobara try karo.";
                    bw0.getClass();
                    return h(dw1, str9);
                }
                ft = bw0.d;
                c7664sW0.R = bw0;
                c7664sW0.S = dw1;
                c7664sW0.T = xsA;
                c7664sW0.W = 3;
                if (ft.h(xsA, c7664sW0) == xu) {
                    return xu;
                }
                xs2 = xsA;
                dw2 = dw1;
                bw1 = bw0;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xs2 = (XS) c7664sW0.T;
                DW0 dw5 = c7664sW0.S;
                bw1 = c7664sW0.R;
                Gg3.i(objH);
                dw2 = dw5;
            }
            bw1.getClass();
            return new IW0(dw2, true, false, q(xs2), AbstractC7188qi3.d(xs2.b(), Collections.singletonList(xs2)), Collections.singletonList(new Long(xs2.a)), false);
        }
        Gg3.i(objH);
        FT ft2 = this.d;
        long j = dw3.i;
        c7664sW0.R = this;
        c7664sW0.S = dw3;
        c5625ku2 = c5625ku;
        c7664sW0.T = c5625ku2;
        c7664sW0.W = 1;
        ft2.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new DT(ft2, j, null), c7664sW0);
        if (objH == xu) {
            return xu;
        }
        bw0 = this;
        XS xs3 = (XS) objH;
        if (xs3 == null) {
            bw0.getClass();
            return h(dw3, "Wo item ab list me nahi hai.");
        }
        PU1.g("\"", AbstractC5868ln2.p0(40, xs3.b()), "\" ka content likh rahi hoon…", bw0.i);
        C4706hT c4706hTB = C8770wd3.B(dw3, c5625ku2, xs3);
        if (c4706hTB == null) {
            return h(dw3, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
        }
        C6580oT c6580oT = new C6580oT(xs3.c, xs3.d, xs3.m);
        EnumC6848pT enumC6848pT = EnumC6848pT.O;
        c7664sW0.R = bw0;
        c7664sW0.S = dw3;
        c7664sW0.T = xs3;
        c7664sW0.W = 2;
        Object objC = c(bw0, c4706hTB, c6580oT, enumC6848pT, 0, false, c7664sW0, 24);
        if (objC == xu) {
            return xu;
        }
        dw1 = dw3;
        xs = xs3;
        objH = objC;
        c7383rT = (C7383rT) objH;
        if (c7383rT == null) {
            str3 = bw0.o;
            if (AbstractC8011tn2.o(str3)) {
                str3 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
            }
            return h(dw1, str3);
        }
        c7116qT = (C7116qT) AbstractC6552oM.I(c7383rT.c);
        str = xs.e;
        if (AbstractC8011tn2.o(str)) {
            str = c7116qT.e;
        }
        String str10 = str;
        str2 = c7116qT.f;
        if (AbstractC8011tn2.o(str2)) {
            str2 = xs.f;
        }
        String str11 = str2;
        String str12 = c7116qT.g;
        List list4 = c7116qT.h;
        String str13 = c7116qT.i;
        String str14 = c7116qT.j;
        List list5 = c7116qT.k;
        List list6 = c7116qT.l;
        C0675Gm0 c0675Gm1 = EnumC8723wT.Q;
        enumC8723wT = xs.n;
        c0675Gm1.getClass();
        if (enumC8723wT != EnumC8723wT.T) {
            enumC8723wT2 = EnumC8723wT.S;
        } else {
            enumC8723wT2 = EnumC8723wT.S;
        }
        xsA = XS.a(xs, 0L, str10, str11, str12, list4, str13, str14, list5, list6, enumC8723wT2, 0L, 0L, System.currentTimeMillis(), 0L, 0L, null, 970767);
        if (!xsA.c()) {
            String str15 = "Model ne " + xs.c.P + " ka poora content nahi diya - dobara try karo.";
            bw0.getClass();
            return h(dw1, str15);
        }
        ft = bw0.d;
        c7664sW0.R = bw0;
        c7664sW0.S = dw1;
        c7664sW0.T = xsA;
        c7664sW0.W = 3;
        if (ft.h(xsA, c7664sW0) == xu) {
            return xu;
        }
        xs2 = xsA;
        dw2 = dw1;
        bw1 = bw0;
        bw1.getClass();
        return new IW0(dw2, true, false, q(xs2), AbstractC7188qi3.d(xs2.b(), Collections.singletonList(xs2)), Collections.singletonList(new Long(xs2.a)), false);
    }

    public final boolean j() {
        C2020Tk2 c2020Tk2 = this.k;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[LOOP:0: B:26:0x008a->B:28:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object k(DW0 dw0, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C7932tW0 c7932tW0;
        String str;
        DW0 dw1;
        String str2;
        C0785Hn2 c0785Hn2;
        Object objR;
        String str3;
        ArrayList arrayList;
        Iterator it;
        Q50 q50;
        String str4;
        DW0 dw2 = dw0;
        if (interfaceC4174fU instanceof C7932tW0) {
            c7932tW0 = (C7932tW0) interfaceC4174fU;
            int i = c7932tW0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7932tW0.V = i - Integer.MIN_VALUE;
            } else {
                c7932tW0 = new C7932tW0(this, interfaceC4174fU);
            }
        } else {
            c7932tW0 = new C7932tW0(this, interfaceC4174fU);
        }
        Object obj = c7932tW0.T;
        XU xu = XU.O;
        int i2 = c7932tW0.V;
        if (i2 == 0) {
            Gg3.i(obj);
            this.i.k("Numbers padh rahi hoon…");
            str = dw2.h;
            C4706hT c4706hTB = C8770wd3.B(dw2, c5625ku, null);
            if (c4706hTB != null) {
                c7932tW0.R = dw2;
                c7932tW0.S = str;
                c7932tW0.V = 1;
                objR = C2240Vn2.r(this.b, c4706hTB.a, c4706hTB.b, c7932tW0);
                if (objR == xu) {
                    return xu;
                }
            } else {
                dw1 = dw2;
                str2 = str;
                c0785Hn2 = null;
            }
            str3 = c0785Hn2 != null ? c0785Hn2.a : null;
            if (str3 == null) {
                str3 = "";
            }
            List listS = AbstractC5868ln2.S(str3);
            arrayList = new ArrayList(AbstractC7088qM.r(listS, 10));
            it = listS.iterator();
            while (it.hasNext()) {
                AbstractC0094Ax.w((String) it.next(), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                str4 = (String) obj2;
                if (str4.length() <= 0 && !AbstractC8011tn2.u(str4, "#", false) && !AbstractC8011tn2.u(str4, "```", false)) {
                    arrayList2.add(obj2);
                }
            }
            List listL0 = AbstractC6552oM.l0(arrayList2, 14);
            q50 = Q50.O;
            if (c0785Hn2 == null && c0785Hn2.a() && !listL0.isEmpty()) {
                return new IW0(dw1, true, false, "Marketing numbers board pe hain. Numbers tumhare bataye hue data se hain (source aur dates ke saath); neeche 'AI reading' sirf andaaza hai ki kya badla aur kya check karna chahiye.", AbstractC7055qD2.k(AbstractC5868ln2.u0(str2).toString(), "\n---\n## AI reading (suggestion - measured nahi)\n", AbstractC6552oM.Q(listL0, "\n", null, null, C3640dU0.e0, 30), "\n"), q50, false);
            }
            return new IW0(dw1, true, true, "Numbers board pe hain (tumhare bataye hue data se). AI ka analysis nahi ban paaya - sirf measured numbers dikha rahi hoon.", str2, q50, false);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str5 = c7932tW0.S;
        DW0 dw3 = c7932tW0.R;
        Gg3.i(obj);
        str = str5;
        dw2 = dw3;
        objR = obj;
        c0785Hn2 = (C0785Hn2) objR;
        dw1 = dw2;
        str2 = str;
        if (c0785Hn2 != null) {
        }
        if (str3 == null) {
            str3 = "";
        }
        List listS2 = AbstractC5868ln2.S(str3);
        arrayList = new ArrayList(AbstractC7088qM.r(listS2, 10));
        it = listS2.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        while (r2.hasNext()) {
            str4 = (String) obj2;
            if (str4.length() <= 0) {
            }
        }
        List listL1 = AbstractC6552oM.l0(arrayList3, 14);
        q50 = Q50.O;
        if (c0785Hn2 == null) {
        }
        return new IW0(dw1, true, true, "Numbers board pe hain (tumhare bataye hue data se). AI ka analysis nahi ban paaya - sirf measured numbers dikha rahi hoon.", str2, q50, false);
    }

    /* JADX WARN: Code duplicated, block: B:244:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0172  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x0234  */
    /* JADX WARN: Code duplicated, block: B:90:0x0240  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ba -> B:26:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object l(defpackage.DW0 r38, defpackage.C5625ku r39, defpackage.InterfaceC4174fU r40) {
        /*
            Method dump skipped, instruction units count: 1658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BW0.l(DW0, ku, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c3 A[LOOP:0: B:80:0x01bd->B:82:0x01c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object m(DW0 dw0, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C8468vW0 c8468vW0;
        YS ys;
        BW0 bw0;
        DW0 dw1;
        C5625ku c5625ku2;
        C7383rT c7383rT;
        List list;
        String strQ;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        List list2;
        String strG;
        if (interfaceC4174fU instanceof C8468vW0) {
            c8468vW0 = (C8468vW0) interfaceC4174fU;
            int i = c8468vW0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8468vW0.W = i - Integer.MIN_VALUE;
            } else {
                c8468vW0 = new C8468vW0(this, interfaceC4174fU);
            }
        } else {
            c8468vW0 = new C8468vW0(this, interfaceC4174fU);
        }
        C8468vW0 c8468vW1 = c8468vW0;
        Object objC = c8468vW1.U;
        XU xu = XU.O;
        int i2 = c8468vW1.W;
        int i3 = 5;
        if (i2 != 0) {
            if (i2 == 1) {
                c5625ku2 = (C5625ku) c8468vW1.T;
                dw1 = c8468vW1.S;
                bw0 = c8468vW1.R;
                Gg3.i(objC);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7383rT = (C7383rT) c8468vW1.T;
                dw1 = c8468vW1.S;
                bw0 = c8468vW1.R;
                Gg3.i(objC);
                i3 = 5;
            }
            list = (List) objC;
            String strD = AbstractC7188qi3.d(dw1.a(), list);
            if (dw1.a == i3) {
                String strQ2 = AbstractC6552oM.Q(AbstractC3137bb3.o(new C4586h10(list, 1)).entrySet(), ", ", null, null, C3640dU0.f0, 30);
                list2 = c7383rT.d;
                bw0.getClass();
                if (list2.isEmpty()) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" ", list2.size(), " items adhoore the, wo chhod diye.");
                }
                strQ = AbstractC6079mb1.f("Repurpose ho gaya: ", strQ2, " bane, sab Content tab me Draft me hain.", strG, " Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
            } else {
                XS xs = (XS) AbstractC6552oM.I(list);
                bw0.getClass();
                strQ = q(xs);
            }
            String str = strQ;
            if ((!c7383rT.d.isEmpty()) || dw1.a != i3) {
                z = false;
            } else {
                z = true;
            }
            arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Long(((XS) it.next()).a));
            }
            return new IW0(dw1, true, z, str, strD, arrayList, false);
        }
        Gg3.i(objC);
        this.i.k(AbstractC0707Gu0.e(dw0.a).concat(" likh rahi hoon…"));
        int iC = AbstractC0094Ax.C(dw0.a);
        if (iC == 1) {
            ys = dw0.d;
        } else if (iC == 2) {
            ys = YS.S;
        } else if (iC != 3) {
            ys = iC != 7 ? null : YS.V;
        } else {
            ys = YS.T;
        }
        C6580oT c6580oT = new C6580oT(ys, dw0.c, dw0.e);
        C4706hT c4706hTB = C8770wd3.B(dw0, c5625ku, null);
        if (c4706hTB == null) {
            return h(dw0, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
        }
        EnumC6848pT enumC6848pT = EnumC6848pT.O;
        boolean z2 = dw0.a == 5;
        c8468vW1.R = this;
        c8468vW1.S = dw0;
        c8468vW1.T = c5625ku;
        c8468vW1.W = 1;
        objC = c(this, c4706hTB, c6580oT, enumC6848pT, 0, z2, c8468vW1, 8);
        if (objC == xu) {
            return xu;
        }
        bw0 = this;
        dw1 = dw0;
        c5625ku2 = c5625ku;
        C7383rT c7383rT2 = (C7383rT) objC;
        if (c7383rT2 == null) {
            String str2 = bw0.o;
            if (AbstractC8011tn2.o(str2)) {
                str2 = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
            }
            return h(dw1, str2);
        }
        List listL0 = dw1.a == i3 ? c7383rT2.c : AbstractC6552oM.l0(c7383rT2.c, 1);
        FT ft = bw0.d;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it2 = listL0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(r((C7116qT) it2.next(), c5625ku2 != null ? c5625ku2.a : 0L, 0L));
        }
        c8468vW1.R = bw0;
        c8468vW1.S = dw1;
        c8468vW1.T = c7383rT2;
        c8468vW1.W = 2;
        ft.getClass();
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8991xT(arrayList2, ft, null), c8468vW1);
        if (objH == xu) {
            return xu;
        }
        c7383rT = c7383rT2;
        objC = objH;
        list = (List) objC;
        String strD2 = AbstractC7188qi3.d(dw1.a(), list);
        if (dw1.a == i3) {
            String strQ3 = AbstractC6552oM.Q(AbstractC3137bb3.o(new C4586h10(list, 1)).entrySet(), ", ", null, null, C3640dU0.f0, 30);
            list2 = c7383rT.d;
            bw0.getClass();
            if (list2.isEmpty()) {
                strG = "";
            } else {
                strG = AbstractC1329Mu.g(" ", list2.size(), " items adhoore the, wo chhod diye.");
            }
            strQ = AbstractC6079mb1.f("Repurpose ho gaya: ", strQ3, " bane, sab Content tab me Draft me hain.", strG, " Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
        } else {
            XS xs2 = (XS) AbstractC6552oM.I(list);
            bw0.getClass();
            strQ = q(xs2);
        }
        String str3 = strQ;
        if (!c7383rT.d.isEmpty()) {
            z = false;
        } else {
            z = false;
        }
        arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Long(((XS) it.next()).a));
        }
        return new IW0(dw1, true, z, str3, strD2, arrayList, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object n(DW0 dw0, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C8736wW0 c8736wW0;
        BW0 bw0;
        String strS;
        DW0 dw1 = dw0;
        if (interfaceC4174fU instanceof C8736wW0) {
            c8736wW0 = (C8736wW0) interfaceC4174fU;
            int i = c8736wW0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8736wW0.V = i - Integer.MIN_VALUE;
            } else {
                c8736wW0 = new C8736wW0(this, interfaceC4174fU);
            }
        } else {
            c8736wW0 = new C8736wW0(this, interfaceC4174fU);
        }
        Object objR = c8736wW0.T;
        XU xu = XU.O;
        int i2 = c8736wW0.V;
        if (i2 == 0) {
            Gg3.i(objR);
            this.i.k(dw1.a == 13 ? "Review ka jawab likh rahi hoon…" : "Reviews padh rahi hoon…");
            C4706hT c4706hTB = C8770wd3.B(dw1, c5625ku, null);
            if (c4706hTB == null) {
                return h(dw1, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
            }
            c8736wW0.R = this;
            c8736wW0.S = dw1;
            c8736wW0.V = 1;
            objR = C2240Vn2.r(this.b, c4706hTB.a, c4706hTB.b, c8736wW0);
            if (objR == xu) {
                return xu;
            }
            bw0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dw1 = c8736wW0.S;
            bw0 = c8736wW0.R;
            Gg3.i(objR);
        }
        DW0 dw2 = dw1;
        C0785Hn2 c0785Hn2 = (C0785Hn2) objR;
        String str = c0785Hn2.a;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() < 20) {
            if (c0785Hn2.a()) {
                strS = "Model ka jawab sahi format me nahi aaya - dobara try karo.";
            } else {
                bw0.getClass();
                strS = s(c0785Hn2);
            }
            bw0.getClass();
            return h(dw2, strS);
        }
        int i3 = dw2.a;
        Q50 q50 = Q50.O;
        if (i3 != 13) {
            String str2 = (String) AbstractC6552oM.K(AbstractC5868ln2.S(string));
            if (str2 == null || !AbstractC8011tn2.u(str2, "# ", false)) {
                string = "# Review themes\n".concat(string);
            }
            return new IW0(dw2, true, false, "Reviews ka saar board pe hai. Ye sirf unhi reviews se bana hai jo diye gaye the - AI summary hai, measured data nahi.", AbstractC3708dj.j(string, "\n---\n## Note\n- Sirf diye gaye reviews ka AI summary - counts model ne gine hain, khud ek baar mila lo.\n"), q50, false);
        }
        String str3 = dw2.o;
        if (AbstractC8011tn2.o(str3)) {
            str3 = "neutral";
        }
        return new IW0(dw2, true, false, "Review ka reply draft (" + ((Object) str3) + "):\n" + AbstractC5868ln2.p0(900, string) + "\nYe draft hai - padh ke suna do, aur post user khud karega (Google/platform pe main post nahi kar sakti).", "", q50, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object o(DW0 dw0, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C9004xW0 c9004xW0;
        BW0 bw0;
        int i;
        String str;
        String strS;
        DW0 dw1 = dw0;
        if (interfaceC4174fU instanceof C9004xW0) {
            c9004xW0 = (C9004xW0) interfaceC4174fU;
            int i2 = c9004xW0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9004xW0.V = i2 - Integer.MIN_VALUE;
            } else {
                c9004xW0 = new C9004xW0(this, interfaceC4174fU);
            }
        } else {
            c9004xW0 = new C9004xW0(this, interfaceC4174fU);
        }
        Object objR = c9004xW0.T;
        XU xu = XU.O;
        int i3 = c9004xW0.V;
        if (i3 == 0) {
            Gg3.i(objR);
            this.i.k(AbstractC0707Gu0.e(dw1.a).concat(" bana rahi hoon…"));
            C4706hT c4706hTB = C8770wd3.B(dw1, c5625ku, null);
            if (c4706hTB == null) {
                return h(dw1, "Marketing ke instructions is phone pe nahi aaye - internet on karke thodi der baad dobara try karo.");
            }
            c9004xW0.R = this;
            c9004xW0.S = dw1;
            c9004xW0.V = 1;
            objR = C2240Vn2.r(this.b, c4706hTB.a, c4706hTB.b, c9004xW0);
            if (objR == xu) {
                return xu;
            }
            bw0 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dw1 = c9004xW0.S;
            bw0 = c9004xW0.R;
            Gg3.i(objR);
        }
        DW0 dw2 = dw1;
        C0785Hn2 c0785Hn2 = (C0785Hn2) objR;
        String str2 = c0785Hn2.a;
        String string = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        List listS = AbstractC5868ln2.S(string);
        if (listS.isEmpty()) {
            i = 0;
        } else {
            Iterator it = listS.iterator();
            i = 0;
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(AbstractC5868ln2.w0((String) it.next()).toString(), "- ", false) && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        if (i < 6) {
            if (c0785Hn2.a()) {
                strS = "Model ne plan ka format nahi diya - dobara try karo.";
            } else {
                bw0.getClass();
                strS = s(c0785Hn2);
            }
            bw0.getClass();
            return h(dw2, strS);
        }
        String str3 = (String) AbstractC6552oM.K(AbstractC5868ln2.S(string));
        if (!(str3 != null && AbstractC8011tn2.u(str3, "# ", false))) {
            string = AbstractC1258Mc0.j("# ", dw2.a(), "\n", string);
        }
        if (!AbstractC5868ln2.x(string, "Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.", false)) {
            string = string.concat("\n---\n## Note\n- Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.\n");
        }
        String str4 = string;
        int iC = AbstractC0094Ax.C(dw2.a);
        if (iC != 14) {
            str = iC != 15 ? "Isme jo numbers hain wo andaaze hain, measured data nahi." : "Ye page ka brief hai. Bolo to isi se website bana du (create_website) - testimonials aur numbers tumse lene honge, maine koi banaya nahi.";
        } else {
            str = "Isme jo CPL ya lead numbers hain wo andaaze hain. Ads main nahi banati, badalti ya pay karti - wo tum Ads Manager me karoge.";
        }
        return new IW0(dw2, true, false, AbstractC1258Mc0.k(AbstractC0707Gu0.e(dw2.a), " ban gaya: \"", AbstractC5868ln2.p0(60, dw2.b), "\". Board pe hai aur Documents me PDF save hai. ", str), str4, Q50.O, false);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(DW0 dw0, C5625ku c5625ku, String str, InterfaceC4174fU interfaceC4174fU) {
        C9272yW0 c9272yW0;
        BW0 bw0;
        C4447gV0 c4447gV0;
        List list;
        C5991mF2 c5991mF2;
        long j;
        DW0 dw1;
        C4447gV0 c4447gV1;
        if (interfaceC4174fU instanceof C9272yW0) {
            c9272yW0 = (C9272yW0) interfaceC4174fU;
            int i = c9272yW0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9272yW0.W = i - Integer.MIN_VALUE;
            } else {
                c9272yW0 = new C9272yW0(this, interfaceC4174fU);
            }
        } else {
            c9272yW0 = new C9272yW0(this, interfaceC4174fU);
        }
        Object objE = c9272yW0.U;
        XU xu = XU.O;
        int i2 = c9272yW0.W;
        if (i2 == 0) {
            Gg3.i(objE);
            C8732wV0 c8732wV0 = new C8732wV0(this.b, this.f, new C1562Pa0(16, this, str));
            int iC = AbstractC0094Ax.C(dw0.a);
            String str2 = dw0.b;
            switch (iC) {
                case 8:
                    c9272yW0.R = dw0;
                    c9272yW0.W = 1;
                    objE = c8732wV0.e(str2, c5625ku, c9272yW0);
                    if (objE == xu) {
                        return xu;
                    }
                    c4447gV0 = (C4447gV0) objE;
                    break;
                case 9:
                    String str3 = dw0.l;
                    if (AbstractC8011tn2.o(str3)) {
                        String str4 = c5625ku != null ? c5625ku.d : null;
                        str3 = str4 == null ? "" : str4;
                    }
                    c9272yW0.R = dw0;
                    c9272yW0.W = 2;
                    objE = c8732wV0.c(str2, str3, c5625ku, c9272yW0);
                    if (objE == xu) {
                        return xu;
                    }
                    c4447gV0 = (C4447gV0) objE;
                    break;
                case 10:
                    c9272yW0.R = dw0;
                    c9272yW0.W = 3;
                    objE = c8732wV0.a(dw0.m, c5625ku, c9272yW0);
                    if (objE == xu) {
                        return xu;
                    }
                    c4447gV0 = (C4447gV0) objE;
                    break;
                default:
                    if (c5625ku == null) {
                        return h(dw0, "Trends ke liye pehle business profile chahiye.");
                    }
                    c9272yW0.R = this;
                    c9272yW0.S = dw0;
                    c9272yW0.T = c5625ku;
                    c9272yW0.W = 4;
                    objE = c8732wV0.g(c5625ku, c9272yW0);
                    if (objE == xu) {
                        return xu;
                    }
                    bw0 = this;
                    C5911ly1 c5911ly1 = (C5911ly1) objE;
                    c4447gV0 = (C4447gV0) c5911ly1.O;
                    list = (List) c5911ly1.P;
                    if (c4447gV0.a) {
                        c5991mF2 = bw0.g;
                        j = c5625ku.a;
                        c9272yW0.R = dw0;
                        c9272yW0.S = c4447gV0;
                        c9272yW0.T = null;
                        c9272yW0.W = 5;
                        c5991mF2.getClass();
                        if (AbstractC5030if3.h(AbstractC5651l00.b, new C4653hF2(list, c5991mF2, j, null), c9272yW0) == xu) {
                            return xu;
                        }
                        dw1 = dw0;
                        c4447gV1 = c4447gV0;
                        c4447gV0 = c4447gV1;
                        dw0 = dw1;
                    }
                    break;
            }
        } else if (i2 == 1) {
            dw0 = (DW0) c9272yW0.R;
            Gg3.i(objE);
            c4447gV0 = (C4447gV0) objE;
        } else if (i2 == 2) {
            dw0 = (DW0) c9272yW0.R;
            Gg3.i(objE);
            c4447gV0 = (C4447gV0) objE;
        } else if (i2 != 3) {
            if (i2 == 4) {
                c5625ku = c9272yW0.T;
                dw0 = (DW0) c9272yW0.S;
                bw0 = (BW0) c9272yW0.R;
                Gg3.i(objE);
                C5911ly1 c5911ly2 = (C5911ly1) objE;
                c4447gV0 = (C4447gV0) c5911ly2.O;
                list = (List) c5911ly2.P;
                if (c4447gV0.a) {
                    c5991mF2 = bw0.g;
                    j = c5625ku.a;
                    c9272yW0.R = dw0;
                    c9272yW0.S = c4447gV0;
                    c9272yW0.T = null;
                    c9272yW0.W = 5;
                    c5991mF2.getClass();
                    if (AbstractC5030if3.h(AbstractC5651l00.b, new C4653hF2(list, c5991mF2, j, null), c9272yW0) == xu) {
                        return xu;
                    }
                    dw1 = dw0;
                    c4447gV1 = c4447gV0;
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4447gV1 = (C4447gV0) c9272yW0.S;
                dw1 = (DW0) c9272yW0.R;
                Gg3.i(objE);
            }
            c4447gV0 = c4447gV1;
            dw0 = dw1;
        } else {
            dw0 = (DW0) c9272yW0.R;
            Gg3.i(objE);
            c4447gV0 = (C4447gV0) objE;
        }
        return new IW0(dw0, c4447gV0.a, c4447gV0.b, c4447gV0.c, c4447gV0.d, Q50.O, false);
    }
}
