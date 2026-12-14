package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2517Yf {
    public static final C2517Yf a = new C2517Yf();
    public static final List b = AbstractC6820pM.i(new C0958Jf("com.google.android.apps.bard", "Gemini", AbstractC6820pM.i("Send message", "Send", "Submit")), new C0958Jf("com.openai.chatgpt", "ChatGPT", AbstractC6820pM.i("Send prompt", "Send message", "Send")));
    public static final AtomicInteger c = new AtomicInteger();

    public static C0958Jf b(Context context) {
        Object next;
        Object nu1;
        Iterator it = b.iterator();
        while (it.hasNext()) {
            next = it.next();
            try {
                nu1 = Boolean.valueOf(context.getPackageManager().getLaunchIntentForPackage(((C0958Jf) next).a) != null);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                return (C0958Jf) next;
            }
        }
        next = null;
        return (C0958Jf) next;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x014b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    /* JADX WARN: Code duplicated, block: B:59:0x0159  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0170 A[PHI: r1
  0x0170: PHI (r1v21 java.lang.Object) = (r1v19 java.lang.Object), (r1v1 java.lang.Object) binds: [B:62:0x016d, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(InterfaceC4174fU interfaceC4174fU, Context context, String str, byte[] bArr) {
        C1893Sf c1893Sf;
        String strE;
        C2517Yf c2517Yf;
        C0958Jf c0958Jf;
        Context context2;
        String str2;
        C0958Jf c0958Jf2;
        C2517Yf c2517Yf2;
        C5911ly1 c5911ly1;
        C0958Jf c0958Jf3;
        Intent intent;
        String str3;
        C2517Yf c2517Yf3;
        C0958Jf c0958Jf4;
        C0130Bg c0130Bg;
        String str4;
        C0958Jf c0958Jf5;
        AbstractC9049xg abstractC9049xg;
        Context context3 = context;
        if (interfaceC4174fU instanceof C1893Sf) {
            c1893Sf = (C1893Sf) interfaceC4174fU;
            int i = c1893Sf.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1893Sf.X = i - Integer.MIN_VALUE;
            } else {
                c1893Sf = new C1893Sf(this, interfaceC4174fU);
            }
        } else {
            c1893Sf = new C1893Sf(this, interfaceC4174fU);
        }
        Object objH = c1893Sf.V;
        XU xu = XU.O;
        int i2 = c1893Sf.X;
        if (i2 == 0) {
            Gg3.i(objH);
            C0958Jf c0958JfB = b(context);
            if (c0958JfB == null) {
                return C1166Lf.a;
            }
            strE = AbstractC6079mb1.e("Edit this photo: ", AbstractC5868ln2.s0(str).toString(), ". Keep the same person, face, pose and framing; change only what is asked.");
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2101Uf c2101Uf = new C2101Uf(context3, bArr, null);
            c1893Sf.R = this;
            c1893Sf.S = context3;
            c1893Sf.T = c0958JfB;
            c1893Sf.U = strE;
            c1893Sf.X = 1;
            Object objH2 = AbstractC5030if3.h(executorC8203uX, c2101Uf, c1893Sf);
            if (objH2 == xu) {
                return xu;
            }
            c2517Yf = this;
            c0958Jf = c0958JfB;
            objH = objH2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        c0958Jf5 = (C0958Jf) c1893Sf.R;
                        Gg3.i(objH);
                        return new C1062Kf(c0958Jf5.b);
                    }
                    if (i2 == 4) {
                        c0958Jf4 = c1893Sf.T;
                        str3 = (String) c1893Sf.S;
                        c2517Yf3 = (C2517Yf) c1893Sf.R;
                        Gg3.i(objH);
                        abstractC9049xg = (AbstractC9049xg) objH;
                        if (!(abstractC9049xg instanceof C7977tg ? true : abstractC9049xg instanceof C8781wg)) {
                            return new C1477Of(c0958Jf4.b);
                        }
                        c1893Sf.R = null;
                        c1893Sf.S = null;
                        c1893Sf.T = null;
                        c1893Sf.X = 5;
                        objH = c2517Yf3.d(c0958Jf4, str3, c1893Sf);
                        if (objH == xu) {
                            return xu;
                        }
                    } else {
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(objH);
                    }
                    return objH;
                }
                str2 = c1893Sf.U;
                c0958Jf2 = c1893Sf.T;
                context2 = (Context) c1893Sf.S;
                C2517Yf c2517Yf4 = (C2517Yf) c1893Sf.R;
                Gg3.i(objH);
                c2517Yf2 = c2517Yf4;
                c5911ly1 = (C5911ly1) objH;
                if (c5911ly1 == null) {
                    C1373Nf c1373Nf = new C1373Nf(c0958Jf2.b, "no_target");
                    AbstractC3806e6.c("IMAGE edit app: no share target for an image");
                    return c1373Nf;
                }
                c0958Jf3 = (C0958Jf) c5911ly1.O;
                intent = (Intent) c5911ly1.P;
                C3775e c3775e = C3775e.a;
                MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
                if (MayaAccessibilityService.V == null) {
                    c0130Bg = C0130Bg.a;
                    str4 = c0958Jf3.a;
                    c1893Sf.R = c0958Jf3;
                    c1893Sf.S = null;
                    c1893Sf.T = null;
                    c1893Sf.U = null;
                    c1893Sf.X = 3;
                    if (c0130Bg.f(context2, str4, intent, "edit", c1893Sf) == xu) {
                        return xu;
                    }
                    c0958Jf5 = c0958Jf3;
                    return new C1062Kf(c0958Jf5.b);
                }
                C0130Bg c0130Bg2 = C0130Bg.a;
                String str5 = c0958Jf3.a;
                c1893Sf.R = c2517Yf2;
                c1893Sf.S = str2;
                c1893Sf.T = c0958Jf3;
                c1893Sf.U = null;
                c1893Sf.X = 4;
                objH = c0130Bg2.f(context2, str5, intent, "edit", c1893Sf);
                if (objH == xu) {
                    return xu;
                }
                str3 = str2;
                c2517Yf3 = c2517Yf2;
                c0958Jf4 = c0958Jf3;
                abstractC9049xg = (AbstractC9049xg) objH;
                if (!(abstractC9049xg instanceof C7977tg ? true : abstractC9049xg instanceof C8781wg)) {
                    return new C1477Of(c0958Jf4.b);
                }
                c1893Sf.R = null;
                c1893Sf.S = null;
                c1893Sf.T = null;
                c1893Sf.X = 5;
                objH = c2517Yf3.d(c0958Jf4, str3, c1893Sf);
                if (objH == xu) {
                    return xu;
                }
                return objH;
            }
            String str6 = c1893Sf.U;
            C0958Jf c0958Jf6 = c1893Sf.T;
            Context context4 = (Context) c1893Sf.S;
            c2517Yf = (C2517Yf) c1893Sf.R;
            Gg3.i(objH);
            strE = str6;
            context3 = context4;
            c0958Jf = c0958Jf6;
        }
        Uri uri = (Uri) objH;
        if (uri == null) {
            return new C1373Nf(c0958Jf.b, "no_file");
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C1997Tf c1997Tf = new C1997Tf(context3, uri, strE, null);
        c1893Sf.R = c2517Yf;
        c1893Sf.S = context3;
        c1893Sf.T = c0958Jf;
        c1893Sf.U = strE;
        c1893Sf.X = 2;
        objH = AbstractC5030if3.h(executorC8203uX2, c1997Tf, c1893Sf);
        if (objH == xu) {
            return xu;
        }
        context2 = context3;
        str2 = strE;
        c0958Jf2 = c0958Jf;
        c2517Yf2 = c2517Yf;
        c5911ly1 = (C5911ly1) objH;
        if (c5911ly1 == null) {
            C1373Nf c1373Nf2 = new C1373Nf(c0958Jf2.b, "no_target");
            AbstractC3806e6.c("IMAGE edit app: no share target for an image");
            return c1373Nf2;
        }
        c0958Jf3 = (C0958Jf) c5911ly1.O;
        intent = (Intent) c5911ly1.P;
        C3775e c3775e2 = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        if (MayaAccessibilityService.V == null) {
            c0130Bg = C0130Bg.a;
            str4 = c0958Jf3.a;
            c1893Sf.R = c0958Jf3;
            c1893Sf.S = null;
            c1893Sf.T = null;
            c1893Sf.U = null;
            c1893Sf.X = 3;
            if (c0130Bg.f(context2, str4, intent, "edit", c1893Sf) == xu) {
                return xu;
            }
            c0958Jf5 = c0958Jf3;
            return new C1062Kf(c0958Jf5.b);
        }
        C0130Bg c0130Bg3 = C0130Bg.a;
        String str7 = c0958Jf3.a;
        c1893Sf.R = c2517Yf2;
        c1893Sf.S = str2;
        c1893Sf.T = c0958Jf3;
        c1893Sf.U = null;
        c1893Sf.X = 4;
        objH = c0130Bg3.f(context2, str7, intent, "edit", c1893Sf);
        if (objH == xu) {
            return xu;
        }
        str3 = str2;
        c2517Yf3 = c2517Yf2;
        c0958Jf4 = c0958Jf3;
        abstractC9049xg = (AbstractC9049xg) objH;
        if (!(abstractC9049xg instanceof C7977tg ? true : abstractC9049xg instanceof C8781wg)) {
            return new C1477Of(c0958Jf4.b);
        }
        c1893Sf.R = null;
        c1893Sf.S = null;
        c1893Sf.T = null;
        c1893Sf.X = 5;
        objH = c2517Yf3.d(c0958Jf4, str3, c1893Sf);
        if (objH == xu) {
            return xu;
        }
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        C2205Vf c2205Vf;
        C2517Yf c2517Yf;
        C0958Jf c0958Jf;
        C0958Jf c0958Jf2;
        AbstractC9049xg abstractC9049xg;
        if (interfaceC4174fU instanceof C2205Vf) {
            c2205Vf = (C2205Vf) interfaceC4174fU;
            int i = c2205Vf.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2205Vf.W = i - Integer.MIN_VALUE;
            } else {
                c2205Vf = new C2205Vf(this, interfaceC4174fU);
            }
        } else {
            c2205Vf = new C2205Vf(this, interfaceC4174fU);
        }
        Object objD = c2205Vf.U;
        XU xu = XU.O;
        int i2 = c2205Vf.W;
        if (i2 == 0) {
            Gg3.i(objD);
            C0958Jf c0958JfB = b(context);
            if (c0958JfB == null) {
                return C1166Lf.a;
            }
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            if (MayaAccessibilityService.V == null) {
                C0130Bg c0130Bg = C0130Bg.a;
                String str2 = c0958JfB.a;
                c2205Vf.R = c0958JfB;
                c2205Vf.W = 1;
                if (c0130Bg.e(context, str2, "image", c2205Vf) == xu) {
                    return xu;
                }
                c0958Jf2 = c0958JfB;
                return new C1062Kf(c0958Jf2.b);
            }
            C0130Bg c0130Bg2 = C0130Bg.a;
            String str3 = c0958JfB.a;
            c2205Vf.R = this;
            c2205Vf.S = str;
            c2205Vf.T = c0958JfB;
            c2205Vf.W = 2;
            Object objE = c0130Bg2.e(context, str3, "image", c2205Vf);
            if (objE == xu) {
                return xu;
            }
            c2517Yf = this;
            c0958Jf = c0958JfB;
            objD = objE;
            abstractC9049xg = (AbstractC9049xg) objD;
            if (!(abstractC9049xg instanceof C7977tg ? true : abstractC9049xg instanceof C8781wg)) {
                return new C1477Of(c0958Jf.b);
            }
            c2517Yf.getClass();
            String strH = AbstractC1329Mu.h("Create an image: ", AbstractC5868ln2.s0(str).toString());
            c2205Vf.R = null;
            c2205Vf.S = null;
            c2205Vf.T = null;
            c2205Vf.W = 3;
            objD = c2517Yf.d(c0958Jf, strH, c2205Vf);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i2 == 1) {
                c0958Jf2 = (C0958Jf) c2205Vf.R;
                Gg3.i(objD);
                return new C1062Kf(c0958Jf2.b);
            }
            if (i2 == 2) {
                c0958Jf = c2205Vf.T;
                str = c2205Vf.S;
                c2517Yf = (C2517Yf) c2205Vf.R;
                Gg3.i(objD);
                abstractC9049xg = (AbstractC9049xg) objD;
                if (!(abstractC9049xg instanceof C7977tg ? true : abstractC9049xg instanceof C8781wg)) {
                    return new C1477Of(c0958Jf.b);
                }
                c2517Yf.getClass();
                String strH2 = AbstractC1329Mu.h("Create an image: ", AbstractC5868ln2.s0(str).toString());
                c2205Vf.R = null;
                c2205Vf.S = null;
                c2205Vf.T = null;
                c2205Vf.W = 3;
                objD = c2517Yf.d(c0958Jf, strH2, c2205Vf);
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
        }
        return objD;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:57:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    /* JADX WARN: Code duplicated, block: B:61:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object d(C0958Jf c0958Jf, String str, InterfaceC4174fU interfaceC4174fU) {
        C2309Wf c2309Wf;
        MayaAccessibilityService mayaAccessibilityService;
        Object obj;
        String str2;
        C0958Jf c0958Jf2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfoR;
        MayaAccessibilityService mayaAccessibilityService3;
        C0958Jf c0958Jf3;
        AccessibilityNodeInfo accessibilityNodeInfoR2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C0958Jf c0958Jf4 = c0958Jf;
        if (interfaceC4174fU instanceof C2309Wf) {
            c2309Wf = (C2309Wf) interfaceC4174fU;
            int i = c2309Wf.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2309Wf.X = i - Integer.MIN_VALUE;
            } else {
                c2309Wf = new C2309Wf(this, interfaceC4174fU);
            }
        } else {
            c2309Wf = new C2309Wf(this, interfaceC4174fU);
        }
        Object objR = c2309Wf.V;
        XU xu = XU.O;
        int i2 = c2309Wf.X;
        int i3 = 3;
        if (i2 != 0) {
            if (i2 == 1) {
                MayaAccessibilityService mayaAccessibilityService4 = c2309Wf.T;
                str2 = (String) c2309Wf.S;
                C0958Jf c0958Jf5 = c2309Wf.R;
                Gg3.i(objR);
                mayaAccessibilityService = mayaAccessibilityService4;
                c0958Jf4 = c0958Jf5;
                obj = objR;
            } else if (i2 == 2) {
                accessibilityNodeInfo = c2309Wf.U;
                mayaAccessibilityService2 = c2309Wf.T;
                str3 = (String) c2309Wf.S;
                c0958Jf2 = c2309Wf.R;
                Gg3.i(objR);
                i3 = 3;
                accessibilityNodeInfoR = mayaAccessibilityService2.r();
                if (accessibilityNodeInfoR == null) {
                    accessibilityNodeInfoR = accessibilityNodeInfo;
                }
                c2309Wf.R = c0958Jf2;
                c2309Wf.S = str3;
                c2309Wf.T = mayaAccessibilityService2;
                c2309Wf.U = accessibilityNodeInfo;
                c2309Wf.X = i3;
                objR = mayaAccessibilityService2.R(accessibilityNodeInfoR, str3, c2309Wf);
                if (objR == xu) {
                    return xu;
                }
                if (!((Boolean) objR).booleanValue()) {
                    accessibilityNodeInfoR2 = mayaAccessibilityService2.r();
                    if (accessibilityNodeInfoR2 != null) {
                        accessibilityNodeInfo = accessibilityNodeInfoR2;
                    }
                    if (!MayaAccessibilityService.Q(accessibilityNodeInfo, str3)) {
                        return new C1269Mf(c0958Jf2.b);
                    }
                }
                c2309Wf.R = c0958Jf2;
                c2309Wf.S = mayaAccessibilityService2;
                c2309Wf.T = null;
                c2309Wf.U = null;
                c2309Wf.X = 4;
                if (R03.b(400L, c2309Wf) == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService2;
                c0958Jf3 = c0958Jf2;
                D1 d1 = new D1(5, c0958Jf3, mayaAccessibilityService3);
                c2309Wf.R = c0958Jf3;
                c2309Wf.S = mayaAccessibilityService3;
                c2309Wf.X = 5;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                objR = mayaAccessibilityService3.b0(3000L, 250L, d1, c2309Wf);
                if (objR == xu) {
                    return xu;
                }
            } else if (i2 == 3) {
                accessibilityNodeInfo = c2309Wf.U;
                mayaAccessibilityService2 = c2309Wf.T;
                str3 = (String) c2309Wf.S;
                c0958Jf2 = c2309Wf.R;
                Gg3.i(objR);
                if (!((Boolean) objR).booleanValue()) {
                    accessibilityNodeInfoR2 = mayaAccessibilityService2.r();
                    if (accessibilityNodeInfoR2 != null) {
                        accessibilityNodeInfo = accessibilityNodeInfoR2;
                    }
                    if (!MayaAccessibilityService.Q(accessibilityNodeInfo, str3)) {
                        return new C1269Mf(c0958Jf2.b);
                    }
                }
                c2309Wf.R = c0958Jf2;
                c2309Wf.S = mayaAccessibilityService2;
                c2309Wf.T = null;
                c2309Wf.U = null;
                c2309Wf.X = 4;
                if (R03.b(400L, c2309Wf) == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService2;
                c0958Jf3 = c0958Jf2;
                D1 d2 = new D1(5, c0958Jf3, mayaAccessibilityService3);
                c2309Wf.R = c0958Jf3;
                c2309Wf.S = mayaAccessibilityService3;
                c2309Wf.X = 5;
                MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.V;
                objR = mayaAccessibilityService3.b0(3000L, 250L, d2, c2309Wf);
                if (objR == xu) {
                    return xu;
                }
            } else if (i2 == 4) {
                mayaAccessibilityService3 = (MayaAccessibilityService) c2309Wf.S;
                C0958Jf c0958Jf6 = c2309Wf.R;
                Gg3.i(objR);
                c0958Jf3 = c0958Jf6;
                D1 d3 = new D1(5, c0958Jf3, mayaAccessibilityService3);
                c2309Wf.R = c0958Jf3;
                c2309Wf.S = mayaAccessibilityService3;
                c2309Wf.X = 5;
                MayaAccessibilityService mayaAccessibilityService7 = MayaAccessibilityService.V;
                objR = mayaAccessibilityService3.b0(3000L, 250L, d3, c2309Wf);
                if (objR == xu) {
                    return xu;
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mayaAccessibilityService3 = (MayaAccessibilityService) c2309Wf.S;
                c0958Jf3 = c2309Wf.R;
                Gg3.i(objR);
            }
            accessibilityNodeInfo2 = (AccessibilityNodeInfo) objR;
            if (accessibilityNodeInfo2 == null && mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
            }
            return new C1581Pf(c0958Jf3.b);
        }
        Gg3.i(objR);
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService8 = MayaAccessibilityService.V;
        mayaAccessibilityService = MayaAccessibilityService.V;
        if (mayaAccessibilityService == null) {
            return new C1062Kf(c0958Jf4.b);
        }
        C2413Xf c2413Xf = new C2413Xf(mayaAccessibilityService, 0);
        c2309Wf.R = c0958Jf4;
        c2309Wf.S = str;
        c2309Wf.T = mayaAccessibilityService;
        c2309Wf.X = 1;
        Object objB0 = mayaAccessibilityService.b0(8000L, 250L, c2413Xf, c2309Wf);
        if (objB0 == xu) {
            return xu;
        }
        obj = objB0;
        str2 = str;
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo3 == null) {
            return new C1269Mf(c0958Jf4.b);
        }
        mayaAccessibilityService.h(accessibilityNodeInfo3);
        c2309Wf.R = c0958Jf4;
        c2309Wf.S = str2;
        c2309Wf.T = mayaAccessibilityService;
        c2309Wf.U = accessibilityNodeInfo3;
        c2309Wf.X = 2;
        if (R03.b(400L, c2309Wf) == xu) {
            return xu;
        }
        c0958Jf2 = c0958Jf4;
        accessibilityNodeInfo = accessibilityNodeInfo3;
        str3 = str2;
        mayaAccessibilityService2 = mayaAccessibilityService;
        accessibilityNodeInfoR = mayaAccessibilityService2.r();
        if (accessibilityNodeInfoR == null) {
            accessibilityNodeInfoR = accessibilityNodeInfo;
        }
        c2309Wf.R = c0958Jf2;
        c2309Wf.S = str3;
        c2309Wf.T = mayaAccessibilityService2;
        c2309Wf.U = accessibilityNodeInfo;
        c2309Wf.X = i3;
        objR = mayaAccessibilityService2.R(accessibilityNodeInfoR, str3, c2309Wf);
        if (objR == xu) {
            return xu;
        }
        if (!((Boolean) objR).booleanValue()) {
            accessibilityNodeInfoR2 = mayaAccessibilityService2.r();
            if (accessibilityNodeInfoR2 != null) {
                accessibilityNodeInfo = accessibilityNodeInfoR2;
            }
            if (!MayaAccessibilityService.Q(accessibilityNodeInfo, str3)) {
                return new C1269Mf(c0958Jf2.b);
            }
        }
        c2309Wf.R = c0958Jf2;
        c2309Wf.S = mayaAccessibilityService2;
        c2309Wf.T = null;
        c2309Wf.U = null;
        c2309Wf.X = 4;
        if (R03.b(400L, c2309Wf) == xu) {
            return xu;
        }
        mayaAccessibilityService3 = mayaAccessibilityService2;
        c0958Jf3 = c0958Jf2;
        D1 d4 = new D1(5, c0958Jf3, mayaAccessibilityService3);
        c2309Wf.R = c0958Jf3;
        c2309Wf.S = mayaAccessibilityService3;
        c2309Wf.X = 5;
        MayaAccessibilityService mayaAccessibilityService9 = MayaAccessibilityService.V;
        objR = mayaAccessibilityService3.b0(3000L, 250L, d4, c2309Wf);
        if (objR == xu) {
            return xu;
        }
        accessibilityNodeInfo2 = (AccessibilityNodeInfo) objR;
        return accessibilityNodeInfo2 == null ? new C1581Pf(c0958Jf3.b) : new C1685Qf(c0958Jf3.b);
    }
}
