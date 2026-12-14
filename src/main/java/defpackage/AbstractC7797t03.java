package defpackage;

import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: t03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7797t03 {
    public static final C2659Zo1 a;
    public static final C2659Zo1 b;

    static {
        int i = 7;
        a = new C2659Zo1("UNDEFINED", i);
        b = new C2659Zo1("REUSABLE_CLAIMED", i);
    }

    public static final String a(String str, boolean z) {
        return z ? "" : str;
    }

    public static String b(String str, boolean z) {
        return (z && AbstractC6822pM1.a("capabilitiesAgentic")) ? AbstractC6136mn2.g(AbstractC6822pM1.c("capabilitiesAgentic", new C5911ly1("callName", str))) : AbstractC6136mn2.g(AbstractC6822pM1.c("capabilities", new C5911ly1("callName", str), new C5911ly1("toolGateway", AbstractC6136mn2.g(AbstractC6822pM1.c("toolGateway", new C5911ly1("callName", str)))), new C5911ly1("officeWork", AbstractC6136mn2.g(AbstractC6822pM1.c("officeWork", new C5911ly1("callName", str))))));
    }

    public static String c(int i, String str) {
        int i2 = AbstractC9316yf3.i(i, 0, 2);
        if (i2 != 0) {
            return i2 != 2 ? AbstractC6822pM1.c("emotionBalanced", new C5911ly1("callName", str)) : AbstractC6822pM1.c("emotionFull", new C5911ly1("callName", str));
        }
        return AbstractC6822pM1.c("emotionLow", new C5911ly1("callName", str));
    }

    public static String d(String str, String str2, String str3, String str4, boolean z) {
        Map map = AbstractC6822pM1.a;
        return AbstractC6136mn2.g(AbstractC6822pM1.c("fridayPrompt", new C5911ly1("callName", str), new C5911ly1("capabilities", b(str, z)), new C5911ly1("contextSection", str4), new C5911ly1("memorySection", str2), new C5911ly1("resumeSection", str3), new C5911ly1("personaSwitchGuidance", g(str))));
    }

    public static String e(String str, String str2, String str3, String str4, boolean z) {
        Map map = AbstractC6822pM1.a;
        return AbstractC6136mn2.g(AbstractC6822pM1.c("mayaNormalPrompt", new C5911ly1("callName", str), new C5911ly1("capabilities", b(str, z)), new C5911ly1("contextSection", str4), new C5911ly1("memorySection", str2), new C5911ly1("resumeSection", str3), new C5911ly1("personaSwitchGuidance", g(str))));
    }

    public static String f(int i, String str, String str2, String str3, String str4, boolean z) {
        if (z && AbstractC6822pM1.a("mayaPromptAgentic") && AbstractC6822pM1.a("capabilitiesAgentic")) {
            return AbstractC6136mn2.g(AbstractC6822pM1.c("mayaPromptAgentic", new C5911ly1("callName", str), new C5911ly1("emotionBlock", c(i, str)), new C5911ly1("capabilities", b(str, true)), new C5911ly1("contextSection", str4), new C5911ly1("memorySection", str2), new C5911ly1("resumeSection", str3), new C5911ly1("personaSwitchGuidance", g(str))));
        }
        Map map = AbstractC6822pM1.a;
        return AbstractC6136mn2.g(AbstractC6822pM1.c("mayaPrompt", new C5911ly1("callName", str), new C5911ly1("emotionBlock", c(i, str)), new C5911ly1("toolGateway", AbstractC6136mn2.g(AbstractC6822pM1.c("toolGateway", new C5911ly1("callName", str)))), new C5911ly1("officeWork", AbstractC6136mn2.g(AbstractC6822pM1.c("officeWork", new C5911ly1("callName", str)))), new C5911ly1("contextSection", str4), new C5911ly1("memorySection", str2), new C5911ly1("resumeSection", str3), new C5911ly1("personaSwitchGuidance", g(str))));
    }

    public static String g(String str) {
        return AbstractC6136mn2.g(AbstractC6822pM1.c("personaSwitchGuidance", new C5911ly1("callName", str)));
    }

    public static final void h(InterfaceC4174fU interfaceC4174fU, Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object c5752lN;
        if (!(interfaceC4174fU instanceof C4313g00)) {
            interfaceC4174fU.l(obj);
            return;
        }
        C4313g00 c4313g00 = (C4313g00) interfaceC4174fU;
        Throwable thA = OU1.a(obj);
        if (thA == null) {
            c5752lN = interfaceC0139Bi0 != null ? new C6020mN(obj, interfaceC0139Bi0) : obj;
        } else {
            c5752lN = new C5752lN(thA, false);
        }
        InterfaceC4174fU interfaceC4174fU2 = c4313g00.S;
        interfaceC4174fU2.h();
        QU qu = c4313g00.R;
        if (qu.u0()) {
            c4313g00.T = c5752lN;
            c4313g00.Q = 1;
            qu.s0(interfaceC4174fU2.h(), c4313g00);
            return;
        }
        J70 j70A = AbstractC6511oB2.a();
        if (j70A.z0()) {
            c4313g00.T = c5752lN;
            c4313g00.Q = 1;
            j70A.w0(c4313g00);
            return;
        }
        j70A.y0(true);
        try {
            SD0 sd0 = (SD0) interfaceC4174fU2.h().N(Rg3.X);
            if (sd0 == null || sd0.c()) {
                Object obj2 = c4313g00.U;
                PU puH = interfaceC4174fU2.h();
                Object objE = AbstractC5957m73.e(puH, obj2);
                NG2 ng2P = objE != AbstractC5957m73.a ? ZF2.p(interfaceC4174fU2, puH, objE) : null;
                try {
                    interfaceC4174fU2.l(obj);
                    if (ng2P == null || ng2P.y0()) {
                        AbstractC5957m73.b(puH, objE);
                    }
                } catch (Throwable th) {
                    if (ng2P == null || ng2P.y0()) {
                        AbstractC5957m73.b(puH, objE);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionV = sd0.V();
                c4313g00.b(c5752lN, cancellationExceptionV);
                c4313g00.l(new NU1(cancellationExceptionV));
            }
            while (j70A.B0()) {
            }
        } catch (Throwable th2) {
            try {
                c4313g00.j(th2, null);
            } finally {
                j70A.v0(true);
            }
        }
    }
}
