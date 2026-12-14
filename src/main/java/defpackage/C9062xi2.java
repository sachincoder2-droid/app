package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9062xi2 {
    public final Context a;

    public C9062xi2(Context context) {
        this.a = context;
    }

    public static /* synthetic */ Object e(C9062xi2 c9062xi2, Uri uri, C3973ei2 c3973ei2, String str, AbstractC4710hU abstractC4710hU, int i) {
        if ((i & 4) != 0) {
            str = "";
        }
        return c9062xi2.d(uri, c3973ei2, str, (i & 8) != 0, abstractC4710hU);
    }

    public static String g(C3973ei2 c3973ei2) {
        String strA;
        String str;
        String str2;
        int i = c3973ei2.b;
        EnumC2778aF1 enumC2778aF1 = c3973ei2.a;
        if (i == 3) {
            strA = c3973ei2.a();
            str = enumC2778aF1.P;
            str2 = " app shows its feed, profile or reels, OR a posting / uploading / processing / finishing-up indicator (that counts as shared). Answer NO only if the reel editor or the 'New reel' / description screen is sitting idle waiting for the user to press something, or a question with choices is shown.";
        } else {
            strA = c3973ei2.a();
            str = enumC2778aF1.P;
            str2 = " app shows its feed/stories, OR a sharing / posting / processing / uploading indicator (that counts as shared). Answer NO only if the story editor is sitting idle waiting for the user to press something, or a question with choices is shown.";
        }
        return AbstractC6079mb1.f("The ", strA, " has been shared or is being shared: the ", str, str2);
    }

    public static AccessibilityNodeInfo h(MayaAccessibilityService mayaAccessibilityService, C3973ei2 c3973ei2, List list) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object next;
        Iterator it = list.iterator();
        do {
            accessibilityNodeInfo = null;
            Object obj = null;
            accessibilityNodeInfo = null;
            accessibilityNodeInfo = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            List list2 = C3973ei2.j;
            if (!AbstractC3518d13.b(str)) {
                c3973ei2.getClass();
                EnumC2778aF1 enumC2778aF1 = EnumC2778aF1.R;
                EnumC2778aF1 enumC2778aF2 = c3973ei2.a;
                if (enumC2778aF2 == enumC2778aF1) {
                    for (Object obj2 : mayaAccessibilityService.n(enumC2778aF2.O + ":id/" + str)) {
                        if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                            obj = obj2;
                            break;
                        }
                    }
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                } else {
                    Iterator it2 = mayaAccessibilityService.z(str).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        C8208uY0 c8208uY0 = (C8208uY0) next;
                        if (MayaAccessibilityService.A(c8208uY0.a).equalsIgnoreCase(AbstractC5868ln2.s0(str).toString())) {
                            List list3 = C3973ei2.j;
                            if (!AbstractC3518d13.b(MayaAccessibilityService.A(c8208uY0.a))) {
                                break;
                            }
                        }
                    }
                    C8208uY0 c8208uY1 = (C8208uY0) next;
                    if (c8208uY1 != null) {
                        accessibilityNodeInfo = c8208uY1.a;
                    }
                }
            }
        } while (accessibilityNodeInfo == null);
        return accessibilityNodeInfo;
    }

    public static boolean i(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object next;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Iterator it = mayaAccessibilityService.z(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C8208uY0 c8208uY0 = (C8208uY0) next;
            if (MayaAccessibilityService.A(c8208uY0.a).equalsIgnoreCase(str)) {
                List list = C3973ei2.j;
                if (!AbstractC3518d13.b(MayaAccessibilityService.A(c8208uY0.a))) {
                    break;
                }
            }
        }
        C8208uY0 c8208uY1 = (C8208uY0) next;
        if (c8208uY1 == null || (accessibilityNodeInfo = c8208uY1.a) == null) {
            return false;
        }
        return mayaAccessibilityService.h(accessibilityNodeInfo);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MayaAccessibilityService mayaAccessibilityService, C3973ei2 c3973ei2, InterfaceC4174fU interfaceC4174fU) {
        C6919pi2 c6919pi2;
        if (interfaceC4174fU instanceof C6919pi2) {
            c6919pi2 = (C6919pi2) interfaceC4174fU;
            int i = c6919pi2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6919pi2.T = i - Integer.MIN_VALUE;
            } else {
                c6919pi2 = new C6919pi2(this, interfaceC4174fU);
            }
        } else {
            c6919pi2 = new C6919pi2(this, interfaceC4174fU);
        }
        Object objQ = c6919pi2.R;
        XU xu = XU.O;
        int i2 = c6919pi2.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            C7187qi2 c7187qi2 = new C7187qi2(this, mayaAccessibilityService, c3973ei2, null);
            c6919pi2.T = 1;
            objQ = AbstractC6885pb3.q(45000L, c7187qi2, c6919pi2);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        Boolean bool = (Boolean) objQ;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, C3973ei2 c3973ei2, InterfaceC4174fU interfaceC4174fU) {
        C7722si2 c7722si2;
        C9062xi2 c9062xi2;
        MayaAccessibilityService mayaAccessibilityService2;
        Iterator it;
        C3973ei2 c3973ei3;
        if (interfaceC4174fU instanceof C7722si2) {
            c7722si2 = (C7722si2) interfaceC4174fU;
            int i = c7722si2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7722si2.X = i - Integer.MIN_VALUE;
            } else {
                c7722si2 = new C7722si2(this, interfaceC4174fU);
            }
        } else {
            c7722si2 = new C7722si2(this, interfaceC4174fU);
        }
        Object obj = c7722si2.V;
        XU xu = XU.O;
        int i2 = c7722si2.X;
        if (i2 == 0) {
            Gg3.i(obj);
            Iterator it2 = c3973ei2.f.iterator();
            c9062xi2 = this;
            mayaAccessibilityService2 = mayaAccessibilityService;
            it = it2;
            c3973ei3 = c3973ei2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = c7722si2.U;
            C3973ei2 c3973ei4 = c7722si2.T;
            MayaAccessibilityService mayaAccessibilityService3 = c7722si2.S;
            c9062xi2 = c7722si2.R;
            Gg3.i(obj);
            c3973ei3 = c3973ei4;
            mayaAccessibilityService2 = mayaAccessibilityService3;
        }
        while (it.hasNext()) {
            String str = (String) it.next();
            List listSingletonList = Collections.singletonList(str);
            c9062xi2.getClass();
            AccessibilityNodeInfo accessibilityNodeInfoH = h(mayaAccessibilityService2, c3973ei3, listSingletonList);
            if (accessibilityNodeInfoH != null) {
                mayaAccessibilityService2.h(accessibilityNodeInfoH);
                File file = AbstractC3806e6.a;
                AbstractC7896tN0.l("SOCIAL cleared '", str, "' on ", c3973ei3.a());
                c7722si2.R = c9062xi2;
                c7722si2.S = mayaAccessibilityService2;
                c7722si2.T = c3973ei3;
                c7722si2.U = it;
                c7722si2.X = 1;
                if (R03.b(700L, c7722si2) == xu) {
                    return xu;
                }
            }
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:237:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:? A[LOOP:8: B:88:0x024b->B:240:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:90:0x0251  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [NU1] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:205:0x055d -> B:206:0x0564). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(com.getmaya.android.automation.MayaAccessibilityService r27, defpackage.C3973ei2 r28, boolean r29, defpackage.InterfaceC4174fU r30) {
        /*
            Method dump skipped, instruction units count: 1424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9062xi2.c(com.getmaya.android.automation.MayaAccessibilityService, ei2, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x014f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0170  */
    /* JADX WARN: Code duplicated, block: B:47:0x017d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0182  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a2 A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:52:0x018a, B:54:0x01a2, B:57:0x01ab), top: B:108:0x018a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01db  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:68:0x0228 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0226 -> B:69:0x0229). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x022c -> B:70:0x022a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(android.net.Uri r21, defpackage.C3973ei2 r22, java.lang.String r23, boolean r24, defpackage.InterfaceC4174fU r25) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9062xi2.d(android.net.Uri, ei2, java.lang.String, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:19:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0086 -> B:21:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(android.net.Uri r12, java.util.ArrayList r13, java.lang.String r14, defpackage.InterfaceC4174fU r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof defpackage.C8526vi2
            if (r0 == 0) goto L13
            r0 = r15
            vi2 r0 = (defpackage.C8526vi2) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            vi2 r0 = new vi2
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.X
            XU r1 = defpackage.XU.O
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.util.Collection r12 = r0.W
            java.util.Collection r12 = (java.util.Collection) r12
            java.util.Iterator r13 = r0.V
            java.util.Collection r14 = r0.U
            java.util.Collection r14 = (java.util.Collection) r14
            java.lang.String r2 = r0.T
            android.net.Uri r4 = r0.S
            xi2 r5 = r0.R
            defpackage.Gg3.i(r15)
            r10 = r15
            r15 = r13
            r13 = r4
            r4 = r10
            goto L8a
        L3b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L43:
            defpackage.Gg3.i(r15)
            java.util.ArrayList r15 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.AbstractC7088qM.r(r13, r2)
            r15.<init>(r2)
            java.util.Iterator r13 = r13.iterator()
            r2 = r11
            r10 = r13
            r13 = r12
            r12 = r15
            r15 = r14
            r14 = r10
        L5b:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto L94
            java.lang.Object r4 = r14.next()
            r6 = r4
            ei2 r6 = (defpackage.C3973ei2) r6
            r0.R = r2
            r0.S = r13
            r0.T = r15
            r4 = r12
            java.util.Collection r4 = (java.util.Collection) r4
            r0.U = r4
            r0.V = r14
            r0.W = r4
            r0.Z = r3
            r9 = 8
            r4 = r2
            r5 = r13
            r7 = r15
            r8 = r0
            java.lang.Object r4 = e(r4, r5, r6, r7, r8, r9)
            if (r4 != r1) goto L86
            return r1
        L86:
            r5 = r2
            r2 = r15
            r15 = r14
            r14 = r12
        L8a:
            oi2 r4 = (defpackage.AbstractC6651oi2) r4
            r12.add(r4)
            r12 = r14
            r14 = r15
            r15 = r2
            r2 = r5
            goto L5b
        L94:
            java.util.List r12 = (java.util.List) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9062xi2.f(android.net.Uri, java.util.ArrayList, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(MayaAccessibilityService mayaAccessibilityService, C3973ei2 c3973ei2, String str, InterfaceC4174fU interfaceC4174fU) {
        C8794wi2 c8794wi2;
        if (interfaceC4174fU instanceof C8794wi2) {
            c8794wi2 = (C8794wi2) interfaceC4174fU;
            int i = c8794wi2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8794wi2.V = i - Integer.MIN_VALUE;
            } else {
                c8794wi2 = new C8794wi2(this, interfaceC4174fU);
            }
        } else {
            c8794wi2 = new C8794wi2(this, interfaceC4174fU);
        }
        Object obj = c8794wi2.T;
        XU xu = XU.O;
        int i2 = c8794wi2.V;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c8794wi2.S;
                mayaAccessibilityService = c8794wi2.R;
                Gg3.i(obj);
            } else if (i2 == 2) {
                Gg3.i(obj);
                c8794wi2.V = 3;
                if (R03.b(700L, c8794wi2) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return ug2;
        }
        Gg3.i(obj);
        AccessibilityNodeInfo accessibilityNodeInfoH = h(mayaAccessibilityService, c3973ei2, c3973ei2.g);
        if (accessibilityNodeInfoH == null) {
            return ug2;
        }
        mayaAccessibilityService.h(accessibilityNodeInfoH);
        c8794wi2.R = mayaAccessibilityService;
        c8794wi2.S = str;
        c8794wi2.V = 1;
        if (R03.b(700L, c8794wi2) == xu) {
            return xu;
        }
        AccessibilityNodeInfo accessibilityNodeInfoR = mayaAccessibilityService.r();
        if (accessibilityNodeInfoR == null) {
            return ug2;
        }
        c8794wi2.R = null;
        c8794wi2.S = null;
        c8794wi2.V = 2;
        if (mayaAccessibilityService.R(accessibilityNodeInfoR, str, c8794wi2) == xu) {
            return xu;
        }
        c8794wi2.V = 3;
        if (R03.b(700L, c8794wi2) == xu) {
            return xu;
        }
        return ug2;
    }
}
