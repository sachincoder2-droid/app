package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: qq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7220qq2 {
    public final Context a;
    public final R82 b;
    public final boolean c;
    public final String d;
    public final long e = SystemClock.elapsedRealtime();
    public EnumC0277Cq2 f;
    public EnumC0277Cq2 g;
    public EnumC0277Cq2 h;
    public EnumC0277Cq2 i;
    public String j;
    public String k;
    public boolean l;
    public boolean m;

    public C7220qq2(Context context, R82 r82, boolean z, String str) {
        this.a = context;
        this.b = r82;
        this.c = z;
        this.d = str;
        EnumC0277Cq2 enumC0277Cq2 = EnumC0277Cq2.Q;
        this.f = enumC0277Cq2;
        this.g = enumC0277Cq2;
        this.h = enumC0277Cq2;
        this.i = enumC0277Cq2;
        this.j = "none";
        this.k = "none";
    }

    public static final int b(C7220qq2 c7220qq2, AccessibilityNodeInfo accessibilityNodeInfo) {
        List list = T82.a;
        CharSequence text = accessibilityNodeInfo.getText();
        String string = text != null ? text.toString() : null;
        R82 r82 = c7220qq2.b;
        int iE = T82.e(string, r82);
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        List listI = AbstractC6820pM.i(Integer.valueOf(iE), Integer.valueOf(T82.e(contentDescription != null ? contentDescription.toString() : null, r82)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (((Number) obj).intValue() >= 0) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) AbstractC6552oM.Y(arrayList);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a2 -> B:33:0x00a5). Please report as a decompilation issue!!! */
    public final Enum a(long j, InterfaceC4174fU interfaceC4174fU) {
        C5344jq2 c5344jq2;
        long jElapsedRealtime;
        C7220qq2 c7220qq2;
        EnumC0277Cq2 enumC0277Cq2;
        if (interfaceC4174fU instanceof C5344jq2) {
            c5344jq2 = (C5344jq2) interfaceC4174fU;
            int i = c5344jq2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5344jq2.V = i - Integer.MIN_VALUE;
            } else {
                c5344jq2 = new C5344jq2(this, interfaceC4174fU);
            }
        } else {
            c5344jq2 = new C5344jq2(this, interfaceC4174fU);
        }
        Object objH = c5344jq2.T;
        XU xu = XU.O;
        int i2 = c5344jq2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                jElapsedRealtime = c5344jq2.S;
                c7220qq2 = c5344jq2.R;
                Gg3.i(objH);
            } else if (i2 == 2) {
                jElapsedRealtime = c5344jq2.S;
                c7220qq2 = c5344jq2.R;
                Gg3.i(objH);
                Context context = c7220qq2.a;
                c5344jq2.R = c7220qq2;
                c5344jq2.S = jElapsedRealtime;
                c5344jq2.V = 3;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0797Hq2(context, c7220qq2.b, null), c5344jq2);
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jElapsedRealtime = c5344jq2.S;
                c7220qq2 = c5344jq2.R;
                Gg3.i(objH);
            }
            enumC0277Cq2 = (EnumC0277Cq2) objH;
            if (!enumC0277Cq2.a(c7220qq2.c) || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                if (enumC0277Cq2 != EnumC0277Cq2.Q) {
                    c7220qq2.h = enumC0277Cq2;
                }
                return enumC0277Cq2;
            }
            c5344jq2.R = c7220qq2;
            c5344jq2.S = jElapsedRealtime;
            c5344jq2.V = 2;
            if (R03.b(200L, c5344jq2) == xu) {
                return xu;
            }
            Context context2 = c7220qq2.a;
            c5344jq2.R = c7220qq2;
            c5344jq2.S = jElapsedRealtime;
            c5344jq2.V = 3;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0797Hq2(context2, c7220qq2.b, null), c5344jq2);
            if (objH == xu) {
                return xu;
            }
            enumC0277Cq2 = (EnumC0277Cq2) objH;
            if (enumC0277Cq2.a(c7220qq2.c)) {
            }
            if (enumC0277Cq2 != EnumC0277Cq2.Q) {
                c7220qq2.h = enumC0277Cq2;
            }
            return enumC0277Cq2;
        }
        Gg3.i(objH);
        jElapsedRealtime = j + SystemClock.elapsedRealtime();
        c5344jq2.R = this;
        c5344jq2.S = jElapsedRealtime;
        c5344jq2.V = 1;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0797Hq2(this.a, this.b, null), c5344jq2);
        if (objH == xu) {
            return xu;
        }
        c7220qq2 = this;
        enumC0277Cq2 = (EnumC0277Cq2) objH;
        if (enumC0277Cq2.a(c7220qq2.c)) {
        }
        if (enumC0277Cq2 != EnumC0277Cq2.Q) {
            c7220qq2.h = enumC0277Cq2;
        }
        return enumC0277Cq2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0095 -> B:37:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(com.getmaya.android.automation.MayaAccessibilityService r9, boolean r10, java.lang.String r11, int r12, defpackage.AbstractC0069Aq2 r13, defpackage.InterfaceC4174fU r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof defpackage.C5612kq2
            if (r0 == 0) goto L13
            r0 = r14
            kq2 r0 = (defpackage.C5612kq2) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            kq2 r0 = new kq2
            r0.<init>(r8, r14)
        L18:
            java.lang.Object r14 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            int r9 = r0.U
            int r10 = r0.T
            Aq2 r11 = r0.S
            java.lang.Object r12 = r0.R
            com.getmaya.android.automation.MayaAccessibilityService r12 = (com.getmaya.android.automation.MayaAccessibilityService) r12
            defpackage.Gg3.i(r14)
            r13 = r11
            r7 = r12
            r12 = r10
            r10 = r7
            goto L98
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            java.lang.Object r9 = r0.R
            r13 = r9
            Aq2 r13 = (defpackage.AbstractC0069Aq2) r13
            defpackage.Gg3.i(r14)
            goto L9a
        L49:
            defpackage.Gg3.i(r14)
            boolean r14 = r13 instanceof defpackage.C8291uq2
            if (r14 != 0) goto L5d
            boolean r14 = r13 instanceof defpackage.C8023tq2
            if (r14 == 0) goto L5c
            r14 = r13
            tq2 r14 = (defpackage.C8023tq2) r14
            boolean r14 = r14.a
            if (r14 != 0) goto L5c
            goto L5d
        L5c:
            return r13
        L5d:
            defpackage.YZ1.b()
            if (r10 == 0) goto L6f
            sq2 r10 = defpackage.C7755sq2.a
            r0.R = r13
            r0.X = r4
            java.lang.Object r9 = defpackage.C7755sq2.a(r9, r0)
            if (r9 != r1) goto L9a
            return r1
        L6f:
            if (r11 == 0) goto L9a
            java.lang.String r10 = r9.k()
            boolean r10 = defpackage.AbstractC2894ag3.b(r10, r11)
            if (r10 != 0) goto L9a
            int r12 = r12 + r4
            r10 = 0
            r7 = r10
            r10 = r9
            r9 = r7
        L80:
            if (r9 >= r12) goto L9a
            r10.performGlobalAction(r4)
            r0.R = r10
            r0.S = r13
            r0.T = r12
            r0.U = r9
            r0.X = r3
            r5 = 250(0xfa, double:1.235E-321)
            java.lang.Object r11 = defpackage.R03.b(r5, r0)
            if (r11 != r1) goto L98
            return r1
        L98:
            int r9 = r9 + r4
            goto L80
        L9a:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7220qq2.c(com.getmaya.android.automation.MayaAccessibilityService, boolean, java.lang.String, int, Aq2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0258  */
    /* JADX WARN: Code duplicated, block: B:103:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x029f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x02d9 A[PHI: r3
  0x02d9: PHI (r3v40 java.lang.Object) = (r3v39 java.lang.Object), (r3v1 java.lang.Object) binds: [B:119:0x02d6, B:19:0x009e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x02da  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:129:0x030e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0325 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x0330 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x0332  */
    /* JADX WARN: Code duplicated, block: B:145:0x0355 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x0356  */
    /* JADX WARN: Code duplicated, block: B:149:0x036c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0374  */
    /* JADX WARN: Code duplicated, block: B:153:0x037d  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x03a5 A[PHI: r3
  0x03a5: PHI (r3v65 java.lang.Object) = (r3v63 java.lang.Object), (r3v1 java.lang.Object) binds: [B:155:0x03a2, B:16:0x006c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:158:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:160:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x03be  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:170:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x03de  */
    /* JADX WARN: Code duplicated, block: B:189:0x0408  */
    /* JADX WARN: Code duplicated, block: B:191:0x0410  */
    /* JADX WARN: Code duplicated, block: B:194:0x0416  */
    /* JADX WARN: Code duplicated, block: B:196:0x041e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0421  */
    /* JADX WARN: Code duplicated, block: B:200:0x0440 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:201:0x0441  */
    /* JADX WARN: Code duplicated, block: B:204:0x0449  */
    /* JADX WARN: Code duplicated, block: B:210:0x045b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x0475  */
    /* JADX WARN: Code duplicated, block: B:217:0x048e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:218:0x048f  */
    /* JADX WARN: Code duplicated, block: B:223:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:225:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:226:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:229:0x04bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:236:0x04e3 A[PHI: r3
  0x04e3: PHI (r3v69 java.lang.Object) = (r3v68 java.lang.Object), (r3v1 java.lang.Object) binds: [B:234:0x04e0, B:12:0x0039] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:237:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x032b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x020d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[LOOP:2: B:82:0x021d->B:253:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x015f  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0212  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0219  */
    /* JADX WARN: Code duplicated, block: B:84:0x0223  */
    /* JADX WARN: Code duplicated, block: B:87:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0231  */
    /* JADX WARN: Code duplicated, block: B:89:0x0238  */
    /* JADX WARN: Code duplicated, block: B:92:0x0242  */
    /* JADX WARN: Code duplicated, block: B:97:0x0253  */
    /* JADX WARN: Code duplicated, block: B:99:0x0256 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x018b -> B:50:0x018e). Please report as a decompilation issue!!! */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, C0381Dq2 c0381Dq2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C5880lq2 c5880lq2;
        String strK;
        long jElapsedRealtime;
        String str;
        C7220qq2 c7220qq2;
        C7220qq2 c7220qq3;
        C7220qq2 c7220qq4;
        String str2;
        C7220qq2 c7220qq5;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z2;
        String str3;
        String str4;
        long j;
        Object objE;
        MayaAccessibilityService mayaAccessibilityService3;
        int i;
        String str5;
        List list;
        Iterator it;
        Object next;
        C5077iq2 c5077iq2;
        C5077iq2 c5077iq3;
        MayaAccessibilityService mayaAccessibilityService4;
        String str6;
        C7220qq2 c7220qq6;
        String str7;
        C7220qq2 c7220qq7;
        Iterator it2;
        Object next2;
        Iterator it3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        EnumC0277Cq2 enumC0277Cq2;
        Enum enumA;
        int i2;
        String str8;
        C7220qq2 c7220qq8;
        String str9;
        C7220qq2 c7220qq9;
        Enum enumG;
        C5880lq2 c5880lq3;
        boolean z3;
        C7220qq2 c7220qq10;
        C5077iq2 c5077iq4;
        Iterator it4;
        Object next3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        EnumC0277Cq2 enumC0277Cq3;
        EnumC0277Cq2 enumC0277Cq4;
        boolean z4;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        EnumC0277Cq2 enumC0277Cq2F;
        EnumC0277Cq2 enumC0277Cq5;
        String str10;
        C7220qq2 c7220qq11;
        EnumC0277Cq2 enumC0277Cq6;
        boolean z5;
        EnumC0277Cq2 enumC0277Cq7;
        boolean z6;
        String str11;
        AbstractC0069Aq2 c8023tq2;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        boolean z7;
        C7220qq2 c7220qq12;
        String str12;
        MayaAccessibilityService mayaAccessibilityService5;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        String str13;
        MayaAccessibilityService mayaAccessibilityService6;
        boolean z8;
        EnumC0277Cq2 enumC0277Cq8;
        EnumC0277Cq2 enumC0277Cq9;
        String str14;
        AbstractC0069Aq2 c9631zq2;
        MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService;
        boolean z9 = z;
        if (interfaceC4174fU instanceof C5880lq2) {
            c5880lq2 = (C5880lq2) interfaceC4174fU;
            int i4 = c5880lq2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5880lq2.b0 = i4 - Integer.MIN_VALUE;
            } else {
                c5880lq2 = new C5880lq2(this, interfaceC4174fU);
            }
        } else {
            c5880lq2 = new C5880lq2(this, interfaceC4174fU);
        }
        Object objE2 = c5880lq2.Z;
        XU xu = XU.O;
        int i5 = c5880lq2.b0;
        EnumC0277Cq2 enumC0277Cq10 = EnumC0277Cq2.Q;
        String str15 = "row";
        switch (i5) {
            case 0:
                Gg3.i(objE2);
                YZ1.b();
                strK = mayaAccessibilityService.k();
                String strL = mayaAccessibilityService.L();
                boolean zPerformGlobalAction = z9 ? mayaAccessibilityService7.performGlobalAction(5) : C7755sq2.d(mayaAccessibilityService, c0381Dq2);
                this.m = zPerformGlobalAction;
                if (!zPerformGlobalAction) {
                    return null;
                }
                if (z9) {
                    c5880lq2.R = this;
                    c5880lq2.S = mayaAccessibilityService7;
                    c5880lq2.T = strK;
                    c5880lq2.W = z9;
                    c5880lq2.b0 = 1;
                    if (R03.b(700L, c5880lq2) == xu) {
                        return xu;
                    }
                    c7220qq3 = this;
                    c7220qq4 = c7220qq3;
                    str2 = "row";
                    if (z9) {
                        j = 1600;
                    } else {
                        j = 3200;
                    }
                    long j2 = j;
                    c5880lq2.R = c7220qq4;
                    c5880lq2.S = mayaAccessibilityService7;
                    c5880lq2.T = strK;
                    c5880lq2.W = z9;
                    c5880lq2.Y = 0;
                    c5880lq2.b0 = 4;
                    objE = c7220qq4.e(mayaAccessibilityService7, z9, j2, false, c5880lq2);
                    if (objE == xu) {
                        return xu;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService7;
                    i = 0;
                    str5 = strK;
                    objE2 = objE;
                    list = (List) objE2;
                    c7220qq4.getClass();
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            accessibilityNodeInfo = ((C5077iq2) next).b;
                            if (accessibilityNodeInfo != null) {
                                List list2 = AbstractC0485Eq2.a;
                                enumC0277Cq2 = c7220qq4.h;
                                C7755sq2 c7755sq2 = C7755sq2.a;
                                EnumC0277Cq2 enumC0277Cq2F2 = C7755sq2.f(accessibilityNodeInfo);
                                if (enumC0277Cq2 != enumC0277Cq10 || enumC0277Cq2F2 == enumC0277Cq10 || enumC0277Cq2 == enumC0277Cq2F2) {
                                }
                            }
                        } else {
                            next = null;
                        }
                    }
                    c5077iq2 = (C5077iq2) next;
                    if (c5077iq2 != null) {
                        c5077iq3 = c5077iq2;
                    } else if (!list.isEmpty()) {
                        it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((C5077iq2) it3.next()).b != null) {
                                    c5077iq3 = null;
                                }
                            } else if (z9) {
                                c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                            } else {
                                it2 = list.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    c5077iq3 = (C5077iq2) next2;
                                } while (((C5077iq2) next2).c == null);
                                c5077iq3 = (C5077iq2) next2;
                            }
                        }
                    } else if (z9) {
                        c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                    } else {
                        it2 = list.iterator();
                        do {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                            } else {
                                next2 = null;
                            }
                            c5077iq3 = (C5077iq2) next2;
                        } while (((C5077iq2) next2).c == null);
                        c5077iq3 = (C5077iq2) next2;
                    }
                    if (c5077iq3 == null) {
                        return null;
                    }
                    if (c5077iq3.b == null || z9) {
                        str15 = str2;
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        C7220qq2 c7220qq13 = c7220qq4;
                        str6 = str5;
                        c7220qq6 = c7220qq13;
                    } else {
                        str15 = str2;
                        c7220qq4.k = str15;
                        if (!mayaAccessibilityService3.h(c5077iq3.c)) {
                            c7220qq4.k = "refused";
                            return null;
                        }
                        c7220qq4.l = true;
                        c5880lq2.R = c7220qq4;
                        c5880lq2.S = mayaAccessibilityService3;
                        c5880lq2.T = str5;
                        c5880lq2.W = z9;
                        c5880lq2.Y = i;
                        c5880lq2.b0 = 5;
                        if (R03.b(900L, c5880lq2) == xu) {
                            return xu;
                        }
                        str7 = str5;
                        c7220qq7 = c7220qq4;
                        c5880lq2.R = c7220qq7;
                        c5880lq2.S = mayaAccessibilityService3;
                        c5880lq2.T = str7;
                        c5880lq2.U = c7220qq7;
                        c5880lq2.W = z9;
                        c5880lq2.Y = i;
                        c5880lq2.b0 = 6;
                        enumA = c7220qq7.a(1200L, c5880lq2);
                        if (enumA == xu) {
                            return xu;
                        }
                        i2 = i;
                        str8 = str7;
                        c7220qq8 = c7220qq7;
                        objE2 = enumA;
                        c7220qq7.g = (EnumC0277Cq2) objE2;
                        if (c7220qq8.g.a(c7220qq8.c)) {
                            C8291uq2 c8291uq2 = new C8291uq2(c7220qq8.j);
                            c5880lq2.R = null;
                            c5880lq2.S = null;
                            c5880lq2.T = null;
                            c5880lq2.U = null;
                            c5880lq2.b0 = 7;
                            objE2 = c7220qq8.c(mayaAccessibilityService3, z9, str8, i2, c8291uq2, c5880lq2);
                            if (objE2 == xu) {
                                return xu;
                            }
                            return objE2;
                        }
                        c5880lq2.R = c7220qq8;
                        c5880lq2.S = mayaAccessibilityService3;
                        c5880lq2.T = str8;
                        c5880lq2.U = null;
                        c5880lq2.W = z9;
                        c5880lq2.Y = 1;
                        c5880lq2.b0 = 8;
                        objE2 = c7220qq8.e(mayaAccessibilityService3, z9, 2500L, true, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        str9 = str8;
                        c7220qq9 = c7220qq8;
                        i = 1;
                        it4 = ((List) objE2).iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next3 = it4.next();
                                accessibilityNodeInfo2 = ((C5077iq2) next3).b;
                                if (accessibilityNodeInfo2 != null) {
                                    List list3 = AbstractC0485Eq2.a;
                                    enumC0277Cq3 = c7220qq9.h;
                                    C7755sq2 c7755sq3 = C7755sq2.a;
                                    EnumC0277Cq2 enumC0277Cq2F3 = C7755sq2.f(accessibilityNodeInfo2);
                                    if (enumC0277Cq3 != enumC0277Cq10 || enumC0277Cq2F3 == enumC0277Cq10 || enumC0277Cq3 == enumC0277Cq2F3) {
                                    }
                                }
                            } else {
                                next3 = null;
                            }
                        }
                        c5077iq3 = (C5077iq2) next3;
                        if (c5077iq3 == null) {
                            return null;
                        }
                        str6 = str9;
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        c7220qq6 = c7220qq9;
                    }
                    c5880lq2.R = c7220qq6;
                    c5880lq2.S = mayaAccessibilityService4;
                    c5880lq2.T = str6;
                    c5880lq2.U = c5077iq3;
                    c5880lq2.V = c7220qq6;
                    c5880lq2.W = z9;
                    c5880lq2.Y = i;
                    c5880lq2.b0 = 9;
                    enumG = c7220qq6.g(c5880lq2);
                    if (enumG == xu) {
                        return xu;
                    }
                    c5880lq3 = c5880lq2;
                    z3 = z9;
                    c7220qq10 = c7220qq6;
                    c5077iq4 = c5077iq3;
                    objE2 = enumG;
                    c7220qq6.g = (EnumC0277Cq2) objE2;
                    enumC0277Cq4 = c7220qq10.g;
                    z4 = c7220qq10.c;
                    if (enumC0277Cq4.a(z4)) {
                        List list4 = AbstractC0485Eq2.a;
                        z6 = c7220qq10.l;
                        str11 = c7220qq10.j;
                        if (z6) {
                            c8023tq2 = new C8291uq2(str11);
                        } else {
                            c8023tq2 = new C8023tq2(false);
                        }
                        AbstractC0069Aq2 abstractC0069Aq2 = c8023tq2;
                        c5880lq3.R = null;
                        c5880lq3.S = null;
                        c5880lq3.T = null;
                        c5880lq3.U = null;
                        c5880lq3.V = null;
                        c5880lq3.b0 = 10;
                        objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq2, c5880lq3);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                    if (c7220qq10.l) {
                        List list5 = AbstractC0485Eq2.a;
                        enumC0277Cq7 = c7220qq10.f;
                        EnumC0277Cq2 enumC0277Cq11 = c7220qq10.g;
                        if (enumC0277Cq7 != enumC0277Cq10 && enumC0277Cq11 == enumC0277Cq10) {
                            return new C9631zq2(enumC0277Cq10);
                        }
                    }
                    accessibilityNodeInfo3 = c5077iq4.b;
                    if (accessibilityNodeInfo3 == null) {
                        accessibilityNodeInfo4 = c5077iq4.c;
                        if (accessibilityNodeInfo4 == null) {
                            accessibilityNodeInfo4 = c5077iq4.a;
                        }
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo3;
                    }
                    C7755sq2 c7755sq4 = C7755sq2.a;
                    enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                    c7220qq10.i = enumC0277Cq2F;
                    List list6 = AbstractC0485Eq2.a;
                    enumC0277Cq5 = c7220qq10.h;
                    if (enumC0277Cq5 == enumC0277Cq10 && enumC0277Cq2F != enumC0277Cq10 && enumC0277Cq5 != enumC0277Cq2F) {
                        return null;
                    }
                    if (enumC0277Cq5 != enumC0277Cq10 && enumC0277Cq2F.a(z4)) {
                        if (z3) {
                            c5880lq3.R = null;
                            c5880lq3.S = null;
                            c5880lq3.T = null;
                            c5880lq3.U = null;
                            c5880lq3.V = null;
                            c5880lq3.b0 = 11;
                            if (C7755sq2.a(mayaAccessibilityService4, c5880lq3) == xu) {
                                return xu;
                            }
                        }
                        return new C8023tq2(true);
                    }
                    if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                        c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                        return null;
                    }
                    if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                        str10 = "row+switch";
                    } else {
                        str10 = "switch";
                    }
                    c7220qq10.k = str10;
                    c7220qq10.l = true;
                    c5880lq3.R = c7220qq10;
                    c5880lq3.S = mayaAccessibilityService4;
                    c5880lq3.T = str6;
                    c5880lq3.U = c5077iq4;
                    c5880lq3.V = enumC0277Cq2F;
                    c5880lq3.W = z3;
                    c5880lq3.Y = i;
                    c5880lq3.b0 = 12;
                    if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                        return xu;
                    }
                    c7220qq11 = c7220qq10;
                    enumC0277Cq6 = enumC0277Cq2F;
                    z5 = z3;
                    c5880lq2 = c5880lq3;
                    accessibilityNodeInfo5 = c5077iq4.b;
                    if (accessibilityNodeInfo5 != null && (accessibilityNodeInfo6 = c5077iq4.c) != null && !accessibilityNodeInfo6.equals(accessibilityNodeInfo5)) {
                        List list7 = AbstractC0485Eq2.a;
                        EnumC0277Cq2 enumC0277Cq12 = c7220qq11.i;
                        EnumC0277Cq2 enumC0277Cq13 = c7220qq11.g;
                        if (enumC0277Cq6 != enumC0277Cq10 && enumC0277Cq12 == enumC0277Cq6 && !enumC0277Cq13.a(c7220qq11.c)) {
                            c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                            if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                                c5880lq2.R = c7220qq11;
                                c5880lq2.S = mayaAccessibilityService4;
                                c5880lq2.T = str6;
                                c5880lq2.U = null;
                                c5880lq2.V = null;
                                c5880lq2.W = z5;
                                c5880lq2.Y = i;
                                c5880lq2.b0 = 13;
                                if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                    return xu;
                                }
                                str13 = str6;
                                mayaAccessibilityService6 = mayaAccessibilityService4;
                                i3 = i;
                                z7 = z5;
                                str12 = str13;
                                mayaAccessibilityService5 = mayaAccessibilityService6;
                                c7220qq12 = c7220qq11;
                            }
                            List list8 = AbstractC0485Eq2.a;
                            z8 = c7220qq12.c;
                            enumC0277Cq8 = c7220qq12.g;
                            enumC0277Cq9 = c7220qq12.i;
                            str14 = c7220qq12.j;
                            if (enumC0277Cq8.a(z8)) {
                                c9631zq2 = new C8291uq2(str14);
                            } else if (enumC0277Cq8 != enumC0277Cq10 && enumC0277Cq9.a(z8)) {
                                c9631zq2 = C9363yq2.c;
                            } else if (enumC0277Cq8 == enumC0277Cq10 || enumC0277Cq9 != enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = C9363yq2.b;
                            }
                            AbstractC0069Aq2 abstractC0069Aq3 = c9631zq2;
                            c5880lq2.R = null;
                            c5880lq2.S = null;
                            c5880lq2.T = null;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.b0 = 14;
                            objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq3, c5880lq2);
                            if (objE2 == xu) {
                                return xu;
                            }
                            return objE2;
                        }
                    }
                    z7 = z5;
                    c7220qq12 = c7220qq11;
                    str12 = str6;
                    mayaAccessibilityService5 = mayaAccessibilityService4;
                    i3 = i;
                    List list9 = AbstractC0485Eq2.a;
                    z8 = c7220qq12.c;
                    enumC0277Cq8 = c7220qq12.g;
                    enumC0277Cq9 = c7220qq12.i;
                    str14 = c7220qq12.j;
                    if (enumC0277Cq8.a(z8)) {
                        c9631zq2 = new C8291uq2(str14);
                    } else if (enumC0277Cq8 != enumC0277Cq10) {
                        if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                    } else if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                    AbstractC0069Aq2 abstractC0069Aq4 = c9631zq2;
                    c5880lq2.R = null;
                    c5880lq2.S = null;
                    c5880lq2.T = null;
                    c5880lq2.U = null;
                    c5880lq2.V = null;
                    c5880lq2.b0 = 14;
                    objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq4, c5880lq2);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() + 2500;
                str = strL;
                c7220qq2 = this;
                if (SystemClock.elapsedRealtime() < jElapsedRealtime || !AbstractC2894ag3.b(mayaAccessibilityService7.k(), strK) || !mayaAccessibilityService7.L().equals(str)) {
                    str2 = str15;
                    c5880lq2.R = c7220qq2;
                    c5880lq2.S = mayaAccessibilityService7;
                    c5880lq2.T = strK;
                    c5880lq2.U = null;
                    c5880lq2.W = z9;
                    c5880lq2.b0 = 3;
                    if (R03.b(350L, c5880lq2) == xu) {
                        return xu;
                    }
                    c7220qq5 = c7220qq2;
                    mayaAccessibilityService2 = mayaAccessibilityService7;
                    z2 = z9;
                    str3 = strK;
                    strK = str3;
                    c7220qq4 = c7220qq5;
                    z9 = z2;
                    mayaAccessibilityService7 = mayaAccessibilityService2;
                    if (z9) {
                        j = 1600;
                    } else {
                        j = 3200;
                    }
                    long j3 = j;
                    c5880lq2.R = c7220qq4;
                    c5880lq2.S = mayaAccessibilityService7;
                    c5880lq2.T = strK;
                    c5880lq2.W = z9;
                    c5880lq2.Y = 0;
                    c5880lq2.b0 = 4;
                    objE = c7220qq4.e(mayaAccessibilityService7, z9, j3, false, c5880lq2);
                    if (objE == xu) {
                        return xu;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService7;
                    i = 0;
                    str5 = strK;
                    objE2 = objE;
                    list = (List) objE2;
                    c7220qq4.getClass();
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            accessibilityNodeInfo = ((C5077iq2) next).b;
                            if (accessibilityNodeInfo != null) {
                                List list10 = AbstractC0485Eq2.a;
                                enumC0277Cq2 = c7220qq4.h;
                                C7755sq2 c7755sq5 = C7755sq2.a;
                                EnumC0277Cq2 enumC0277Cq2F4 = C7755sq2.f(accessibilityNodeInfo);
                                if (enumC0277Cq2 != enumC0277Cq10) {
                                }
                            }
                        } else {
                            next = null;
                        }
                    }
                    c5077iq2 = (C5077iq2) next;
                    if (c5077iq2 != null) {
                        c5077iq3 = c5077iq2;
                    } else if (!list.isEmpty()) {
                        it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((C5077iq2) it3.next()).b != null) {
                                    c5077iq3 = null;
                                }
                            } else if (z9) {
                                c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                            } else {
                                it2 = list.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    c5077iq3 = (C5077iq2) next2;
                                } while (((C5077iq2) next2).c == null);
                                c5077iq3 = (C5077iq2) next2;
                            }
                        }
                    } else if (z9) {
                        c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                    } else {
                        it2 = list.iterator();
                        do {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                            } else {
                                next2 = null;
                            }
                            c5077iq3 = (C5077iq2) next2;
                        } while (((C5077iq2) next2).c == null);
                        c5077iq3 = (C5077iq2) next2;
                    }
                    if (c5077iq3 == null) {
                        return null;
                    }
                    if (c5077iq3.b == null) {
                    }
                    str15 = str2;
                    mayaAccessibilityService4 = mayaAccessibilityService3;
                    C7220qq2 c7220qq14 = c7220qq4;
                    str6 = str5;
                    c7220qq6 = c7220qq14;
                    c5880lq2.R = c7220qq6;
                    c5880lq2.S = mayaAccessibilityService4;
                    c5880lq2.T = str6;
                    c5880lq2.U = c5077iq3;
                    c5880lq2.V = c7220qq6;
                    c5880lq2.W = z9;
                    c5880lq2.Y = i;
                    c5880lq2.b0 = 9;
                    enumG = c7220qq6.g(c5880lq2);
                    if (enumG == xu) {
                        return xu;
                    }
                    c5880lq3 = c5880lq2;
                    z3 = z9;
                    c7220qq10 = c7220qq6;
                    c5077iq4 = c5077iq3;
                    objE2 = enumG;
                    c7220qq6.g = (EnumC0277Cq2) objE2;
                    enumC0277Cq4 = c7220qq10.g;
                    z4 = c7220qq10.c;
                    if (enumC0277Cq4.a(z4)) {
                        List list11 = AbstractC0485Eq2.a;
                        z6 = c7220qq10.l;
                        str11 = c7220qq10.j;
                        if (z6) {
                            c8023tq2 = new C8291uq2(str11);
                        } else {
                            c8023tq2 = new C8023tq2(false);
                        }
                        AbstractC0069Aq2 abstractC0069Aq5 = c8023tq2;
                        c5880lq3.R = null;
                        c5880lq3.S = null;
                        c5880lq3.T = null;
                        c5880lq3.U = null;
                        c5880lq3.V = null;
                        c5880lq3.b0 = 10;
                        objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq5, c5880lq3);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                    if (c7220qq10.l) {
                        List list12 = AbstractC0485Eq2.a;
                        enumC0277Cq7 = c7220qq10.f;
                        EnumC0277Cq2 enumC0277Cq14 = c7220qq10.g;
                        if (enumC0277Cq7 != enumC0277Cq10) {
                            return new C9631zq2(enumC0277Cq10);
                        }
                    }
                    accessibilityNodeInfo3 = c5077iq4.b;
                    if (accessibilityNodeInfo3 == null) {
                        accessibilityNodeInfo4 = c5077iq4.c;
                        if (accessibilityNodeInfo4 == null) {
                            accessibilityNodeInfo4 = c5077iq4.a;
                        }
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo3;
                    }
                    C7755sq2 c7755sq6 = C7755sq2.a;
                    enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                    c7220qq10.i = enumC0277Cq2F;
                    List list13 = AbstractC0485Eq2.a;
                    enumC0277Cq5 = c7220qq10.h;
                    if (enumC0277Cq5 == enumC0277Cq10) {
                    }
                    if (enumC0277Cq5 != enumC0277Cq10) {
                    }
                    if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                        c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                        return null;
                    }
                    if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                        str10 = "row+switch";
                    } else {
                        str10 = "switch";
                    }
                    c7220qq10.k = str10;
                    c7220qq10.l = true;
                    c5880lq3.R = c7220qq10;
                    c5880lq3.S = mayaAccessibilityService4;
                    c5880lq3.T = str6;
                    c5880lq3.U = c5077iq4;
                    c5880lq3.V = enumC0277Cq2F;
                    c5880lq3.W = z3;
                    c5880lq3.Y = i;
                    c5880lq3.b0 = 12;
                    if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                        return xu;
                    }
                    c7220qq11 = c7220qq10;
                    enumC0277Cq6 = enumC0277Cq2F;
                    z5 = z3;
                    c5880lq2 = c5880lq3;
                    accessibilityNodeInfo5 = c5077iq4.b;
                    if (accessibilityNodeInfo5 != null) {
                        List list14 = AbstractC0485Eq2.a;
                        EnumC0277Cq2 enumC0277Cq15 = c7220qq11.i;
                        EnumC0277Cq2 enumC0277Cq16 = c7220qq11.g;
                        if (enumC0277Cq6 != enumC0277Cq10) {
                            c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                            if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                                c5880lq2.R = c7220qq11;
                                c5880lq2.S = mayaAccessibilityService4;
                                c5880lq2.T = str6;
                                c5880lq2.U = null;
                                c5880lq2.V = null;
                                c5880lq2.W = z5;
                                c5880lq2.Y = i;
                                c5880lq2.b0 = 13;
                                if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                    return xu;
                                }
                                str13 = str6;
                                mayaAccessibilityService6 = mayaAccessibilityService4;
                                i3 = i;
                                z7 = z5;
                                str12 = str13;
                                mayaAccessibilityService5 = mayaAccessibilityService6;
                                c7220qq12 = c7220qq11;
                            }
                            List list15 = AbstractC0485Eq2.a;
                            z8 = c7220qq12.c;
                            enumC0277Cq8 = c7220qq12.g;
                            enumC0277Cq9 = c7220qq12.i;
                            str14 = c7220qq12.j;
                            if (enumC0277Cq8.a(z8)) {
                                c9631zq2 = new C8291uq2(str14);
                            } else if (enumC0277Cq8 != enumC0277Cq10) {
                                if (enumC0277Cq8 == enumC0277Cq10) {
                                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                                } else {
                                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                                }
                            } else if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                            AbstractC0069Aq2 abstractC0069Aq6 = c9631zq2;
                            c5880lq2.R = null;
                            c5880lq2.S = null;
                            c5880lq2.T = null;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.b0 = 14;
                            objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq6, c5880lq2);
                            if (objE2 == xu) {
                                return xu;
                            }
                            return objE2;
                        }
                    }
                    z7 = z5;
                    c7220qq12 = c7220qq11;
                    str12 = str6;
                    mayaAccessibilityService5 = mayaAccessibilityService4;
                    i3 = i;
                    List list16 = AbstractC0485Eq2.a;
                    z8 = c7220qq12.c;
                    enumC0277Cq8 = c7220qq12.g;
                    enumC0277Cq9 = c7220qq12.i;
                    str14 = c7220qq12.j;
                    if (enumC0277Cq8.a(z8)) {
                        c9631zq2 = new C8291uq2(str14);
                    } else if (enumC0277Cq8 != enumC0277Cq10) {
                        if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                    } else if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                    AbstractC0069Aq2 abstractC0069Aq7 = c9631zq2;
                    c5880lq2.R = null;
                    c5880lq2.S = null;
                    c5880lq2.T = null;
                    c5880lq2.U = null;
                    c5880lq2.V = null;
                    c5880lq2.b0 = 14;
                    objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq7, c5880lq2);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                c5880lq2.R = c7220qq2;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.U = str;
                c5880lq2.W = z9;
                c5880lq2.X = jElapsedRealtime;
                c5880lq2.b0 = 2;
                str4 = str15;
                if (R03.b(150L, c5880lq2) == xu) {
                    return xu;
                }
                str15 = str4;
                if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                }
                str2 = str15;
                c5880lq2.R = c7220qq2;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.U = null;
                c5880lq2.W = z9;
                c5880lq2.b0 = 3;
                if (R03.b(350L, c5880lq2) == xu) {
                    return xu;
                }
                c7220qq5 = c7220qq2;
                mayaAccessibilityService2 = mayaAccessibilityService7;
                z2 = z9;
                str3 = strK;
                strK = str3;
                c7220qq4 = c7220qq5;
                z9 = z2;
                mayaAccessibilityService7 = mayaAccessibilityService2;
                if (z9) {
                    j = 1600;
                } else {
                    j = 3200;
                }
                long j4 = j;
                c5880lq2.R = c7220qq4;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.W = z9;
                c5880lq2.Y = 0;
                c5880lq2.b0 = 4;
                objE = c7220qq4.e(mayaAccessibilityService7, z9, j4, false, c5880lq2);
                if (objE == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService7;
                i = 0;
                str5 = strK;
                objE2 = objE;
                list = (List) objE2;
                c7220qq4.getClass();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        accessibilityNodeInfo = ((C5077iq2) next).b;
                        if (accessibilityNodeInfo != null) {
                            List list17 = AbstractC0485Eq2.a;
                            enumC0277Cq2 = c7220qq4.h;
                            C7755sq2 c7755sq7 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F5 = C7755sq2.f(accessibilityNodeInfo);
                            if (enumC0277Cq2 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                c5077iq2 = (C5077iq2) next;
                if (c5077iq2 != null) {
                    c5077iq3 = c5077iq2;
                } else if (!list.isEmpty()) {
                    it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((C5077iq2) it3.next()).b != null) {
                                c5077iq3 = null;
                            }
                        } else if (z9) {
                            c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                        } else {
                            it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                } else {
                                    next2 = null;
                                }
                                c5077iq3 = (C5077iq2) next2;
                            } while (((C5077iq2) next2).c == null);
                            c5077iq3 = (C5077iq2) next2;
                        }
                    }
                } else if (z9) {
                    c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                } else {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                        } else {
                            next2 = null;
                        }
                        c5077iq3 = (C5077iq2) next2;
                    } while (((C5077iq2) next2).c == null);
                    c5077iq3 = (C5077iq2) next2;
                }
                if (c5077iq3 == null) {
                    return null;
                }
                if (c5077iq3.b == null) {
                }
                str15 = str2;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                C7220qq2 c7220qq15 = c7220qq4;
                str6 = str5;
                c7220qq6 = c7220qq15;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list18 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq8 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq8, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list19 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq17 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq8 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list110 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list111 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq18 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq19 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list112 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq9 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq9, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list113 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq10 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq10, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 1:
                boolean z10 = c5880lq2.W;
                String str16 = c5880lq2.T;
                MayaAccessibilityService mayaAccessibilityService8 = c5880lq2.S;
                c7220qq3 = c5880lq2.R;
                Gg3.i(objE2);
                strK = str16;
                z9 = z10;
                mayaAccessibilityService7 = mayaAccessibilityService8;
                c7220qq4 = c7220qq3;
                str2 = "row";
                if (z9) {
                    j = 1600;
                } else {
                    j = 3200;
                }
                long j5 = j;
                c5880lq2.R = c7220qq4;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.W = z9;
                c5880lq2.Y = 0;
                c5880lq2.b0 = 4;
                objE = c7220qq4.e(mayaAccessibilityService7, z9, j5, false, c5880lq2);
                if (objE == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService7;
                i = 0;
                str5 = strK;
                objE2 = objE;
                list = (List) objE2;
                c7220qq4.getClass();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        accessibilityNodeInfo = ((C5077iq2) next).b;
                        if (accessibilityNodeInfo != null) {
                            List list114 = AbstractC0485Eq2.a;
                            enumC0277Cq2 = c7220qq4.h;
                            C7755sq2 c7755sq9 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F6 = C7755sq2.f(accessibilityNodeInfo);
                            if (enumC0277Cq2 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                c5077iq2 = (C5077iq2) next;
                if (c5077iq2 != null) {
                    c5077iq3 = c5077iq2;
                } else if (!list.isEmpty()) {
                    it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((C5077iq2) it3.next()).b != null) {
                                c5077iq3 = null;
                            }
                        } else if (z9) {
                            c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                        } else {
                            it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                } else {
                                    next2 = null;
                                }
                                c5077iq3 = (C5077iq2) next2;
                            } while (((C5077iq2) next2).c == null);
                            c5077iq3 = (C5077iq2) next2;
                        }
                    }
                } else if (z9) {
                    c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                } else {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                        } else {
                            next2 = null;
                        }
                        c5077iq3 = (C5077iq2) next2;
                    } while (((C5077iq2) next2).c == null);
                    c5077iq3 = (C5077iq2) next2;
                }
                if (c5077iq3 == null) {
                    return null;
                }
                if (c5077iq3.b == null) {
                }
                str15 = str2;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                C7220qq2 c7220qq16 = c7220qq4;
                str6 = str5;
                c7220qq6 = c7220qq16;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list115 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq11 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq11, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list116 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq110 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq10 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list117 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list118 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq111 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq112 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list119 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq12 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq12, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list1110 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq13 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq13, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 2:
                long j6 = c5880lq2.X;
                boolean z11 = c5880lq2.W;
                str = (String) c5880lq2.U;
                String str17 = c5880lq2.T;
                MayaAccessibilityService mayaAccessibilityService9 = c5880lq2.S;
                C7220qq2 c7220qq17 = c5880lq2.R;
                Gg3.i(objE2);
                strK = str17;
                z9 = z11;
                c7220qq2 = c7220qq17;
                mayaAccessibilityService7 = mayaAccessibilityService9;
                jElapsedRealtime = j6;
                str4 = "row";
                str15 = str4;
                if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                    break;
                }
                str2 = str15;
                c5880lq2.R = c7220qq2;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.U = null;
                c5880lq2.W = z9;
                c5880lq2.b0 = 3;
                if (R03.b(350L, c5880lq2) == xu) {
                    return xu;
                }
                c7220qq5 = c7220qq2;
                mayaAccessibilityService2 = mayaAccessibilityService7;
                z2 = z9;
                str3 = strK;
                strK = str3;
                c7220qq4 = c7220qq5;
                z9 = z2;
                mayaAccessibilityService7 = mayaAccessibilityService2;
                if (z9) {
                    j = 1600;
                } else {
                    j = 3200;
                }
                long j7 = j;
                c5880lq2.R = c7220qq4;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.W = z9;
                c5880lq2.Y = 0;
                c5880lq2.b0 = 4;
                objE = c7220qq4.e(mayaAccessibilityService7, z9, j7, false, c5880lq2);
                if (objE == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService7;
                i = 0;
                str5 = strK;
                objE2 = objE;
                list = (List) objE2;
                c7220qq4.getClass();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        accessibilityNodeInfo = ((C5077iq2) next).b;
                        if (accessibilityNodeInfo != null) {
                            List list1111 = AbstractC0485Eq2.a;
                            enumC0277Cq2 = c7220qq4.h;
                            C7755sq2 c7755sq11 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F7 = C7755sq2.f(accessibilityNodeInfo);
                            if (enumC0277Cq2 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                c5077iq2 = (C5077iq2) next;
                if (c5077iq2 != null) {
                    c5077iq3 = c5077iq2;
                } else if (!list.isEmpty()) {
                    it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((C5077iq2) it3.next()).b != null) {
                                c5077iq3 = null;
                            }
                        } else if (z9) {
                            c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                        } else {
                            it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                } else {
                                    next2 = null;
                                }
                                c5077iq3 = (C5077iq2) next2;
                            } while (((C5077iq2) next2).c == null);
                            c5077iq3 = (C5077iq2) next2;
                        }
                    }
                } else if (z9) {
                    c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                } else {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                        } else {
                            next2 = null;
                        }
                        c5077iq3 = (C5077iq2) next2;
                    } while (((C5077iq2) next2).c == null);
                    c5077iq3 = (C5077iq2) next2;
                }
                if (c5077iq3 == null) {
                    return null;
                }
                if (c5077iq3.b == null) {
                }
                str15 = str2;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                C7220qq2 c7220qq18 = c7220qq4;
                str6 = str5;
                c7220qq6 = c7220qq18;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list1112 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq14 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq14, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list1113 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq113 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq12 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list1114 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list1115 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq114 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq115 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list1116 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq15 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq15, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list1117 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq16 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq16, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 3:
                z2 = c5880lq2.W;
                str3 = c5880lq2.T;
                mayaAccessibilityService2 = c5880lq2.S;
                c7220qq5 = c5880lq2.R;
                Gg3.i(objE2);
                str2 = "row";
                strK = str3;
                c7220qq4 = c7220qq5;
                z9 = z2;
                mayaAccessibilityService7 = mayaAccessibilityService2;
                if (z9) {
                    j = 1600;
                } else {
                    j = 3200;
                }
                long j8 = j;
                c5880lq2.R = c7220qq4;
                c5880lq2.S = mayaAccessibilityService7;
                c5880lq2.T = strK;
                c5880lq2.W = z9;
                c5880lq2.Y = 0;
                c5880lq2.b0 = 4;
                objE = c7220qq4.e(mayaAccessibilityService7, z9, j8, false, c5880lq2);
                if (objE == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService7;
                i = 0;
                str5 = strK;
                objE2 = objE;
                list = (List) objE2;
                c7220qq4.getClass();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        accessibilityNodeInfo = ((C5077iq2) next).b;
                        if (accessibilityNodeInfo != null) {
                            List list1118 = AbstractC0485Eq2.a;
                            enumC0277Cq2 = c7220qq4.h;
                            C7755sq2 c7755sq13 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F8 = C7755sq2.f(accessibilityNodeInfo);
                            if (enumC0277Cq2 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                c5077iq2 = (C5077iq2) next;
                if (c5077iq2 != null) {
                    c5077iq3 = c5077iq2;
                } else if (!list.isEmpty()) {
                    it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((C5077iq2) it3.next()).b != null) {
                                c5077iq3 = null;
                            }
                        } else if (z9) {
                            c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                        } else {
                            it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                } else {
                                    next2 = null;
                                }
                                c5077iq3 = (C5077iq2) next2;
                            } while (((C5077iq2) next2).c == null);
                            c5077iq3 = (C5077iq2) next2;
                        }
                    }
                } else if (z9) {
                    c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                } else {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                        } else {
                            next2 = null;
                        }
                        c5077iq3 = (C5077iq2) next2;
                    } while (((C5077iq2) next2).c == null);
                    c5077iq3 = (C5077iq2) next2;
                }
                if (c5077iq3 == null) {
                    return null;
                }
                if (c5077iq3.b == null) {
                }
                str15 = str2;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                C7220qq2 c7220qq19 = c7220qq4;
                str6 = str5;
                c7220qq6 = c7220qq19;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list1119 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq17 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq17, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list11110 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq116 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq14 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list11111 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list11112 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq117 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq118 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list11113 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq18 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq18, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list11114 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq19 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq19, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 4:
                i = c5880lq2.Y;
                z9 = c5880lq2.W;
                str5 = c5880lq2.T;
                mayaAccessibilityService3 = c5880lq2.S;
                c7220qq4 = c5880lq2.R;
                Gg3.i(objE2);
                str2 = "row";
                list = (List) objE2;
                c7220qq4.getClass();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        accessibilityNodeInfo = ((C5077iq2) next).b;
                        if (accessibilityNodeInfo != null) {
                            List list11115 = AbstractC0485Eq2.a;
                            enumC0277Cq2 = c7220qq4.h;
                            C7755sq2 c7755sq15 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F9 = C7755sq2.f(accessibilityNodeInfo);
                            if (enumC0277Cq2 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                c5077iq2 = (C5077iq2) next;
                if (c5077iq2 != null) {
                    c5077iq3 = c5077iq2;
                } else if (!list.isEmpty()) {
                    it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((C5077iq2) it3.next()).b != null) {
                                c5077iq3 = null;
                            }
                        } else if (z9) {
                            c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                        } else {
                            it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                } else {
                                    next2 = null;
                                }
                                c5077iq3 = (C5077iq2) next2;
                            } while (((C5077iq2) next2).c == null);
                            c5077iq3 = (C5077iq2) next2;
                        }
                    }
                } else if (z9) {
                    c5077iq3 = (C5077iq2) AbstractC6552oM.K(list);
                } else {
                    it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                        } else {
                            next2 = null;
                        }
                        c5077iq3 = (C5077iq2) next2;
                    } while (((C5077iq2) next2).c == null);
                    c5077iq3 = (C5077iq2) next2;
                }
                if (c5077iq3 == null) {
                    return null;
                }
                if (c5077iq3.b == null) {
                }
                str15 = str2;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                C7220qq2 c7220qq110 = c7220qq4;
                str6 = str5;
                c7220qq6 = c7220qq110;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list11116 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq110 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq110, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list11117 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq119 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq16 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list11118 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list11119 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq1110 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq1111 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list111110 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq111 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq111, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list111111 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq112 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq112, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 5:
                i = c5880lq2.Y;
                z9 = c5880lq2.W;
                String str18 = c5880lq2.T;
                mayaAccessibilityService3 = c5880lq2.S;
                C7220qq2 c7220qq20 = c5880lq2.R;
                Gg3.i(objE2);
                str7 = str18;
                c7220qq7 = c7220qq20;
                c5880lq2.R = c7220qq7;
                c5880lq2.S = mayaAccessibilityService3;
                c5880lq2.T = str7;
                c5880lq2.U = c7220qq7;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 6;
                enumA = c7220qq7.a(1200L, c5880lq2);
                if (enumA == xu) {
                    return xu;
                }
                i2 = i;
                str8 = str7;
                c7220qq8 = c7220qq7;
                objE2 = enumA;
                c7220qq7.g = (EnumC0277Cq2) objE2;
                if (c7220qq8.g.a(c7220qq8.c)) {
                    C8291uq2 c8291uq3 = new C8291uq2(c7220qq8.j);
                    c5880lq2.R = null;
                    c5880lq2.S = null;
                    c5880lq2.T = null;
                    c5880lq2.U = null;
                    c5880lq2.b0 = 7;
                    objE2 = c7220qq8.c(mayaAccessibilityService3, z9, str8, i2, c8291uq3, c5880lq2);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                c5880lq2.R = c7220qq8;
                c5880lq2.S = mayaAccessibilityService3;
                c5880lq2.T = str8;
                c5880lq2.U = null;
                c5880lq2.W = z9;
                c5880lq2.Y = 1;
                c5880lq2.b0 = 8;
                objE2 = c7220qq8.e(mayaAccessibilityService3, z9, 2500L, true, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                str9 = str8;
                c7220qq9 = c7220qq8;
                i = 1;
                it4 = ((List) objE2).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = it4.next();
                        accessibilityNodeInfo2 = ((C5077iq2) next3).b;
                        if (accessibilityNodeInfo2 != null) {
                            List list20 = AbstractC0485Eq2.a;
                            enumC0277Cq3 = c7220qq9.h;
                            C7755sq2 c7755sq17 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F10 = C7755sq2.f(accessibilityNodeInfo2);
                            if (enumC0277Cq3 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next3 = null;
                    }
                }
                c5077iq3 = (C5077iq2) next3;
                if (c5077iq3 == null) {
                    return null;
                }
                str6 = str9;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                c7220qq6 = c7220qq9;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list111112 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq113 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq113, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list111113 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq1112 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq18 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list111114 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list111115 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq1113 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq1114 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list111116 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq114 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq114, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list111117 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq115 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq115, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 6:
                int i6 = c5880lq2.Y;
                z9 = c5880lq2.W;
                c7220qq7 = (C7220qq2) c5880lq2.U;
                String str19 = c5880lq2.T;
                MayaAccessibilityService mayaAccessibilityService10 = c5880lq2.S;
                c7220qq8 = c5880lq2.R;
                Gg3.i(objE2);
                i2 = i6;
                str8 = str19;
                mayaAccessibilityService3 = mayaAccessibilityService10;
                c7220qq7.g = (EnumC0277Cq2) objE2;
                if (c7220qq8.g.a(c7220qq8.c)) {
                    C8291uq2 c8291uq4 = new C8291uq2(c7220qq8.j);
                    c5880lq2.R = null;
                    c5880lq2.S = null;
                    c5880lq2.T = null;
                    c5880lq2.U = null;
                    c5880lq2.b0 = 7;
                    objE2 = c7220qq8.c(mayaAccessibilityService3, z9, str8, i2, c8291uq4, c5880lq2);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                c5880lq2.R = c7220qq8;
                c5880lq2.S = mayaAccessibilityService3;
                c5880lq2.T = str8;
                c5880lq2.U = null;
                c5880lq2.W = z9;
                c5880lq2.Y = 1;
                c5880lq2.b0 = 8;
                objE2 = c7220qq8.e(mayaAccessibilityService3, z9, 2500L, true, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                str9 = str8;
                c7220qq9 = c7220qq8;
                i = 1;
                it4 = ((List) objE2).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = it4.next();
                        accessibilityNodeInfo2 = ((C5077iq2) next3).b;
                        if (accessibilityNodeInfo2 != null) {
                            List list21 = AbstractC0485Eq2.a;
                            enumC0277Cq3 = c7220qq9.h;
                            C7755sq2 c7755sq19 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F11 = C7755sq2.f(accessibilityNodeInfo2);
                            if (enumC0277Cq3 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next3 = null;
                    }
                }
                c5077iq3 = (C5077iq2) next3;
                if (c5077iq3 == null) {
                    return null;
                }
                str6 = str9;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                c7220qq6 = c7220qq9;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list111118 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq116 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq116, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list111119 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq1115 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq110 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list1111110 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list1111111 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq1116 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq1117 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list1111112 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq117 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq117, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list1111113 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq118 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq118, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 7:
                Gg3.i(objE2);
                return objE2;
            case 8:
                i = c5880lq2.Y;
                z9 = c5880lq2.W;
                str9 = c5880lq2.T;
                mayaAccessibilityService3 = c5880lq2.S;
                c7220qq9 = c5880lq2.R;
                Gg3.i(objE2);
                it4 = ((List) objE2).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = it4.next();
                        accessibilityNodeInfo2 = ((C5077iq2) next3).b;
                        if (accessibilityNodeInfo2 != null) {
                            List list22 = AbstractC0485Eq2.a;
                            enumC0277Cq3 = c7220qq9.h;
                            C7755sq2 c7755sq111 = C7755sq2.a;
                            EnumC0277Cq2 enumC0277Cq2F12 = C7755sq2.f(accessibilityNodeInfo2);
                            if (enumC0277Cq3 != enumC0277Cq10) {
                            }
                        }
                    } else {
                        next3 = null;
                    }
                }
                c5077iq3 = (C5077iq2) next3;
                if (c5077iq3 == null) {
                    return null;
                }
                str6 = str9;
                mayaAccessibilityService4 = mayaAccessibilityService3;
                c7220qq6 = c7220qq9;
                c5880lq2.R = c7220qq6;
                c5880lq2.S = mayaAccessibilityService4;
                c5880lq2.T = str6;
                c5880lq2.U = c5077iq3;
                c5880lq2.V = c7220qq6;
                c5880lq2.W = z9;
                c5880lq2.Y = i;
                c5880lq2.b0 = 9;
                enumG = c7220qq6.g(c5880lq2);
                if (enumG == xu) {
                    return xu;
                }
                c5880lq3 = c5880lq2;
                z3 = z9;
                c7220qq10 = c7220qq6;
                c5077iq4 = c5077iq3;
                objE2 = enumG;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list1111114 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq119 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq119, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list1111115 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq1118 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq112 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list1111116 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list1111117 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq1119 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq11110 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list1111118 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq1110 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1110, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list1111119 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq1111 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1111, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 9:
                i = c5880lq2.Y;
                boolean z12 = c5880lq2.W;
                c7220qq6 = (C7220qq2) c5880lq2.V;
                C5077iq2 c5077iq5 = (C5077iq2) c5880lq2.U;
                str6 = c5880lq2.T;
                mayaAccessibilityService4 = c5880lq2.S;
                C7220qq2 c7220qq21 = c5880lq2.R;
                Gg3.i(objE2);
                C5880lq2 c5880lq4 = c5880lq2;
                z3 = z12;
                c7220qq10 = c7220qq21;
                c5077iq4 = c5077iq5;
                c5880lq3 = c5880lq4;
                c7220qq6.g = (EnumC0277Cq2) objE2;
                enumC0277Cq4 = c7220qq10.g;
                z4 = c7220qq10.c;
                if (enumC0277Cq4.a(z4)) {
                    List list11111110 = AbstractC0485Eq2.a;
                    z6 = c7220qq10.l;
                    str11 = c7220qq10.j;
                    if (z6) {
                        c8023tq2 = new C8291uq2(str11);
                    } else {
                        c8023tq2 = new C8023tq2(false);
                    }
                    AbstractC0069Aq2 abstractC0069Aq1112 = c8023tq2;
                    c5880lq3.R = null;
                    c5880lq3.S = null;
                    c5880lq3.T = null;
                    c5880lq3.U = null;
                    c5880lq3.V = null;
                    c5880lq3.b0 = 10;
                    objE2 = c7220qq10.c(mayaAccessibilityService4, z3, str6, i, abstractC0069Aq1112, c5880lq3);
                    if (objE2 == xu) {
                        return xu;
                    }
                    return objE2;
                }
                if (c7220qq10.l) {
                    List list11111111 = AbstractC0485Eq2.a;
                    enumC0277Cq7 = c7220qq10.f;
                    EnumC0277Cq2 enumC0277Cq11111 = c7220qq10.g;
                    if (enumC0277Cq7 != enumC0277Cq10) {
                        return new C9631zq2(enumC0277Cq10);
                    }
                }
                accessibilityNodeInfo3 = c5077iq4.b;
                if (accessibilityNodeInfo3 == null) {
                    accessibilityNodeInfo4 = c5077iq4.c;
                    if (accessibilityNodeInfo4 == null) {
                        accessibilityNodeInfo4 = c5077iq4.a;
                    }
                } else {
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                }
                C7755sq2 c7755sq113 = C7755sq2.a;
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo3);
                c7220qq10.i = enumC0277Cq2F;
                List list11111112 = AbstractC0485Eq2.a;
                enumC0277Cq5 = c7220qq10.h;
                if (enumC0277Cq5 == enumC0277Cq10) {
                }
                if (enumC0277Cq5 != enumC0277Cq10) {
                    break;
                }
                if (!mayaAccessibilityService4.h(accessibilityNodeInfo4)) {
                    c7220qq10.k = AbstractC2894ag3.b(c7220qq10.k, str15) ? "row+refused" : "refused";
                    return null;
                }
                if (AbstractC2894ag3.b(c7220qq10.k, str15)) {
                    str10 = "row+switch";
                } else {
                    str10 = "switch";
                }
                c7220qq10.k = str10;
                c7220qq10.l = true;
                c5880lq3.R = c7220qq10;
                c5880lq3.S = mayaAccessibilityService4;
                c5880lq3.T = str6;
                c5880lq3.U = c5077iq4;
                c5880lq3.V = enumC0277Cq2F;
                c5880lq3.W = z3;
                c5880lq3.Y = i;
                c5880lq3.b0 = 12;
                if (c7220qq10.i(c5077iq4, c5880lq3) == xu) {
                    return xu;
                }
                c7220qq11 = c7220qq10;
                enumC0277Cq6 = enumC0277Cq2F;
                z5 = z3;
                c5880lq2 = c5880lq3;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list11111113 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq11112 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq11113 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list11111114 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq1113 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1113, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list11111115 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq1114 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1114, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case 10:
                Gg3.i(objE2);
                return objE2;
            case 11:
                Gg3.i(objE2);
                return new C8023tq2(true);
            case 12:
                i = c5880lq2.Y;
                z5 = c5880lq2.W;
                enumC0277Cq6 = (EnumC0277Cq2) c5880lq2.V;
                c5077iq4 = (C5077iq2) c5880lq2.U;
                String str20 = c5880lq2.T;
                MayaAccessibilityService mayaAccessibilityService11 = c5880lq2.S;
                C7220qq2 c7220qq22 = c5880lq2.R;
                Gg3.i(objE2);
                str6 = str20;
                mayaAccessibilityService4 = mayaAccessibilityService11;
                c7220qq11 = c7220qq22;
                accessibilityNodeInfo5 = c5077iq4.b;
                if (accessibilityNodeInfo5 != null) {
                    List list11111116 = AbstractC0485Eq2.a;
                    EnumC0277Cq2 enumC0277Cq11114 = c7220qq11.i;
                    EnumC0277Cq2 enumC0277Cq11115 = c7220qq11.g;
                    if (enumC0277Cq6 != enumC0277Cq10) {
                        c7220qq11.k = AbstractC3708dj.j(c7220qq11.k, "+row");
                        if (mayaAccessibilityService4.h(accessibilityNodeInfo6)) {
                            c5880lq2.R = c7220qq11;
                            c5880lq2.S = mayaAccessibilityService4;
                            c5880lq2.T = str6;
                            c5880lq2.U = null;
                            c5880lq2.V = null;
                            c5880lq2.W = z5;
                            c5880lq2.Y = i;
                            c5880lq2.b0 = 13;
                            if (c7220qq11.i(c5077iq4, c5880lq2) == xu) {
                                return xu;
                            }
                            str13 = str6;
                            mayaAccessibilityService6 = mayaAccessibilityService4;
                            i3 = i;
                            z7 = z5;
                            str12 = str13;
                            mayaAccessibilityService5 = mayaAccessibilityService6;
                            c7220qq12 = c7220qq11;
                        }
                        List list11111117 = AbstractC0485Eq2.a;
                        z8 = c7220qq12.c;
                        enumC0277Cq8 = c7220qq12.g;
                        enumC0277Cq9 = c7220qq12.i;
                        str14 = c7220qq12.j;
                        if (enumC0277Cq8.a(z8)) {
                            c9631zq2 = new C8291uq2(str14);
                        } else if (enumC0277Cq8 != enumC0277Cq10) {
                            if (enumC0277Cq8 == enumC0277Cq10) {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            } else {
                                c9631zq2 = new C9631zq2(enumC0277Cq9);
                            }
                        } else if (enumC0277Cq8 == enumC0277Cq10) {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        } else {
                            c9631zq2 = new C9631zq2(enumC0277Cq9);
                        }
                        AbstractC0069Aq2 abstractC0069Aq1115 = c9631zq2;
                        c5880lq2.R = null;
                        c5880lq2.S = null;
                        c5880lq2.T = null;
                        c5880lq2.U = null;
                        c5880lq2.V = null;
                        c5880lq2.b0 = 14;
                        objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1115, c5880lq2);
                        if (objE2 == xu) {
                            return xu;
                        }
                        return objE2;
                    }
                }
                z7 = z5;
                c7220qq12 = c7220qq11;
                str12 = str6;
                mayaAccessibilityService5 = mayaAccessibilityService4;
                i3 = i;
                List list11111118 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq1116 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1116, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case TYPE_UINT32_VALUE:
                i = c5880lq2.Y;
                z5 = c5880lq2.W;
                str13 = c5880lq2.T;
                mayaAccessibilityService6 = c5880lq2.S;
                c7220qq11 = c5880lq2.R;
                Gg3.i(objE2);
                i3 = i;
                z7 = z5;
                str12 = str13;
                mayaAccessibilityService5 = mayaAccessibilityService6;
                c7220qq12 = c7220qq11;
                List list11111119 = AbstractC0485Eq2.a;
                z8 = c7220qq12.c;
                enumC0277Cq8 = c7220qq12.g;
                enumC0277Cq9 = c7220qq12.i;
                str14 = c7220qq12.j;
                if (enumC0277Cq8.a(z8)) {
                    c9631zq2 = new C8291uq2(str14);
                } else if (enumC0277Cq8 != enumC0277Cq10) {
                    if (enumC0277Cq8 == enumC0277Cq10) {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    } else {
                        c9631zq2 = new C9631zq2(enumC0277Cq9);
                    }
                } else if (enumC0277Cq8 == enumC0277Cq10) {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                } else {
                    c9631zq2 = new C9631zq2(enumC0277Cq9);
                }
                AbstractC0069Aq2 abstractC0069Aq1117 = c9631zq2;
                c5880lq2.R = null;
                c5880lq2.S = null;
                c5880lq2.T = null;
                c5880lq2.U = null;
                c5880lq2.V = null;
                c5880lq2.b0 = 14;
                objE2 = c7220qq12.c(mayaAccessibilityService5, z7, str12, i3, abstractC0069Aq1117, c5880lq2);
                if (objE2 == xu) {
                    return xu;
                }
                return objE2;
            case TYPE_ENUM_VALUE:
                Gg3.i(objE2);
                return objE2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:250:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x00e9 A[EDGE_INSN: B:251:0x00e9->B:41:0x00e9 BREAK  A[LOOP:0: B:34:0x00cc->B:39:0x00e3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3 A[LOOP:0: B:34:0x00cc->B:39:0x00e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:245:0x0524 -> B:246:0x0529). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x00cc
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(com.getmaya.android.automation.MayaAccessibilityService r30, boolean r31, long r32, boolean r34, defpackage.InterfaceC4174fU r35) {
        /*
            Method dump skipped, instruction units count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7220qq2.e(com.getmaya.android.automation.MayaAccessibilityService, boolean, long, boolean, fU):java.lang.Object");
    }

    public final void f(AbstractC0069Aq2 abstractC0069Aq2) {
        String strConcat;
        File file = AbstractC3806e6.a;
        String strName = this.b.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        String str = this.c ? "on" : "off";
        String lowerCase2 = this.f.name().toLowerCase(locale);
        String str2 = this.j;
        String str3 = this.k;
        String lowerCase3 = this.g.name().toLowerCase(locale);
        String lowerCase4 = this.i.name().toLowerCase(locale);
        List list = AbstractC0485Eq2.a;
        boolean z = abstractC0069Aq2 instanceof C8291uq2;
        if (z) {
            strConcat = "done";
        } else if (abstractC0069Aq2 instanceof C8023tq2) {
            strConcat = ((C8023tq2) abstractC0069Aq2).a ? "already_screen" : "already";
        } else if (abstractC0069Aq2.equals(C9363yq2.a)) {
            strConcat = "opened_panel";
        } else if (abstractC0069Aq2 instanceof C9631zq2) {
            strConcat = "pressed_not_confirmed";
        } else if (abstractC0069Aq2.equals(C9363yq2.c)) {
            strConcat = "screen_only";
        } else if (abstractC0069Aq2.equals(C9363yq2.b)) {
            strConcat = "pressed_unknown";
        } else if (abstractC0069Aq2 instanceof C8827wq2) {
            strConcat = "needs_a11y_".concat(((C8827wq2) abstractC0069Aq2).a.name().toLowerCase(locale));
        } else if (abstractC0069Aq2 instanceof C8559vq2) {
            strConcat = "locked";
        } else {
            if (!(abstractC0069Aq2 instanceof C9095xq2)) {
                throw new C6288nN();
            }
            strConcat = "not_possible";
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        StringBuilder sbN = AbstractC0094Ax.n("SETTINGS toggle ", lowerCase, " want=", str, " before=");
        AbstractC0707Gu0.p(sbN, lowerCase2, " via=", str2, " press=");
        AbstractC0707Gu0.p(sbN, str3, " after=", lowerCase3, " screen=");
        AbstractC0707Gu0.p(sbN, lowerCase4, " outcome=", strConcat, " done=");
        sbN.append(z);
        sbN.append(" ms=");
        sbN.append(jElapsedRealtime);
        sbN.append(" src=");
        AbstractC0094Ax.y(sbN, this.d);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a8 -> B:38:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum g(defpackage.InterfaceC4174fU r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.C6416nq2
            if (r0 == 0) goto L13
            r0 = r13
            nq2 r0 = (defpackage.C6416nq2) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            nq2 r0 = new nq2
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.T
            XU r1 = defpackage.XU.O
            int r2 = r0.V
            Cq2 r3 = defpackage.EnumC0277Cq2.Q
            r4 = 1
            r5 = 0
            r6 = 3
            r7 = 2
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L45
            if (r2 == r7) goto L3d
            if (r2 != r6) goto L35
            long r8 = r0.S
            qq2 r2 = r0.R
            defpackage.Gg3.i(r13)
            goto Lab
        L35:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L3d:
            long r8 = r0.S
            qq2 r2 = r0.R
            defpackage.Gg3.i(r13)
            goto L93
        L45:
            qq2 r2 = r0.R
            defpackage.Gg3.i(r13)
            goto L65
        L4b:
            defpackage.Gg3.i(r13)
            r0.R = r12
            r0.V = r4
            uX r13 = defpackage.AbstractC5651l00.b
            Hq2 r2 = new Hq2
            android.content.Context r8 = r12.a
            R82 r9 = r12.b
            r2.<init>(r8, r9, r5)
            java.lang.Object r13 = defpackage.AbstractC5030if3.h(r13, r2, r0)
            if (r13 != r1) goto L64
            return r1
        L64:
            r2 = r12
        L65:
            Cq2 r13 = (defpackage.EnumC0277Cq2) r13
            java.util.List r8 = defpackage.AbstractC0485Eq2.a
            Cq2 r8 = r2.f
            if (r8 == r3) goto L70
            if (r13 != r3) goto L70
            goto L71
        L70:
            r4 = 0
        L71:
            if (r4 == 0) goto Lae
            long r8 = android.os.SystemClock.elapsedRealtime()
            r10 = 3000(0xbb8, double:1.482E-320)
            long r8 = r8 + r10
        L7a:
            if (r13 != r3) goto Lae
            long r10 = android.os.SystemClock.elapsedRealtime()
            int r4 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r4 >= 0) goto Lae
            r0.R = r2
            r0.S = r8
            r0.V = r7
            r10 = 200(0xc8, double:9.9E-322)
            java.lang.Object r13 = defpackage.R03.b(r10, r0)
            if (r13 != r1) goto L93
            return r1
        L93:
            android.content.Context r13 = r2.a
            r0.R = r2
            r0.S = r8
            r0.V = r6
            uX r4 = defpackage.AbstractC5651l00.b
            Hq2 r10 = new Hq2
            R82 r11 = r2.b
            r10.<init>(r13, r11, r5)
            java.lang.Object r13 = defpackage.AbstractC5030if3.h(r4, r10, r0)
            if (r13 != r1) goto Lab
            return r1
        Lab:
            Cq2 r13 = (defpackage.EnumC0277Cq2) r13
            goto L7a
        Lae:
            if (r13 == r3) goto Lb2
            r2.h = r13
        Lb2:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7220qq2.g(fU):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0382 A[PHI: r14
  0x0382: PHI (r14v57 char) = (r14v56 char), (r14v61 char) binds: [B:138:0x0388, B:134:0x0380] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:160:0x0405 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x0406  */
    /* JADX WARN: Code duplicated, block: B:164:0x0417  */
    /* JADX WARN: Code duplicated, block: B:166:0x0430 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:167:0x0431  */
    /* JADX WARN: Code duplicated, block: B:170:0x0440  */
    /* JADX WARN: Code duplicated, block: B:172:0x0449  */
    /* JADX WARN: Code duplicated, block: B:173:0x044c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v26, types: [qq2] */
    /* JADX WARN: Type inference failed for: r13v27, types: [java.lang.Object, qq2] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r14v70 */
    /* JADX WARN: Type inference failed for: r14v73, types: [qq2] */
    /* JADX WARN: Type inference failed for: r14v81 */
    /* JADX WARN: Type inference failed for: r14v82, types: [qq2] */
    /* JADX WARN: Type inference failed for: r14v83, types: [qq2] */
    /* JADX WARN: Type inference failed for: r14v84 */
    /* JADX WARN: Type inference failed for: r14v85, types: [qq2] */
    /* JADX WARN: Type inference failed for: r14v86 */
    /* JADX WARN: Type inference failed for: r14v87 */
    /* JADX WARN: Type inference failed for: r14v89 */
    /* JADX WARN: Type inference failed for: r14v90 */
    /* JADX WARN: Type inference failed for: r14v91 */
    /* JADX WARN: Type inference failed for: r14v92 */
    /* JADX WARN: Type inference failed for: r14v93 */
    /* JADX WARN: Type inference failed for: r14v94 */
    /* JADX WARN: Type inference failed for: r14v95 */
    /* JADX WARN: Type inference failed for: r4v16, types: [qq2] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [qq2] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [qq2] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9, types: [qq2] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r6v17, types: [qq2] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x044c -> B:154:0x03cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:246:0x05b2 -> B:247:0x05b5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(defpackage.InterfaceC4174fU r26) {
        /*
            Method dump skipped, instruction units count: 1564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7220qq2.h(fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(C5077iq2 c5077iq2, InterfaceC4174fU interfaceC4174fU) {
        C6952pq2 c6952pq2;
        long j;
        C7220qq2 c7220qq2;
        C5077iq2 c5077iq3;
        C7220qq2 c7220qq3;
        Object nu1;
        EnumC0277Cq2 enumC0277Cq2F;
        C7220qq2 c7220qq4;
        if (interfaceC4174fU instanceof C6952pq2) {
            c6952pq2 = (C6952pq2) interfaceC4174fU;
            int i = c6952pq2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6952pq2.W = i - Integer.MIN_VALUE;
            } else {
                c6952pq2 = new C6952pq2(this, interfaceC4174fU);
            }
        } else {
            c6952pq2 = new C6952pq2(this, interfaceC4174fU);
        }
        Object objA = c6952pq2.U;
        Object obj = XU.O;
        int i2 = c6952pq2.W;
        EnumC0277Cq2 enumC0277Cq2 = EnumC0277Cq2.Q;
        if (i2 != 0) {
            if (i2 == 1) {
                c7220qq3 = c6952pq2.T;
                c5077iq3 = c6952pq2.S;
                c7220qq2 = c6952pq2.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7220qq4 = c6952pq2.R;
                Gg3.i(objA);
            }
            c7220qq4.g = (EnumC0277Cq2) objA;
            return UG2.a;
        }
        Gg3.i(objA);
        if (this.h == enumC0277Cq2) {
            j = 1200;
        } else {
            List list = AbstractC0485Eq2.a;
            R82 r82 = R82.WIFI;
            R82 r83 = this.b;
            j = (r83 == r82 || r83 == R82.BLUETOOTH || r83 == R82.HOTSPOT || r83 == R82.MOBILE_DATA || r83 == R82.AIRPLANE || r83 == R82.NFC) ? 4000L : 2000L;
        }
        c6952pq2.R = this;
        c6952pq2.S = c5077iq2;
        c6952pq2.T = this;
        c6952pq2.W = 1;
        objA = a(j, c6952pq2);
        if (objA == obj) {
            return obj;
        }
        c7220qq2 = this;
        c5077iq3 = c5077iq2;
        c7220qq3 = c7220qq2;
        c7220qq3.g = (EnumC0277Cq2) objA;
        C7755sq2 c7755sq2 = C7755sq2.a;
        AccessibilityNodeInfo accessibilityNodeInfo = c5077iq3.b;
        if (accessibilityNodeInfo == null) {
            enumC0277Cq2F = enumC0277Cq2;
        } else {
            try {
                nu1 = Boolean.valueOf(accessibilityNodeInfo.refresh());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                enumC0277Cq2F = C7755sq2.f(accessibilityNodeInfo);
            } else {
                enumC0277Cq2F = enumC0277Cq2;
            }
        }
        c7220qq2.i = enumC0277Cq2F;
        if (c7220qq2.h != enumC0277Cq2) {
            EnumC0277Cq2 enumC0277Cq3 = c7220qq2.g;
            boolean z = c7220qq2.c;
            if (!enumC0277Cq3.a(z) && c7220qq2.i.a(z)) {
                c6952pq2.R = c7220qq2;
                c6952pq2.S = null;
                c6952pq2.T = null;
                c6952pq2.W = 2;
                objA = c7220qq2.a(3000L, c6952pq2);
                if (objA == obj) {
                    return obj;
                }
                c7220qq4 = c7220qq2;
                c7220qq4.g = (EnumC0277Cq2) objA;
            }
        }
        return UG2.a;
    }
}
