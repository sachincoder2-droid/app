package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: to1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8014to1 {
    public static final List b = AbstractC6820pM.i("com.coloros.note", "com.nearme.note", "com.oneplus.note", "net.oneplus.note", "com.miui.notes", "com.samsung.android.app.notes", "com.vivo.notes", "com.android.notes", "com.huawei.notepad", "com.transsion.notebook", "com.google.android.keep");
    public static final List c = AbstractC6820pM.i("new note", "add note", "create note", "new text note", "compose note", "note_add", "add_note", "new_note", "create_note", "fab_add", "add_fab", "नया नोट", "नोट जोड़", "नोट बनाएं");
    public static final List d = AbstractC6820pM.i("add", "new", "create", "compose", "+", "नया", "जोड़ें");
    public static final List e = AbstractC6820pM.i("search", "khoj", "find", "query", "खोज");
    public final Context a;

    public C8014to1(Context context) {
        this.a = context;
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", i);
            bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", i);
            accessibilityNodeInfo.performAction(131072, bundle);
            accessibilityNodeInfo.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN.getId());
        } catch (Throwable unused) {
        }
    }

    public static final void d(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            AbstractC3708dj.q(sb, arrayList, 0);
        }
    }

    public static AccessibilityNodeInfo f(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object next;
        Object obj = null;
        if (!AbstractC2894ag3.b(mayaAccessibilityService.J(), str)) {
            return null;
        }
        ArrayList arrayListI = mayaAccessibilityService.i(C0880Il1.e0);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : arrayListI) {
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C9632zr c9632zrK = mayaAccessibilityService.K();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj3;
            String strU = MayaAccessibilityService.u(accessibilityNodeInfo);
            if (strU == null) {
                strU = "";
            }
            String lowerCase = NK.g(strU, " ", MayaAccessibilityService.A(accessibilityNodeInfo)).toLowerCase(Locale.ROOT);
            List list = e;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!AbstractC5868ln2.x(lowerCase, (String) it.next(), false));
            }
            arrayList2.add(obj3);
        }
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((AccessibilityNodeInfo) next).isMultiLine());
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo2 != null) {
            return accessibilityNodeInfo2;
        }
        for (Object obj4 : arrayList2) {
            C9632zr c9632zrE = MayaAccessibilityService.e((AccessibilityNodeInfo) obj4);
            if (c9632zrE != null && c9632zrE.f() >= ((double) c9632zrK.f()) * 0.12d) {
                obj = obj4;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MayaAccessibilityService mayaAccessibilityService, String str, InterfaceC4174fU interfaceC4174fU) {
        C6139mo1 c6139mo1;
        boolean zB;
        if (interfaceC4174fU instanceof C6139mo1) {
            c6139mo1 = (C6139mo1) interfaceC4174fU;
            int i = c6139mo1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6139mo1.U = i - Integer.MIN_VALUE;
            } else {
                c6139mo1 = new C6139mo1(this, interfaceC4174fU);
            }
        } else {
            c6139mo1 = new C6139mo1(this, interfaceC4174fU);
        }
        Object objB0 = c6139mo1.S;
        Object obj = XU.O;
        int i2 = c6139mo1.U;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objB0);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zB = c6139mo1.R;
                Gg3.i(objB0);
            }
            return Boolean.valueOf(zB);
        }
        Gg3.i(objB0);
        InterfaceC0035Ai0 c6336nZ = new C6336nZ(mayaAccessibilityService, str, 1);
        c6139mo1.U = 1;
        objB0 = mayaAccessibilityService.b0(6000L, 150L, c6336nZ, c6139mo1);
        if (objB0 == obj) {
            return obj;
        }
        zB = AbstractC2894ag3.b(objB0, Boolean.TRUE);
        if (zB) {
            c6139mo1.R = zB;
            c6139mo1.U = 2;
            if (R03.b(400L, c6139mo1) == obj) {
                return obj;
            }
        }
        return Boolean.valueOf(zB);
    }

    public final C5068io1 b(String str, boolean z) {
        Object next;
        Object next2;
        C5911ly1 c5911ly1;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER"), 0);
        Iterator<T> it = listQueryIntentActivities.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((ResolveInfo) next).loadLabel(packageManager).toString(), str));
        ResolveInfo resolveInfo = (ResolveInfo) next;
        if (resolveInfo == null) {
            Iterator<T> it2 = listQueryIntentActivities.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!AbstractC5868ln2.x(((ResolveInfo) next2).loadLabel(packageManager).toString(), str, true));
            resolveInfo = (ResolveInfo) next2;
            if (resolveInfo == null) {
                resolveInfo = (z && (c5911ly1 = (C5911ly1) AbstractC6552oM.K(Z93.j(str, listQueryIntentActivities, 0.65f, new C8006tm1(packageManager, 1)))) != null) ? (ResolveInfo) c5911ly1.O : null;
            }
        }
        if (resolveInfo == null) {
            return null;
        }
        return new C5068io1(resolveInfo.activityInfo.packageName, resolveInfo.loadLabel(packageManager).toString());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:39:0x0075). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0065 -> B:21:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x004e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(android.view.accessibility.AccessibilityNodeInfo r18, java.lang.String r19, defpackage.InterfaceC4174fU r20) {
        /*
            r17 = this;
            r0 = r20
            boolean r1 = r0 instanceof defpackage.C6407no1
            if (r1 == 0) goto L17
            r1 = r0
            no1 r1 = (defpackage.C6407no1) r1
            int r2 = r1.Y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.Y = r2
            r2 = r17
            goto L1e
        L17:
            no1 r1 = new no1
            r2 = r17
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.W
            XU r3 = defpackage.XU.O
            int r4 = r1.Y
            r5 = 1
            if (r4 == 0) goto L3f
            if (r4 != r5) goto L37
            int r4 = r1.V
            int r6 = r1.U
            java.lang.String r7 = r1.T
            android.view.accessibility.AccessibilityNodeInfo r8 = r1.S
            to1 r9 = r1.R
            defpackage.Gg3.i(r0)
            goto L6d
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            defpackage.Gg3.i(r0)
            r0 = 4
            r4 = 0
            r7 = r0
            r9 = r2
            r6 = r4
            r0 = r18
            r4 = r1
            r1 = r19
        L4c:
            if (r6 >= r7) goto Lc1
            if (r6 <= 0) goto L75
            r4.R = r9
            r4.S = r0
            r4.T = r1
            r4.U = r7
            r4.V = r6
            r4.Y = r5
            r10 = 250(0xfa, double:1.235E-321)
            java.lang.Object r8 = defpackage.R03.b(r10, r4)
            if (r8 != r3) goto L65
            return r3
        L65:
            r8 = r0
            r16 = r7
            r7 = r1
            r1 = r4
            r4 = r6
            r6 = r16
        L6d:
            r0 = r8
            r16 = r4
            r4 = r1
            r1 = r7
            r7 = r6
            r6 = r16
        L75:
            r0.refresh()     // Catch: java.lang.Throwable -> L78
        L78:
            java.lang.CharSequence r8 = r0.getText()
            if (r8 == 0) goto L83
            java.lang.String r8 = r8.toString()
            goto L84
        L83:
            r8 = 0
        L84:
            if (r8 != 0) goto L88
            java.lang.String r8 = ""
        L88:
            int r10 = r8.length()
            double r10 = (double) r10
            int r12 = r1.length()
            double r12 = (double) r12
            r14 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r12 = r12 * r14
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto Lbf
            r10 = 60
            java.lang.String r8 = defpackage.AbstractC5868ln2.q0(r10, r8)
            java.lang.CharSequence r8 = defpackage.AbstractC5868ln2.s0(r8)
            java.lang.String r8 = r8.toString()
            java.lang.String r10 = defpackage.AbstractC5868ln2.q0(r10, r1)
            java.lang.CharSequence r10 = defpackage.AbstractC5868ln2.s0(r10)
            java.lang.String r10 = r10.toString()
            boolean r8 = defpackage.AbstractC2894ag3.b(r8, r10)
            if (r8 == 0) goto Lbf
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Lbf:
            int r6 = r6 + r5
            goto L4c
        Lc1:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8014to1.e(android.view.accessibility.AccessibilityNodeInfo, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01df  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object g(MayaAccessibilityService mayaAccessibilityService, C5068io1 c5068io1, InterfaceC4174fU interfaceC4174fU) {
        C6675oo1 c6675oo1;
        Object nu1;
        C8014to1 c8014to1;
        Object next;
        Object next2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String string;
        String string2;
        MayaAccessibilityService mayaAccessibilityService2;
        C5068io1 c5068io2;
        CharSequence text;
        MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService;
        C5068io1 c5068io3 = c5068io1;
        if (interfaceC4174fU instanceof C6675oo1) {
            c6675oo1 = (C6675oo1) interfaceC4174fU;
            int i = c6675oo1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6675oo1.W = i - Integer.MIN_VALUE;
            } else {
                c6675oo1 = new C6675oo1(this, interfaceC4174fU);
            }
        } else {
            c6675oo1 = new C6675oo1(this, interfaceC4174fU);
        }
        C6675oo1 c6675oo2 = c6675oo1;
        Object objA = c6675oo2.U;
        XU xu = XU.O;
        int i2 = c6675oo2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                C5068io1 c5068io4 = c6675oo2.T;
                MayaAccessibilityService mayaAccessibilityService4 = c6675oo2.S;
                c8014to1 = c6675oo2.R;
                Gg3.i(objA);
                c5068io3 = c5068io4;
                mayaAccessibilityService3 = mayaAccessibilityService4;
            } else if (i2 == 2) {
                c5068io2 = c6675oo2.T;
                mayaAccessibilityService2 = c6675oo2.S;
                c8014to1 = c6675oo2.R;
                Gg3.i(objA);
                if (!((Boolean) objA).booleanValue()) {
                    AbstractC3806e6.c("NOTES new-note tap unconfirmed — looking for the editor anyway");
                }
                TW0 tw0 = new TW0((Object) c8014to1, (Object) mayaAccessibilityService2, (Object) c5068io2, 10);
                c6675oo2.R = null;
                c6675oo2.S = null;
                c6675oo2.T = null;
                c6675oo2.W = 3;
                objA = mayaAccessibilityService2.b0(5000L, 250L, tw0, c6675oo2);
                if (objA == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
            return objA;
        }
        Gg3.i(objA);
        Context context = this.a;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(c5068io3.a);
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.addFlags(268435456);
        try {
            context.startActivity(launchIntentForPackage);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            return null;
        }
        c6675oo2.R = this;
        c6675oo2.S = mayaAccessibilityService3;
        c6675oo2.T = c5068io3;
        c6675oo2.W = 1;
        objA = a(mayaAccessibilityService3, c5068io3.a, c6675oo2);
        if (objA == xu) {
            return xu;
        }
        c8014to1 = this;
        if (!((Boolean) objA).booleanValue()) {
            return null;
        }
        String str = c5068io3.a;
        c8014to1.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoF = f(mayaAccessibilityService3, str);
        if (accessibilityNodeInfoF == null || ((text = accessibilityNodeInfoF.getText()) != null && !AbstractC8011tn2.o(text))) {
            accessibilityNodeInfoF = null;
        }
        if (accessibilityNodeInfoF != null) {
            return accessibilityNodeInfoF;
        }
        ArrayList arrayListB = mayaAccessibilityService3.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB) {
            C2493Xz c2493Xz = ((C8208uY0) obj).b;
            if (c2493Xz.f && c2493Xz.h) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        loop1: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C2493Xz c2493Xz2 = ((C8208uY0) next).b;
            String str2 = c2493Xz2.b;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = c2493Xz2.c;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c2493Xz2.d;
            if (str4 == null) {
                str4 = "";
            }
            String lowerCase = AbstractC1258Mc0.k(str2, " ", str3, " ", str4).toLowerCase(Locale.ROOT);
            List list = c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), false)) {
                        break loop1;
                    }
                }
            }
        }
        C8208uY0 c8208uY0 = (C8208uY0) next;
        if (c8208uY0 != null) {
            accessibilityNodeInfo = c8208uY0.a;
        } else {
            Iterator it3 = arrayList.iterator();
            loop3: while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                C8208uY0 c8208uY1 = (C8208uY0) next2;
                String str5 = c8208uY1.b.b;
                String lowerCase2 = (str5 == null || (string2 = AbstractC5868ln2.s0(str5).toString()) == null) ? null : string2.toLowerCase(Locale.ROOT);
                if (lowerCase2 == null) {
                    lowerCase2 = "";
                }
                String str6 = c8208uY1.b.c;
                String lowerCase3 = (str6 == null || (string = AbstractC5868ln2.s0(str6).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
                if (lowerCase3 == null) {
                    lowerCase3 = "";
                }
                List<String> list2 = d;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (String str7 : list2) {
                        if (AbstractC2894ag3.b(str7, lowerCase2) || AbstractC2894ag3.b(str7, lowerCase3)) {
                            break loop3;
                        }
                    }
                }
            }
            C8208uY0 c8208uY2 = (C8208uY0) next2;
            accessibilityNodeInfo = c8208uY2 != null ? c8208uY2.a : null;
        }
        if (accessibilityNodeInfo == null) {
            return null;
        }
        c6675oo2.R = c8014to1;
        c6675oo2.S = mayaAccessibilityService3;
        c6675oo2.T = c5068io3;
        c6675oo2.W = 2;
        objA = mayaAccessibilityService3.U(accessibilityNodeInfo, 900L, c6675oo2);
        if (objA == xu) {
            return xu;
        }
        C5068io1 c5068io5 = c5068io3;
        mayaAccessibilityService2 = mayaAccessibilityService3;
        c5068io2 = c5068io5;
        if (!((Boolean) objA).booleanValue()) {
            AbstractC3806e6.c("NOTES new-note tap unconfirmed — looking for the editor anyway");
        }
        TW0 tw1 = new TW0((Object) c8014to1, (Object) mayaAccessibilityService2, (Object) c5068io2, 10);
        c6675oo2.R = null;
        c6675oo2.S = null;
        c6675oo2.T = null;
        c6675oo2.W = 3;
        objA = mayaAccessibilityService2.b0(5000L, 250L, tw1, c6675oo2);
        if (objA == xu) {
            return xu;
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object h(MayaAccessibilityService mayaAccessibilityService, C5068io1 c5068io1, String str, InterfaceC4174fU interfaceC4174fU) {
        C6943po1 c6943po1;
        Object nu1;
        C8014to1 c8014to1;
        MayaAccessibilityService mayaAccessibilityService2;
        C5068io1 c5068io2;
        String str2;
        if (interfaceC4174fU instanceof C6943po1) {
            c6943po1 = (C6943po1) interfaceC4174fU;
            int i = c6943po1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6943po1.X = i - Integer.MIN_VALUE;
            } else {
                c6943po1 = new C6943po1(this, interfaceC4174fU);
            }
        } else {
            c6943po1 = new C6943po1(this, interfaceC4174fU);
        }
        C6943po1 c6943po2 = c6943po1;
        Object objA = c6943po2.V;
        XU xu = XU.O;
        int i2 = c6943po2.X;
        if (i2 != 0) {
            if (i2 == 1) {
                String str3 = c6943po2.U;
                C5068io1 c5068io3 = c6943po2.T;
                MayaAccessibilityService mayaAccessibilityService3 = c6943po2.S;
                C8014to1 c8014to2 = c6943po2.R;
                Gg3.i(objA);
                str2 = str3;
                c5068io2 = c5068io3;
                c8014to1 = c8014to2;
                mayaAccessibilityService2 = mayaAccessibilityService3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c5068io1.a).putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TITLE", str).putExtra("android.intent.extra.TEXT", str).addFlags(268435456);
        Context context = this.a;
        if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
            return null;
        }
        try {
            context.startActivity(intentAddFlags);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            return null;
        }
        c6943po2.R = this;
        c6943po2.S = mayaAccessibilityService;
        c6943po2.T = c5068io1;
        c6943po2.U = str;
        c6943po2.X = 1;
        objA = a(mayaAccessibilityService, c5068io1.a, c6943po2);
        if (objA == xu) {
            return xu;
        }
        c8014to1 = this;
        mayaAccessibilityService2 = mayaAccessibilityService;
        c5068io2 = c5068io1;
        str2 = str;
        if (!((Boolean) objA).booleanValue()) {
            return null;
        }
        C1591Ph1 c1591Ph1 = new C1591Ph1(c8014to1, mayaAccessibilityService2, c5068io2, str2, 1);
        c6943po2.R = null;
        c6943po2.S = null;
        c6943po2.T = null;
        c6943po2.U = null;
        c6943po2.X = 2;
        objA = mayaAccessibilityService2.b0(5000L, 250L, c1591Ph1, c6943po2);
        return objA == xu ? xu : objA;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0238  */
    /* JADX WARN: Code duplicated, block: B:87:0x0244  */
    /* JADX WARN: Code duplicated, block: B:89:0x025a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x025b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0264  */
    /* JADX WARN: Code duplicated, block: B:94:0x0270  */
    public final Object i(MayaAccessibilityService mayaAccessibilityService, C5068io1 c5068io1, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C7211qo1 c7211qo1;
        C8014to1 c8014to1;
        StringBuilder sb;
        C5068io1 c5068io2;
        Iterator it;
        String str3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C8014to1 c8014to2;
        MayaAccessibilityService mayaAccessibilityService2;
        int i;
        C5068io1 c5068io3;
        String str4;
        MayaAccessibilityService mayaAccessibilityService3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        C5068io1 c5068io4;
        String str5;
        if (interfaceC4174fU instanceof C7211qo1) {
            c7211qo1 = (C7211qo1) interfaceC4174fU;
            int i2 = c7211qo1.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7211qo1.a0 = i2 - Integer.MIN_VALUE;
                c8014to1 = this;
            } else {
                c8014to1 = this;
                c7211qo1 = new C7211qo1(c8014to1, interfaceC4174fU);
            }
        } else {
            c8014to1 = this;
            c7211qo1 = new C7211qo1(c8014to1, interfaceC4174fU);
        }
        Object objR = c7211qo1.Y;
        XU xu = XU.O;
        int i3 = c7211qo1.a0;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    Iterator it2 = c7211qo1.X;
                    StringBuilder sb2 = c7211qo1.W;
                    AccessibilityNodeInfo accessibilityNodeInfo4 = c7211qo1.V;
                    str3 = (String) c7211qo1.U;
                    C5068io1 c5068io5 = (C5068io1) c7211qo1.T;
                    MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c7211qo1.S;
                    C8014to1 c8014to3 = (C8014to1) c7211qo1.R;
                    Gg3.i(objR);
                    c5068io2 = c5068io5;
                    it = it2;
                    mayaAccessibilityService2 = mayaAccessibilityService4;
                    sb = sb2;
                    accessibilityNodeInfo2 = accessibilityNodeInfo4;
                    c8014to2 = c8014to3;
                } else if (i3 == 3) {
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) c7211qo1.U;
                    String str6 = (String) c7211qo1.T;
                    C5068io1 c5068io6 = (C5068io1) c7211qo1.S;
                    mayaAccessibilityService3 = (MayaAccessibilityService) c7211qo1.R;
                    Gg3.i(objR);
                    str3 = str6;
                    c5068io4 = c5068io6;
                    if (((Boolean) objR).booleanValue()) {
                        return new C5603ko1(c5068io4.b, str3.length(), true);
                    }
                    AbstractC3806e6.c("NOTES field drifted after typing — re-asserting once");
                    c7211qo1.R = c5068io4;
                    c7211qo1.S = str3;
                    c7211qo1.T = null;
                    c7211qo1.U = null;
                    c7211qo1.a0 = 4;
                    objR = mayaAccessibilityService3.R(accessibilityNodeInfo3, str3, c7211qo1);
                    if (objR == xu) {
                        return xu;
                    }
                    str5 = str3;
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) c7211qo1.S;
                    c5068io4 = (C5068io1) c7211qo1.R;
                    Gg3.i(objR);
                }
                return ((Boolean) objR).booleanValue() ? new C5603ko1(c5068io4.b, str5.length(), true) : new C5335jo1(AbstractC3708dj.j(c5068io4.b, " me script likhi to gayi par poori tarah tik nahi paayi — note kholke ek baar check kar lena."));
            }
            str4 = (String) c7211qo1.S;
            c5068io3 = (C5068io1) c7211qo1.R;
            Gg3.i(objR);
            return ((Boolean) objR).booleanValue() ? new C5603ko1(c5068io3.b, str4.length(), false) : new C5335jo1(AbstractC3708dj.j(c5068io3.b, " me script poori nahi likhi ja saki."));
        }
        Gg3.i(objR);
        CharSequence text = accessibilityNodeInfo.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        String string2 = AbstractC5868ln2.u0(string).toString();
        String strJ = AbstractC8011tn2.o(string2) ? AbstractC3708dj.j(str, "\n\n") : string2.concat("\n\n");
        String strJ2 = AbstractC3708dj.j(strJ, str2);
        sb = new StringBuilder(strJ);
        String string3 = sb.toString();
        mayaAccessibilityService.getClass();
        if (!MayaAccessibilityService.Q(accessibilityNodeInfo, string3)) {
            return new C5335jo1(AbstractC3708dj.j(c5068io1.b, " ne likhne hi nahi diya (field ne text reject kar diya)."));
        }
        c5068io2 = c5068io1;
        c(accessibilityNodeInfo, sb.length());
        ArrayList arrayList = new ArrayList();
        StringBuilder sb3 = new StringBuilder();
        for (String strSubstring : AbstractC5868ln2.d0(str2, new char[]{'\n'}, 0, 6)) {
            while (true) {
                if (strSubstring.length() <= 160) {
                    break;
                }
                int iP = AbstractC5868ln2.P(strSubstring, '.', 160, 4);
                if (iP > 80) {
                    i = iP + 1;
                } else {
                    int iP2 = AbstractC5868ln2.P(strSubstring, ' ', 160, 4);
                    i = iP2 > 0 ? iP2 + 1 : 160;
                }
                sb3.append(AbstractC5868ln2.p0(i, strSubstring));
                d(sb3, arrayList);
                strSubstring = strSubstring.substring(i);
            }
            sb3.append(strSubstring);
            sb3.append('\n');
            if (sb3.length() >= 40) {
                d(sb3, arrayList);
            }
        }
        d(sb3, arrayList);
        it = arrayList.iterator();
        str3 = strJ2;
        accessibilityNodeInfo2 = accessibilityNodeInfo;
        c8014to2 = c8014to1;
        mayaAccessibilityService2 = mayaAccessibilityService;
        do {
            if (!it.hasNext()) {
                c7211qo1.R = mayaAccessibilityService2;
                c7211qo1.S = c5068io2;
                c7211qo1.T = str3;
                c7211qo1.U = accessibilityNodeInfo2;
                c7211qo1.V = null;
                c7211qo1.W = null;
                c7211qo1.X = null;
                c7211qo1.a0 = 3;
                Object objE = c8014to2.e(accessibilityNodeInfo2, str3, c7211qo1);
                if (objE == xu) {
                    return xu;
                }
                mayaAccessibilityService3 = mayaAccessibilityService2;
                accessibilityNodeInfo3 = accessibilityNodeInfo2;
                c5068io4 = c5068io2;
                objR = objE;
                if (((Boolean) objR).booleanValue()) {
                    return new C5603ko1(c5068io4.b, str3.length(), true);
                }
                AbstractC3806e6.c("NOTES field drifted after typing — re-asserting once");
                c7211qo1.R = c5068io4;
                c7211qo1.S = str3;
                c7211qo1.T = null;
                c7211qo1.U = null;
                c7211qo1.a0 = 4;
                objR = mayaAccessibilityService3.R(accessibilityNodeInfo3, str3, c7211qo1);
                if (objR == xu) {
                    return xu;
                }
                str5 = str3;
                if (((Boolean) objR).booleanValue()) {
                }
            }
            sb.append((String) it.next());
            String string4 = sb.toString();
            mayaAccessibilityService2.getClass();
            if (!MayaAccessibilityService.Q(accessibilityNodeInfo2, string4)) {
                String str7 = c5068io2.a;
                c8014to2.getClass();
                AccessibilityNodeInfo accessibilityNodeInfoF = f(mayaAccessibilityService2, str7);
                if (accessibilityNodeInfoF == null || !MayaAccessibilityService.Q(accessibilityNodeInfoF, sb.toString())) {
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.u("NOTES incremental set refused at ", sb.length(), " chars — pasting the rest");
                    if (accessibilityNodeInfoF != null) {
                        accessibilityNodeInfo2 = accessibilityNodeInfoF;
                    }
                    c7211qo1.R = c5068io2;
                    c7211qo1.S = str3;
                    c7211qo1.T = null;
                    c7211qo1.U = null;
                    c7211qo1.V = null;
                    c7211qo1.W = null;
                    c7211qo1.X = null;
                    c7211qo1.a0 = 1;
                    Object objR2 = mayaAccessibilityService2.R(accessibilityNodeInfo2, str3, c7211qo1);
                    if (objR2 == xu) {
                        return xu;
                    }
                    c5068io3 = c5068io2;
                    objR = objR2;
                    str4 = str3;
                    if (((Boolean) objR).booleanValue()) {
                    }
                }
                accessibilityNodeInfo2 = accessibilityNodeInfoF;
            }
            int length = sb.length();
            c8014to2.getClass();
            c(accessibilityNodeInfo2, length);
            c7211qo1.R = c8014to2;
            c7211qo1.S = mayaAccessibilityService2;
            c7211qo1.T = c5068io2;
            c7211qo1.U = str3;
            c7211qo1.V = accessibilityNodeInfo2;
            c7211qo1.W = sb;
            c7211qo1.X = it;
            c7211qo1.a0 = 2;
        } while (R03.b(180L, c7211qo1) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x014e  */
    /* JADX WARN: Code duplicated, block: B:61:0x015b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x0201  */
    /* JADX WARN: Code duplicated, block: B:78:0x0218 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0165, please report this as an issue */
    public final Object j(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C7478ro1 c7478ro1;
        C8014to1 c8014to1;
        String str4;
        String str5;
        String str6;
        MayaAccessibilityService mayaAccessibilityService;
        String str7;
        String str8;
        String str9;
        C5068io1 c5068io1;
        Object objG;
        String str10;
        String str11;
        C8014to1 c8014to2;
        C5068io1 c5068io2;
        MayaAccessibilityService mayaAccessibilityService2;
        String strE;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService3;
        C5068io1 c5068io3;
        C8014to1 c8014to3;
        String str12;
        String str13;
        String str14;
        C8014to1 c8014to4;
        Intent intentAddFlags;
        Context context;
        Object nu1;
        boolean z;
        String str15;
        if (interfaceC4174fU instanceof C7478ro1) {
            c7478ro1 = (C7478ro1) interfaceC4174fU;
            int i = c7478ro1.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7478ro1.Y = i - Integer.MIN_VALUE;
            } else {
                c7478ro1 = new C7478ro1(this, interfaceC4174fU);
            }
        } else {
            c7478ro1 = new C7478ro1(this, interfaceC4174fU);
        }
        C7478ro1 c7478ro2 = c7478ro1;
        Object objH = c7478ro2.W;
        XU xu = XU.O;
        int i2 = c7478ro2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                str6 = (String) c7478ro2.U;
                str5 = c7478ro2.T;
                str4 = c7478ro2.S;
                C8014to1 c8014to5 = c7478ro2.R;
                Gg3.i(objH);
                c8014to1 = c8014to5;
            } else if (i2 == 2) {
                mayaAccessibilityService = (MayaAccessibilityService) c7478ro2.V;
                str9 = (String) c7478ro2.U;
                str8 = c7478ro2.T;
                str7 = c7478ro2.S;
                c8014to1 = c7478ro2.R;
                Gg3.i(objH);
                c5068io1 = (C5068io1) objH;
                if (c5068io1 == null) {
                    if (str9 != null || AbstractC8011tn2.o(str9)) {
                        strE = "";
                    } else {
                        strE = AbstractC6079mb1.e(" ('", str9, "' naam ki bhi nahi)");
                    }
                    return new C5335jo1(AbstractC6079mb1.e("is phone pe koi notes app nahi mili", strE, "."));
                }
                YZ1.b();
                c7478ro2.R = c8014to1;
                c7478ro2.S = str7;
                c7478ro2.T = str8;
                c7478ro2.U = mayaAccessibilityService;
                c7478ro2.V = c5068io1;
                c7478ro2.Y = 3;
                objG = c8014to1.g(mayaAccessibilityService, c5068io1, c7478ro2);
                if (objG == xu) {
                    return xu;
                }
                str10 = str8;
                str11 = str7;
                c8014to2 = c8014to1;
                MayaAccessibilityService mayaAccessibilityService4 = mayaAccessibilityService;
                c5068io2 = c5068io1;
                objH = objG;
                mayaAccessibilityService2 = mayaAccessibilityService4;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
                if (accessibilityNodeInfo == null) {
                    c7478ro2.R = c8014to2;
                    c7478ro2.S = str11;
                    c7478ro2.T = str10;
                    c7478ro2.U = mayaAccessibilityService2;
                    c7478ro2.V = c5068io2;
                    c7478ro2.Y = 4;
                    objH = c8014to2.h(mayaAccessibilityService2, c5068io2, str11, c7478ro2);
                    if (objH == xu) {
                        return xu;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    str14 = str10;
                    str13 = str11;
                    c8014to4 = c8014to2;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
                    String str16 = str14;
                    c5068io3 = c5068io2;
                    c8014to3 = c8014to4;
                    str12 = str16;
                } else {
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    c5068io3 = c5068io2;
                    c8014to3 = c8014to2;
                    String str17 = str11;
                    str12 = str10;
                    str13 = str17;
                }
                if (accessibilityNodeInfo != null) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("NOTES no editor in " + c5068io3.a + " — sharing the whole script instead");
                    c8014to3.getClass();
                    intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c5068io3.a).putExtra("android.intent.extra.SUBJECT", str13).putExtra("android.intent.extra.TITLE", str13).putExtra("android.intent.extra.TEXT", str13 + "\n\n" + str12).addFlags(268435456);
                    context = c8014to3.a;
                    if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
                        z = false;
                    } else {
                        context.startActivity(intentAddFlags);
                        nu1 = UG2.a;
                        z = !(nu1 instanceof NU1);
                    }
                    str15 = c5068io3.b;
                    if (z) {
                        return new C5335jo1(AbstractC3708dj.j(str15, " me naya note khul hi nahi paaya. Ek baar khud note app khol ke bolo, main tab likh dungi."));
                    }
                    return new C5603ko1(str15, str12.length() + str13.length() + 2, false);
                }
                c7478ro2.R = null;
                c7478ro2.S = null;
                c7478ro2.T = null;
                c7478ro2.U = null;
                c7478ro2.V = null;
                c7478ro2.Y = 5;
                objH = c8014to3.i(mayaAccessibilityService3, c5068io3, accessibilityNodeInfo, str13, str12, c7478ro2);
                if (objH == xu) {
                    return xu;
                }
            } else if (i2 == 3) {
                c5068io2 = (C5068io1) c7478ro2.V;
                mayaAccessibilityService2 = (MayaAccessibilityService) c7478ro2.U;
                str10 = c7478ro2.T;
                str11 = c7478ro2.S;
                c8014to2 = c7478ro2.R;
                Gg3.i(objH);
                accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
                if (accessibilityNodeInfo == null) {
                    c7478ro2.R = c8014to2;
                    c7478ro2.S = str11;
                    c7478ro2.T = str10;
                    c7478ro2.U = mayaAccessibilityService2;
                    c7478ro2.V = c5068io2;
                    c7478ro2.Y = 4;
                    objH = c8014to2.h(mayaAccessibilityService2, c5068io2, str11, c7478ro2);
                    if (objH == xu) {
                        return xu;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    str14 = str10;
                    str13 = str11;
                    c8014to4 = c8014to2;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
                    String str18 = str14;
                    c5068io3 = c5068io2;
                    c8014to3 = c8014to4;
                    str12 = str18;
                } else {
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    c5068io3 = c5068io2;
                    c8014to3 = c8014to2;
                    String str19 = str11;
                    str12 = str10;
                    str13 = str19;
                }
                if (accessibilityNodeInfo != null) {
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("NOTES no editor in " + c5068io3.a + " — sharing the whole script instead");
                    c8014to3.getClass();
                    intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c5068io3.a).putExtra("android.intent.extra.SUBJECT", str13).putExtra("android.intent.extra.TITLE", str13).putExtra("android.intent.extra.TEXT", str13 + "\n\n" + str12).addFlags(268435456);
                    context = c8014to3.a;
                    if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
                        z = false;
                    } else {
                        context.startActivity(intentAddFlags);
                        nu1 = UG2.a;
                        z = !(nu1 instanceof NU1);
                    }
                    str15 = c5068io3.b;
                    if (z) {
                        return new C5335jo1(AbstractC3708dj.j(str15, " me naya note khul hi nahi paaya. Ek baar khud note app khol ke bolo, main tab likh dungi."));
                    }
                    return new C5603ko1(str15, str12.length() + str13.length() + 2, false);
                }
                c7478ro2.R = null;
                c7478ro2.S = null;
                c7478ro2.T = null;
                c7478ro2.U = null;
                c7478ro2.V = null;
                c7478ro2.Y = 5;
                objH = c8014to3.i(mayaAccessibilityService3, c5068io3, accessibilityNodeInfo, str13, str12, c7478ro2);
                if (objH == xu) {
                    return xu;
                }
            } else if (i2 == 4) {
                c5068io2 = (C5068io1) c7478ro2.V;
                mayaAccessibilityService3 = (MayaAccessibilityService) c7478ro2.U;
                str14 = c7478ro2.T;
                str13 = c7478ro2.S;
                c8014to4 = c7478ro2.R;
                Gg3.i(objH);
                accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
                String str110 = str14;
                c5068io3 = c5068io2;
                c8014to3 = c8014to4;
                str12 = str110;
                if (accessibilityNodeInfo != null) {
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("NOTES no editor in " + c5068io3.a + " — sharing the whole script instead");
                    c8014to3.getClass();
                    intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c5068io3.a).putExtra("android.intent.extra.SUBJECT", str13).putExtra("android.intent.extra.TITLE", str13).putExtra("android.intent.extra.TEXT", str13 + "\n\n" + str12).addFlags(268435456);
                    context = c8014to3.a;
                    if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
                        z = false;
                    } else {
                        try {
                            context.startActivity(intentAddFlags);
                            nu1 = UG2.a;
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        z = !(nu1 instanceof NU1);
                    }
                    str15 = c5068io3.b;
                    if (z) {
                        return new C5335jo1(AbstractC3708dj.j(str15, " me naya note khul hi nahi paaya. Ek baar khud note app khol ke bolo, main tab likh dungi."));
                    }
                    return new C5603ko1(str15, str12.length() + str13.length() + 2, false);
                }
                c7478ro2.R = null;
                c7478ro2.S = null;
                c7478ro2.T = null;
                c7478ro2.U = null;
                c7478ro2.V = null;
                c7478ro2.Y = 5;
                objH = c8014to3.i(mayaAccessibilityService3, c5068io3, accessibilityNodeInfo, str13, str12, c7478ro2);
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
        Gg3.i(objH);
        if (!AbstractC4510gi3.j(this.a)) {
            return new C5335jo1("phone abhi lock/off hai. Lock screen pe likhna matlab kahin nahi likhna, isliye maine rok diya.");
        }
        C3775e c3775e = C3775e.a;
        c7478ro2.R = this;
        c7478ro2.S = str;
        c7478ro2.T = str2;
        c7478ro2.U = str3;
        c7478ro2.Y = 1;
        Object objA = C3775e.a.a(2500L, c7478ro2);
        if (objA == xu) {
            return xu;
        }
        c8014to1 = this;
        str4 = str;
        objH = objA;
        str5 = str2;
        str6 = str3;
        MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) objH;
        if (mayaAccessibilityService5 == null) {
            return new C5335jo1(C3775e.f());
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C7746so1 c7746so1 = new C7746so1(c8014to1, str6, null);
        c7478ro2.R = c8014to1;
        c7478ro2.S = str4;
        c7478ro2.T = str5;
        c7478ro2.U = str6;
        c7478ro2.V = mayaAccessibilityService5;
        c7478ro2.Y = 2;
        Object objH2 = AbstractC5030if3.h(executorC8203uX, c7746so1, c7478ro2);
        if (objH2 == xu) {
            return xu;
        }
        String str20 = str6;
        mayaAccessibilityService = mayaAccessibilityService5;
        objH = objH2;
        str7 = str4;
        str8 = str5;
        str9 = str20;
        c5068io1 = (C5068io1) objH;
        if (c5068io1 == null) {
            if (str9 != null) {
                strE = "";
            } else {
                strE = "";
            }
            return new C5335jo1(AbstractC6079mb1.e("is phone pe koi notes app nahi mili", strE, "."));
        }
        YZ1.b();
        c7478ro2.R = c8014to1;
        c7478ro2.S = str7;
        c7478ro2.T = str8;
        c7478ro2.U = mayaAccessibilityService;
        c7478ro2.V = c5068io1;
        c7478ro2.Y = 3;
        objG = c8014to1.g(mayaAccessibilityService, c5068io1, c7478ro2);
        if (objG == xu) {
            return xu;
        }
        str10 = str8;
        str11 = str7;
        c8014to2 = c8014to1;
        MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService;
        c5068io2 = c5068io1;
        objH = objG;
        mayaAccessibilityService2 = mayaAccessibilityService6;
        accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
        if (accessibilityNodeInfo == null) {
            c7478ro2.R = c8014to2;
            c7478ro2.S = str11;
            c7478ro2.T = str10;
            c7478ro2.U = mayaAccessibilityService2;
            c7478ro2.V = c5068io2;
            c7478ro2.Y = 4;
            objH = c8014to2.h(mayaAccessibilityService2, c5068io2, str11, c7478ro2);
            if (objH == xu) {
                return xu;
            }
            mayaAccessibilityService3 = mayaAccessibilityService2;
            str14 = str10;
            str13 = str11;
            c8014to4 = c8014to2;
            accessibilityNodeInfo = (AccessibilityNodeInfo) objH;
            String str111 = str14;
            c5068io3 = c5068io2;
            c8014to3 = c8014to4;
            str12 = str111;
        } else {
            mayaAccessibilityService3 = mayaAccessibilityService2;
            c5068io3 = c5068io2;
            c8014to3 = c8014to2;
            String str112 = str11;
            str12 = str10;
            str13 = str112;
        }
        if (accessibilityNodeInfo != null) {
            c7478ro2.R = null;
            c7478ro2.S = null;
            c7478ro2.T = null;
            c7478ro2.U = null;
            c7478ro2.V = null;
            c7478ro2.Y = 5;
            objH = c8014to3.i(mayaAccessibilityService3, c5068io3, accessibilityNodeInfo, str13, str12, c7478ro2);
            if (objH == xu) {
                return xu;
            }
            return objH;
        }
        File file4 = AbstractC3806e6.a;
        AbstractC3806e6.c("NOTES no editor in " + c5068io3.a + " — sharing the whole script instead");
        c8014to3.getClass();
        intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").setPackage(c5068io3.a).putExtra("android.intent.extra.SUBJECT", str13).putExtra("android.intent.extra.TITLE", str13).putExtra("android.intent.extra.TEXT", str13 + "\n\n" + str12).addFlags(268435456);
        context = c8014to3.a;
        if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
            z = false;
        } else {
            context.startActivity(intentAddFlags);
            nu1 = UG2.a;
            z = !(nu1 instanceof NU1);
        }
        str15 = c5068io3.b;
        if (z) {
            return new C5335jo1(AbstractC3708dj.j(str15, " me naya note khul hi nahi paaya. Ek baar khud note app khol ke bolo, main tab likh dungi."));
        }
        return new C5603ko1(str15, str12.length() + str13.length() + 2, false);
    }
}
