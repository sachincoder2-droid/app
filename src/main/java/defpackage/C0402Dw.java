package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Dw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0402Dw {
    public static volatile M c;
    public static volatile boolean d;
    public static final C0402Dw a = new C0402Dw();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final Set e = B52.i(3, 4, 7, 22, 23, 26);

    public static void a(Context context, EnumC0714Gw enumC0714Gw) {
        Context applicationContext = context.getApplicationContext();
        M m = c;
        if (m != null) {
            m.g(null);
        }
        c = AbstractC5030if3.f(b, null, 0, new C8848ww(applicationContext, enumC0714Gw, null), 3);
    }

    public static void d(Context context) {
        M m = c;
        if (m != null) {
            m.g(null);
        }
        c = null;
        if (d) {
            d = false;
            try {
                Object systemService = context.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager == null) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    audioManager.clearCommunicationDevice();
                }
                audioManager.setSpeakerphoneOn(false);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean e(MayaAccessibilityService mayaAccessibilityService, C7241qw c7241qw) {
        Object nu1;
        try {
            nu1 = Boolean.valueOf(mayaAccessibilityService.g(c7241qw.a));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static boolean f(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).getBoolean("speaker_after_dial", true);
        } catch (Exception unused) {
            return true;
        }
    }

    public static final Set g(Resources resources, String str, String... strArr) {
        Object nu1;
        if (resources == null) {
            return V50.O;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            try {
                int identifier = resources.getIdentifier(str2, "string", str);
                nu1 = identifier == 0 ? null : resources.getString(identifier);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            String str3 = (String) (nu1 instanceof NU1 ? null : nu1);
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }

    public static boolean h(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).getBoolean("speaker_after_answer", false);
        } catch (Exception unused) {
            return false;
        }
    }

    public static int i(AudioManager audioManager) {
        Object nu1;
        try {
            nu1 = Integer.valueOf(audioManager.getMode());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1;
        }
        return ((Number) nu1).intValue();
    }

    public static boolean j(AudioManager audioManager) {
        Object nu1;
        boolean zIsSpeakerphoneOn;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                AudioDeviceInfo communicationDevice = audioManager.getCommunicationDevice();
                zIsSpeakerphoneOn = false;
                if (communicationDevice != null && communicationDevice.getType() == 2) {
                    zIsSpeakerphoneOn = true;
                }
            } else {
                zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
            }
            nu1 = Boolean.valueOf(zIsSpeakerphoneOn);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static void m(Context context, boolean z) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).edit().putBoolean("speaker_after_answer", z).apply();
        } catch (Throwable unused) {
        }
    }

    public static C7241qw n(MayaAccessibilityService mayaAccessibilityService, InterfaceC0139Bi0 interfaceC0139Bi0, C0769Hj2 c0769Hj2) {
        Object nu1;
        EnumC0977Jj2 enumC0977Jj2;
        EnumC0977Jj2 enumC0977Jj3;
        Object next;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            if (rootInActiveWindow != null) {
                CharSequence packageName = rootInActiveWindow.getPackageName();
                String string = packageName != null ? packageName.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (((Boolean) interfaceC0139Bi0.k(string)).booleanValue()) {
                    nu1 = null;
                    for (AccessibilityNodeInfo accessibilityNodeInfo : mayaAccessibilityService.i(C9616zn.h0)) {
                        if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
                            AccessibilityNodeInfo parent = accessibilityNodeInfo;
                            int i = 0;
                            while (true) {
                                if (parent == null || i > 3) {
                                    parent = null;
                                    break;
                                }
                                if (parent.isClickable() && parent.isEnabled()) {
                                    break;
                                }
                                parent = parent.getParent();
                                i++;
                            }
                            if (parent != null) {
                                boolean z = accessibilityNodeInfo.isCheckable() || parent.isCheckable();
                                boolean z2 = accessibilityNodeInfo.isChecked() || parent.isChecked();
                                boolean z3 = accessibilityNodeInfo.isSelected() || parent.isSelected();
                                CharSequence text = accessibilityNodeInfo.getText();
                                String string2 = text != null ? text.toString() : null;
                                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                                List listI = AbstractC6820pM.i(string2, contentDescription != null ? contentDescription.toString() : null);
                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
                                Iterator it = listI.iterator();
                                while (true) {
                                    boolean zHasNext = it.hasNext();
                                    enumC0977Jj2 = EnumC0977Jj2.Q;
                                    enumC0977Jj3 = EnumC0977Jj2.R;
                                    if (!zHasNext) {
                                        break;
                                    }
                                    int iC = AbstractC1081Kj2.c((String) it.next(), c0769Hj2);
                                    if (iC != 1) {
                                        enumC0977Jj3 = EnumC0977Jj2.P;
                                        EnumC0977Jj2 enumC0977Jj4 = EnumC0977Jj2.O;
                                        if (z) {
                                            if (z2) {
                                                enumC0977Jj3 = enumC0977Jj4;
                                            }
                                        } else if (z3) {
                                            enumC0977Jj3 = enumC0977Jj4;
                                        } else {
                                            int iC2 = AbstractC0094Ax.C(iC);
                                            if (iC2 == 2) {
                                                enumC0977Jj2 = enumC0977Jj4;
                                            } else if (iC2 == 3) {
                                                enumC0977Jj2 = enumC0977Jj3;
                                            }
                                            enumC0977Jj3 = enumC0977Jj2;
                                        }
                                    }
                                    arrayList.add(enumC0977Jj3);
                                }
                                Iterator it2 = arrayList.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                } while (((EnumC0977Jj2) next) == enumC0977Jj3);
                                EnumC0977Jj2 enumC0977Jj5 = (EnumC0977Jj2) next;
                                if (enumC0977Jj5 != null) {
                                    if (enumC0977Jj5 != enumC0977Jj2) {
                                        nu1 = new C7241qw(accessibilityNodeInfo, enumC0977Jj5);
                                        break;
                                    }
                                    if (nu1 == null) {
                                        nu1 = new C7241qw(accessibilityNodeInfo, enumC0977Jj5);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    nu1 = null;
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (C7241qw) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a3 -> B:40:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(android.content.Context r10, android.media.AudioManager r11, defpackage.InterfaceC4174fU r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.C9384yw
            if (r0 == 0) goto L13
            r0 = r12
            yw r0 = (defpackage.C9384yw) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            yw r0 = new yw
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.W
            XU r1 = defpackage.XU.O
            int r2 = r0.Y
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 != r4) goto L37
            int r10 = r0.V
            int r11 = r0.U
            jQ1 r2 = r0.T
            android.media.AudioManager r5 = r0.S
            android.content.Context r6 = r0.R
            defpackage.Gg3.i(r12)
            r12 = r5
            r5 = r2
            r2 = r11
            r11 = r6
            goto La6
        L37:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3f:
            defpackage.Gg3.i(r12)
            jQ1 r12 = new jQ1
            r12.<init>()
            r2 = 34
            r5 = r12
            r12 = r11
            r11 = r10
            r10 = r3
        L4d:
            if (r10 >= r2) goto La8
            fv r6 = defpackage.C4291fv.a
            java.lang.Integer r6 = defpackage.C4291fv.f(r11)
            int r7 = i(r12)
            r8 = 2
            if (r6 == 0) goto L6a
            int r6 = r6.intValue()
            if (r6 != r8) goto L64
            r6 = r4
            goto L65
        L64:
            r6 = r3
        L65:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L77
        L6a:
            if (r7 == 0) goto L75
            if (r7 == r4) goto L75
            if (r7 == r8) goto L72
            r6 = 0
            goto L77
        L72:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L77
        L75:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
        L77:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r8 = defpackage.AbstractC2894ag3.b(r6, r7)
            if (r8 == 0) goto L80
            return r7
        L80:
            if (r6 != 0) goto L8c
            int r6 = r5.O
            int r6 = r6 + r4
            r5.O = r6
            r8 = 10
            if (r6 < r8) goto L91
            return r7
        L8c:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.equals(r7)
        L91:
            r0.R = r11
            r0.S = r12
            r0.T = r5
            r0.U = r2
            r0.V = r10
            r0.Y = r4
            r6 = 150(0x96, double:7.4E-322)
            java.lang.Object r6 = defpackage.R03.b(r6, r0)
            if (r6 != r1) goto La6
            return r1
        La6:
            int r10 = r10 + r4
            goto L4d
        La8:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0402Dw.b(android.content.Context, android.media.AudioManager, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(AudioManager audioManager, long j, InterfaceC4174fU interfaceC4174fU) {
        C9652zw c9652zw;
        long jElapsedRealtime;
        C0402Dw c0402Dw;
        if (interfaceC4174fU instanceof C9652zw) {
            c9652zw = (C9652zw) interfaceC4174fU;
            int i = c9652zw.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9652zw.W = i - Integer.MIN_VALUE;
            } else {
                c9652zw = new C9652zw(this, interfaceC4174fU);
            }
        } else {
            c9652zw = new C9652zw(this, interfaceC4174fU);
        }
        Object obj = c9652zw.U;
        XU xu = XU.O;
        int i2 = c9652zw.W;
        if (i2 == 0) {
            Gg3.i(obj);
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
            c0402Dw = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c9652zw.T;
            AudioManager audioManager2 = c9652zw.S;
            c0402Dw = c9652zw.R;
            Gg3.i(obj);
            jElapsedRealtime = j2;
            audioManager = audioManager2;
        }
        do {
            c0402Dw.getClass();
            if (j(audioManager)) {
                return Boolean.TRUE;
            }
            if (SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                return Boolean.FALSE;
            }
            c9652zw.R = c0402Dw;
            c9652zw.S = audioManager;
            c9652zw.T = jElapsedRealtime;
            c9652zw.W = 1;
        } while (R03.b(100L, c9652zw) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070 A[LOOP:0: B:21:0x006a->B:23:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:1: B:28:0x0092->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00d9 -> B:57:0x00fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00f0 -> B:56:0x00f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(defpackage.R8 r13, defpackage.C0769Hj2 r14, defpackage.InterfaceC4174fU r15) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0402Dw.k(R8, Hj2, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0251 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0252  */
    /* JADX WARN: Code duplicated, block: B:105:0x0264  */
    /* JADX WARN: Code duplicated, block: B:106:0x0283  */
    /* JADX WARN: Code duplicated, block: B:108:0x0292  */
    /* JADX WARN: Code duplicated, block: B:110:0x0299  */
    /* JADX WARN: Code duplicated, block: B:111:0x029b  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0212  */
    /* JADX WARN: Code duplicated, block: B:97:0x0215  */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0215, please report this as an issue */
    public final Object l(Context context, EnumC0714Gw enumC0714Gw, boolean z, long j, InterfaceC0035Ai0 interfaceC0035Ai0, String str, InterfaceC4174fU interfaceC4174fU) throws PackageManager.NameNotFoundException {
        C0194Bw c0194Bw;
        Object nu1;
        int i;
        C0506Ew c0506Ew;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        long j2;
        EnumC0714Gw enumC0714Gw2;
        String str2;
        String str3;
        long j3;
        C0402Dw c0402Dw;
        AudioManager audioManager;
        int i2;
        boolean z2;
        AudioManager audioManager2;
        Context context2;
        long j4;
        C0402Dw c0402Dw2;
        String str4;
        EnumC0714Gw enumC0714Gw3;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        AudioManager audioManager3;
        ArrayList arrayList;
        Boolean bool;
        Object objO;
        AudioManager audioManager4;
        Context context3;
        C0402Dw c0402Dw3;
        String str5;
        EnumC0714Gw enumC0714Gw4;
        String str6;
        long jElapsedRealtime;
        Integer numF;
        int i3;
        Boolean bool2;
        Boolean boolValueOf;
        boolean z3;
        Context context4 = context;
        if (interfaceC4174fU instanceof C0194Bw) {
            c0194Bw = (C0194Bw) interfaceC4174fU;
            int i4 = c0194Bw.c0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0194Bw.c0 = i4 - Integer.MIN_VALUE;
            } else {
                c0194Bw = new C0194Bw(this, interfaceC4174fU);
            }
        } else {
            c0194Bw = new C0194Bw(this, interfaceC4174fU);
        }
        Object objB = c0194Bw.a0;
        XU xu = XU.O;
        int i5 = c0194Bw.c0;
        EnumC0714Gw enumC0714Gw5 = EnumC0714Gw.P;
        EnumC0714Gw enumC0714Gw6 = EnumC0714Gw.O;
        if (i5 != 0) {
            if (i5 == 1) {
                long j5 = c0194Bw.Z;
                long j6 = c0194Bw.Y;
                String str7 = c0194Bw.X;
                AudioManager audioManager5 = c0194Bw.W;
                str2 = (String) c0194Bw.V;
                InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) c0194Bw.U;
                enumC0714Gw2 = (EnumC0714Gw) c0194Bw.T;
                context4 = c0194Bw.S;
                C0402Dw c0402Dw4 = c0194Bw.R;
                Gg3.i(objB);
                audioManager = audioManager5;
                c0402Dw = c0402Dw4;
                j2 = j6;
                str3 = str7;
                interfaceC0035Ai1 = interfaceC0035Ai3;
                j3 = j5;
            } else if (i5 == 2) {
                j4 = c0194Bw.Y;
                str4 = c0194Bw.X;
                audioManager3 = c0194Bw.W;
                str2 = (String) c0194Bw.V;
                interfaceC0035Ai2 = (InterfaceC0035Ai0) c0194Bw.U;
                enumC0714Gw3 = (EnumC0714Gw) c0194Bw.T;
                context2 = c0194Bw.S;
                c0402Dw2 = c0194Bw.R;
                Gg3.i(objB);
                enumC0714Gw6 = enumC0714Gw6;
                audioManager2 = audioManager3;
                interfaceC0035Ai1 = interfaceC0035Ai2;
                enumC0714Gw2 = enumC0714Gw3;
                str3 = str4;
                if (interfaceC0035Ai1 != null) {
                    EnumC0714Gw enumC0714Gw7 = (EnumC0714Gw) interfaceC0035Ai1.a();
                    if (enumC0714Gw2 != enumC0714Gw5 || enumC0714Gw7 == enumC0714Gw5) {
                        enumC0714Gw4 = enumC0714Gw5;
                    } else {
                        EnumC0714Gw enumC0714Gw8 = enumC0714Gw6;
                        enumC0714Gw4 = (enumC0714Gw2 == enumC0714Gw8 || enumC0714Gw7 == enumC0714Gw8) ? enumC0714Gw8 : EnumC0714Gw.Q;
                    }
                    if (enumC0714Gw4 == enumC0714Gw5) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("CALL speaker left alone — he said no speaker (heard once the call was up" + str2 + ")");
                        return new JZ(1);
                    }
                }
                arrayList = new ArrayList();
                c0194Bw.R = c0402Dw2;
                c0194Bw.S = context2;
                c0194Bw.T = audioManager2;
                c0194Bw.U = str3;
                c0194Bw.V = arrayList;
                bool = null;
                c0194Bw.W = null;
                c0194Bw.X = null;
                c0194Bw.Y = j4;
                c0194Bw.c0 = 3;
                objO = c0402Dw2.o(context2, audioManager2, arrayList, c0194Bw);
                if (objO == xu) {
                    return xu;
                }
                audioManager4 = audioManager2;
                context3 = context2;
                objB = objO;
                c0402Dw3 = c0402Dw2;
                str5 = str3;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j4 = c0194Bw.Y;
                arrayList = (ArrayList) c0194Bw.V;
                str5 = (String) c0194Bw.U;
                audioManager4 = (AudioManager) c0194Bw.T;
                context3 = c0194Bw.S;
                c0402Dw3 = c0194Bw.R;
                Gg3.i(objB);
                bool = null;
            }
            str6 = (String) objB;
            jElapsedRealtime = SystemClock.elapsedRealtime() - j4;
            if (str6 != null) {
                File file2 = AbstractC3806e6.a;
                StringBuilder sbM = AbstractC0094Ax.m("CALL speaker on — via=", str6, " after=", jElapsedRealtime);
                sbM.append("ms (");
                sbM.append(str5);
                sbM.append(")");
                AbstractC3806e6.c(sbM.toString());
                return new LZ(str6);
            }
            C4291fv c4291fv = C4291fv.a;
            numF = C4291fv.f(context3);
            c0402Dw3.getClass();
            i3 = i(audioManager4);
            if (numF != null) {
                if (numF.intValue() == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf = Boolean.valueOf(z3);
            } else {
                if (i3 != 0 || i3 == 1) {
                    bool2 = Boolean.FALSE;
                } else {
                    bool2 = i3 != 2 ? bool : Boolean.TRUE;
                }
                boolValueOf = bool2;
            }
            if (AbstractC2894ag3.b(boolValueOf, Boolean.FALSE)) {
                File file3 = AbstractC3806e6.a;
                StringBuilder sbL = AbstractC0094Ax.l("CALL speaker left alone — the call ended first, after=", jElapsedRealtime, "ms (", str5);
                sbL.append(")");
                AbstractC3806e6.c(sbL.toString());
                return new JZ(5);
            }
            File file4 = AbstractC3806e6.a;
            StringBuilder sbM2 = AbstractC0094Ax.m("CALL speaker NOT on — ", AbstractC6552oM.Q(arrayList, " ", null, null, null, 62), " after=", jElapsedRealtime);
            sbM2.append("ms (");
            sbM2.append(str5);
            sbM2.append(")");
            AbstractC3806e6.c(sbM2.toString());
            return new KZ(arrayList.contains("notification=no-access"), arrayList.contains("screen=no-accessibility"));
        }
        Gg3.i(objB);
        Object systemService = context4.getSystemService("audio");
        AudioManager audioManager6 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager6 == null) {
            return IZ.a;
        }
        try {
            AudioDeviceInfo[] devices = audioManager6.getDevices(2);
            int length = devices.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    z2 = false;
                    break;
                }
                if (e.contains(Integer.valueOf(devices[i6].getType()))) {
                    z2 = true;
                    break;
                }
                i6++;
            }
            nu1 = Boolean.valueOf(z2);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        if (enumC0714Gw == enumC0714Gw5) {
            i = 0;
            c0506Ew = new C0506Ew(false, "he said no speaker");
        } else {
            i = 0;
            if (enumC0714Gw == enumC0714Gw6) {
                c0506Ew = new C0506Ew(true, "he said speaker");
            } else if (z) {
                c0506Ew = zBooleanValue ? new C0506Ew(false, "a headset is connected") : new C0506Ew(true, "the setting is on");
            } else {
                c0506Ew = new C0506Ew(false, "the setting is off");
            }
        }
        String strH = NK.h(new StringBuilder(), c0506Ew.b, str);
        if (!c0506Ew.a) {
            File file5 = AbstractC3806e6.a;
            AbstractC3806e6.c("CALL speaker left alone — " + strH);
            if (enumC0714Gw == enumC0714Gw5) {
                i2 = 1;
            } else if (enumC0714Gw == enumC0714Gw6) {
                i2 = i;
            } else if (!z) {
                i2 = 2;
            } else if (zBooleanValue) {
                i2 = 3;
            } else {
                i2 = i;
            }
            return new JZ(i2 == 0 ? 1 : i2);
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        c0194Bw.R = this;
        c0194Bw.S = context4;
        c0194Bw.T = enumC0714Gw;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        c0194Bw.U = interfaceC0035Ai1;
        c0194Bw.V = str;
        c0194Bw.W = audioManager6;
        c0194Bw.X = strH;
        j2 = j;
        c0194Bw.Y = j2;
        c0194Bw.Z = jElapsedRealtime2;
        c0194Bw.c0 = 1;
        objB = b(context4, audioManager6, c0194Bw);
        if (objB == xu) {
            return xu;
        }
        enumC0714Gw2 = enumC0714Gw;
        str2 = str;
        str3 = strH;
        j3 = jElapsedRealtime2;
        AudioManager audioManager7 = audioManager6;
        c0402Dw = this;
        audioManager = audioManager7;
        if (!((Boolean) objB).booleanValue()) {
            File file6 = AbstractC3806e6.a;
            AbstractC3806e6.c("CALL speaker left alone — the call did not connect (" + str3 + ")");
            return new JZ(4);
        }
        if (j2 > 0) {
            c0194Bw.R = c0402Dw;
            c0194Bw.S = context4;
            c0194Bw.T = enumC0714Gw2;
            c0194Bw.U = interfaceC0035Ai1;
            c0194Bw.V = str2;
            c0194Bw.W = audioManager;
            c0194Bw.X = str3;
            c0194Bw.Y = j3;
            AudioManager audioManager8 = audioManager;
            c0194Bw.c0 = 2;
            if (R03.b(j2, c0194Bw) == xu) {
                return xu;
            }
            str4 = str3;
            enumC0714Gw3 = enumC0714Gw2;
            interfaceC0035Ai2 = interfaceC0035Ai1;
            audioManager3 = audioManager8;
            C0402Dw c0402Dw5 = c0402Dw;
            context2 = context4;
            j4 = j3;
            c0402Dw2 = c0402Dw5;
            audioManager2 = audioManager3;
            interfaceC0035Ai1 = interfaceC0035Ai2;
            enumC0714Gw2 = enumC0714Gw3;
            str3 = str4;
        } else {
            audioManager2 = audioManager;
            C0402Dw c0402Dw6 = c0402Dw;
            context2 = context4;
            j4 = j3;
            c0402Dw2 = c0402Dw6;
        }
        if (interfaceC0035Ai1 != null) {
            EnumC0714Gw enumC0714Gw9 = (EnumC0714Gw) interfaceC0035Ai1.a();
            if (enumC0714Gw2 != enumC0714Gw5) {
                enumC0714Gw4 = enumC0714Gw5;
            } else {
                enumC0714Gw4 = enumC0714Gw5;
            }
            if (enumC0714Gw4 == enumC0714Gw5) {
                File file7 = AbstractC3806e6.a;
                AbstractC3806e6.c("CALL speaker left alone — he said no speaker (heard once the call was up" + str2 + ")");
                return new JZ(1);
            }
        }
        arrayList = new ArrayList();
        c0194Bw.R = c0402Dw2;
        c0194Bw.S = context2;
        c0194Bw.T = audioManager2;
        c0194Bw.U = str3;
        c0194Bw.V = arrayList;
        bool = null;
        c0194Bw.W = null;
        c0194Bw.X = null;
        c0194Bw.Y = j4;
        c0194Bw.c0 = 3;
        objO = c0402Dw2.o(context2, audioManager2, arrayList, c0194Bw);
        if (objO == xu) {
            return xu;
        }
        audioManager4 = audioManager2;
        context3 = context2;
        objB = objO;
        c0402Dw3 = c0402Dw2;
        str5 = str3;
        str6 = (String) objB;
        jElapsedRealtime = SystemClock.elapsedRealtime() - j4;
        if (str6 != null) {
            File file8 = AbstractC3806e6.a;
            StringBuilder sbM3 = AbstractC0094Ax.m("CALL speaker on — via=", str6, " after=", jElapsedRealtime);
            sbM3.append("ms (");
            sbM3.append(str5);
            sbM3.append(")");
            AbstractC3806e6.c(sbM3.toString());
            return new LZ(str6);
        }
        C4291fv c4291fv2 = C4291fv.a;
        numF = C4291fv.f(context3);
        c0402Dw3.getClass();
        i3 = i(audioManager4);
        if (numF != null) {
            if (numF.intValue() == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolValueOf = Boolean.valueOf(z3);
        } else {
            if (i3 != 0) {
                bool2 = Boolean.FALSE;
            } else {
                bool2 = Boolean.FALSE;
            }
            boolValueOf = bool2;
        }
        if (AbstractC2894ag3.b(boolValueOf, Boolean.FALSE)) {
            File file9 = AbstractC3806e6.a;
            StringBuilder sbL2 = AbstractC0094Ax.l("CALL speaker left alone — the call ended first, after=", jElapsedRealtime, "ms (", str5);
            sbL2.append(")");
            AbstractC3806e6.c(sbL2.toString());
            return new JZ(5);
        }
        File file10 = AbstractC3806e6.a;
        StringBuilder sbM4 = AbstractC0094Ax.m("CALL speaker NOT on — ", AbstractC6552oM.Q(arrayList, " ", null, null, null, 62), " after=", jElapsedRealtime);
        sbM4.append("ms (");
        sbM4.append(str5);
        sbM4.append(")");
        AbstractC3806e6.c(sbM4.toString());
        return new KZ(arrayList.contains("notification=no-access"), arrayList.contains("screen=no-accessibility"));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:116:0x0301 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x030f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0316  */
    /* JADX WARN: Code duplicated, block: B:126:0x0321  */
    /* JADX WARN: Code duplicated, block: B:128:0x0329  */
    /* JADX WARN: Code duplicated, block: B:129:0x032c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0336  */
    /* JADX WARN: Code duplicated, block: B:132:0x0339  */
    /* JADX WARN: Code duplicated, block: B:135:0x033d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0351  */
    /* JADX WARN: Code duplicated, block: B:145:0x035c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x0376  */
    /* JADX WARN: Code duplicated, block: B:152:0x0385  */
    /* JADX WARN: Code duplicated, block: B:154:0x038c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0395  */
    /* JADX WARN: Code duplicated, block: B:159:0x0399 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:168:0x03c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:175:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:176:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x03e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:188:0x0410 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:189:0x0411  */
    /* JADX WARN: Code duplicated, block: B:192:0x041a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x041b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0426  */
    /* JADX WARN: Code duplicated, block: B:196:0x0429  */
    /* JADX WARN: Code duplicated, block: B:198:0x042c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:200:0x0434 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:207:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0301 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[LOOP:0: B:109:0x02dc->B:213:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0138 A[Catch: Exception -> 0x013e, TryCatch #0 {Exception -> 0x013e, blocks: (B:22:0x010f, B:24:0x0117, B:25:0x011f, B:27:0x0125, B:31:0x0134, B:33:0x0138, B:34:0x013b), top: B:203:0x010f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0167  */
    /* JADX WARN: Code duplicated, block: B:46:0x0177 A[Catch: all -> 0x017a, TryCatch #3 {all -> 0x017a, blocks: (B:44:0x016f, B:46:0x0177, B:51:0x017f), top: B:209:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x017c  */
    /* JADX WARN: Code duplicated, block: B:51:0x017f A[Catch: all -> 0x017a, TRY_LEAVE, TryCatch #3 {all -> 0x017a, blocks: (B:44:0x016f, B:46:0x0177, B:51:0x017f), top: B:209:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0184  */
    /* JADX WARN: Code duplicated, block: B:58:0x0190  */
    /* JADX WARN: Code duplicated, block: B:67:0x01af  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x021e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x021f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0230  */
    /* JADX WARN: Code duplicated, block: B:77:0x0237  */
    /* JADX WARN: Code duplicated, block: B:79:0x023f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0242  */
    /* JADX WARN: Code duplicated, block: B:83:0x0248  */
    /* JADX WARN: Code duplicated, block: B:85:0x0252  */
    /* JADX WARN: Code duplicated, block: B:87:0x026a  */
    /* JADX WARN: Code duplicated, block: B:89:0x026e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0288  */
    /* JADX WARN: Code duplicated, block: B:92:0x0290  */
    /* JADX WARN: Code duplicated, block: B:93:0x0297  */
    /* JADX WARN: Code duplicated, block: B:95:0x029f  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x02b7  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
          (r3v7 java.lang.Object) from 0x0134: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:30:0x0133, B:29:0x0132] A[DONT_GENERATE, DONT_INLINE]
          (r3v7 java.lang.Object) from 0x012a: CHECK_CAST (android.media.AudioDeviceInfo) (r3v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object o(android.content.Context r24, android.media.AudioManager r25, java.util.ArrayList r26, defpackage.InterfaceC4174fU r27) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instruction units count: 1098
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0402Dw.o(android.content.Context, android.media.AudioManager, java.util.ArrayList, fU):java.lang.Object");
    }
}
