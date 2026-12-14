package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AJ2 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("set_torch", "set_volume", "adjust_volume", "get_sound_status", "set_brightness", "set_auto_brightness", "set_ringer_mode", "type_text", "fill_form", "press_keys", "lock_device", "get_battery_status", "read_clipboard", "write_clipboard", "take_screenshot", "open_wifi_settings", "open_bluetooth_settings", "open_hotspot_settings", "disable_battery_optimization", "open_settings", "settings_toggle", "compose_email", "wait");
    public volatile S82 c;

    public AJ2(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006e -> B:54:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object m(defpackage.AJ2 r10, android.view.accessibility.AccessibilityNodeInfo r11, java.lang.String r12, com.getmaya.android.automation.MayaAccessibilityService r13, java.lang.String r14, defpackage.InterfaceC4174fU r15) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AJ2.m(AJ2, android.view.accessibility.AccessibilityNodeInfo, java.lang.String, com.getmaya.android.automation.MayaAccessibilityService, java.lang.String, fU):java.lang.Object");
    }

    public static JSONObject n(R82 r82, boolean z, AbstractC0069Aq2 abstractC0069Aq2) throws JSONException {
        C0173Bq2 c0173Bq2;
        String strF;
        List list = AbstractC0485Eq2.a;
        String str = z ? "on" : "off";
        boolean z2 = abstractC0069Aq2 instanceof C8291uq2;
        String str2 = r82.O;
        if (z2) {
            StringBuilder sbC = AbstractC2868ab2.c(str2, " ", str, " kar diya - phone khud bata raha hai ki ab ", str);
            sbC.append(" hai.");
            c0173Bq2 = new C0173Bq2(sbC.toString(), null, true);
        } else if (abstractC0069Aq2 instanceof C8023tq2) {
            c0173Bq2 = ((C8023tq2) abstractC0069Aq2).a ? new C0173Bq2(AbstractC7055qD2.k(str2, " ka switch screen pe pehle se ", str, " dikh raha hai, isliye kuch dabaya nahi."), "nothing_to_do", true) : new C0173Bq2(AbstractC7055qD2.k(str2, " pehle se ", str, " hai, kuch badalna nahi pada."), "nothing_to_do", true);
        } else if (abstractC0069Aq2.equals(C9363yq2.a)) {
            StringBuilder sbC2 = AbstractC2868ab2.c(str2, " ", str, " NAHI hua: uska switch main khud nahi daba paayi. ", str2);
            AbstractC0707Gu0.p(sbC2, " ka page screen pe khula hai - user se bolo wahan ", str2, " wala switch khud ", str);
            sbC2.append(" kar de. 'Kar diya' mat bolo.");
            c0173Bq2 = new C0173Bq2(sbC2.toString(), "opened_panel", false);
        } else {
            if (abstractC0069Aq2 instanceof C9631zq2) {
                strF = ((C9631zq2) abstractC0069Aq2).a.a(z) ? AbstractC6079mb1.e(" (screen pe switch ", str, " dikh raha hai, par phone ne maana nahi)") : "";
                StringBuilder sbC3 = AbstractC2868ab2.c(str2, " ", str, " karne ki koshish ki, par phone abhi bhi ", str);
                AbstractC0707Gu0.p(sbC3, " nahi bata raha - ", str, " NAHI hua", strF);
                sbC3.append(". Ho sakta hai phone ne screen pe kuch poocha ho ya mana kiya ho: user ek baar screen dekh le. Dobara mat dabana, 'kar diya' mat bolo.");
                c0173Bq2 = new C0173Bq2(sbC3.toString(), "pressed_not_confirmed", false);
            } else if (abstractC0069Aq2.equals(C9363yq2.c)) {
                c0173Bq2 = new C0173Bq2(AbstractC7055qD2.k(str2, " ka switch dabaya aur screen pe ab ", str, " dikh raha hai, par is phone pe system se pakka nahi kar saki. User ko bolo ek nazar dekh le; pakka 'ho gaya' mat bolo."), "unverified", true);
            } else if (abstractC0069Aq2.equals(C9363yq2.b)) {
                c0173Bq2 = new C0173Bq2(AbstractC7055qD2.k(str2, " ka switch dabaya, par is phone pe na system se pata chal raha hai na screen se ki ", str, " hua ya nahi. User ko bolo dekh ke bata de; 'ho gaya' mat bolo, aur dobara mat dabana."), "unverified", true);
            } else if (abstractC0069Aq2 instanceof C8827wq2) {
                C8827wq2 c8827wq2 = (C8827wq2) abstractC0069Aq2;
                strF = c8827wq2.b ? AbstractC6079mb1.f(" Tab tak ", str2, " ka page kholne ko bhej diya hai: dikhe to user wahan khud ", str, " kar le.") : "";
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                sb.append(" NAHI hua. ");
                c0173Bq2 = new C0173Bq2(NK.h(sb, c8827wq2.c, strF), "needs_permission", false);
            } else if (abstractC0069Aq2 instanceof C8559vq2) {
                StringBuilder sbC4 = AbstractC2868ab2.c(str2, " ", str, " NAHI hua: phone lock hai (ya screen band hai), switch tak nahi pahunch sakti. ", ((C8559vq2) abstractC0069Aq2).a ? AbstractC3708dj.j(str2, " ka page kholne ko bhej diya hai, unlock karte hi saamne hoga. ") : "");
                sbC4.append("Unlock karke phir bolo.");
                c0173Bq2 = new C0173Bq2(sbC4.toString(), "needs_permission", false);
            } else {
                if (!(abstractC0069Aq2 instanceof C9095xq2)) {
                    throw new C6288nN();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                sb2.append(" NAHI hua: ");
                c0173Bq2 = new C0173Bq2(NK.h(sb2, ((C9095xq2) abstractC0069Aq2).a, " Kuch badla nahi."), "blocked_by_os", false);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", c0173Bq2.a);
        jSONObject.put("message", c0173Bq2.b);
        String str3 = c0173Bq2.c;
        if (str3 != null && !AbstractC8011tn2.o(str3)) {
            jSONObject.put("_reason", str3);
        }
        return jSONObject;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:193:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:253:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:255:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:257:0x0606  */
    /* JADX WARN: Code duplicated, block: B:268:0x0646  */
    /* JADX WARN: Code duplicated, block: B:270:0x0657 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:271:0x0658 A[PHI: r3
  0x0658: PHI (r3v86 java.lang.Object) = (r3v85 java.lang.Object), (r3v1 java.lang.Object) binds: [B:269:0x0655, B:16:0x004b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x06f5, code lost:
    
        if (r1.equals("decrease") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x06ff, code lost:
    
        if (r1.equals("raise") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0703, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x070c, code lost:
    
        if (r1.equals("lower") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0716, code lost:
    
        if (r1.equals("increase") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0720, code lost:
    
        if (r1.equals("mute") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x072a, code lost:
    
        if (r1.equals("full") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0734, code lost:
    
        if (r1.equals("down") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x073d, code lost:
    
        if (r1.equals("max") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0746, code lost:
    
        if (r1.equals("kam") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x074f, code lost:
    
        if (r1.equals("100") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0752, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0753, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x075c, code lost:
    
        if (r1.equals("up") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0765, code lost:
    
        if (r1.equals("0") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x076e, code lost:
    
        if (r1.equals("-") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0771, code lost:
    
        r1 = r7 - java.lang.Math.round(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x077e, code lost:
    
        if (r1.equals("+") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0785, code lost:
    
        if (r1.equals("silent") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0788, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0790, code lost:
    
        if (r1.equals("badhao") == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x079b, code lost:
    
        r1 = java.lang.Math.round(r2) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x07a3, code lost:
    
        r1 = defpackage.AbstractC9316yf3.i(r1, r4, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x07a9, code lost:
    
        r3.setStreamVolume(3, r1, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x07ac, code lost:
    
        if (r6 <= 0) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x07ae, code lost:
    
        r1 = (r1 * 100) / r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x07b7, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x07b8, code lost:
    
        r2 = new org.json.JSONObject();
        r2.put("success", true);
        r2.put("message", "Media volume " + r1 + "% 🔊");
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x07d9, code lost:
    
        r2 = defpackage.AbstractC0094Ax.r("success", "message", "Volume change ke liye Do-Not-Disturb access chahiye ho sakta hai.", false);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r26, org.json.JSONObject r27, defpackage.InterfaceC4174fU r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AJ2.b(java.lang.String, org.json.JSONObject, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("set_torch"), C7854tC2.a("set_volume"), C7854tC2.a("adjust_volume"), C7854tC2.a("get_sound_status"), C7854tC2.a("set_brightness"), C7854tC2.a("set_auto_brightness"), C7854tC2.a("set_ringer_mode"), C7854tC2.a("type_text"), C7854tC2.a("fill_form"), C7854tC2.a("press_keys"), C7854tC2.a("get_battery_status"), C7854tC2.a("read_clipboard"), C7854tC2.a("write_clipboard"), C7854tC2.a("lock_device"), C7854tC2.a("take_screenshot"), C7854tC2.a("open_wifi_settings"), C7854tC2.a("open_bluetooth_settings"), C7854tC2.a("open_hotspot_settings"), C7854tC2.a("disable_battery_optimization"), C7854tC2.a("open_settings"), C7854tC2.a("settings_toggle"), C7854tC2.a("compose_email"), C7854tC2.a("wait"));
    }

    /* JADX WARN: Code duplicated, block: B:280:0x0707  */
    /* JADX WARN: Code duplicated, block: B:282:0x071f  */
    /* JADX WARN: Code duplicated, block: B:283:0x072b  */
    /* JADX WARN: Code duplicated, block: B:285:0x074b  */
    /* JADX WARN: Code duplicated, block: B:288:0x0759  */
    /* JADX WARN: Code duplicated, block: B:295:0x07d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:296:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:298:0x07f0 A[EDGE_INSN: B:298:0x07f0->B:299:0x080f BREAK  A[LOOP:0: B:278:0x0701->B:289:0x0779]] */
    /* JADX WARN: Code duplicated, block: B:301:0x0848 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:302:0x0849  */
    /* JADX WARN: Code duplicated, block: B:305:0x0860  */
    /* JADX WARN: Code duplicated, block: B:309:0x086f  */
    /* JADX WARN: Code duplicated, block: B:313:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:316:0x0903  */
    /* JADX WARN: Code duplicated, block: B:319:0x0926  */
    /* JADX WARN: Code duplicated, block: B:322:0x094b  */
    /* JADX WARN: Code duplicated, block: B:325:0x0973  */
    /* JADX WARN: Code duplicated, block: B:328:0x097a  */
    /* JADX WARN: Code duplicated, block: B:331:0x0985  */
    /* JADX WARN: Code duplicated, block: B:332:0x098c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0997  */
    /* JADX WARN: Code duplicated, block: B:343:0x078b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0883 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x0785 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:302:0x0849 -> B:303:0x0858). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.lang.String r46, defpackage.InterfaceC4174fU r47) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 2468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AJ2.d(java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(InterfaceC4174fU interfaceC4174fU) {
        C6275nJ2 c6275nJ2;
        String str;
        if (interfaceC4174fU instanceof C6275nJ2) {
            c6275nJ2 = (C6275nJ2) interfaceC4174fU;
            int i = c6275nJ2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6275nJ2.T = i - Integer.MIN_VALUE;
            } else {
                c6275nJ2 = new C6275nJ2(this, interfaceC4174fU);
            }
        } else {
            c6275nJ2 = new C6275nJ2(this, interfaceC4174fU);
        }
        Object objA = c6275nJ2.R;
        XU xu = XU.O;
        int i2 = c6275nJ2.T;
        if (i2 == 0) {
            Gg3.i(objA);
            String strD = UH0.d(UH0.a, 0L, 3);
            if (strD == null) {
                strD = "";
            }
            if (!AbstractC8011tn2.o(strD)) {
                ArrayList<String> arrayListG = AbstractC5269ja0.g(strD);
                int i3 = 0;
                for (String str2 : arrayListG) {
                    i3++;
                    if (AbstractC2894ag3.b(str2, "facelock") || AbstractC2894ag3.b(str2, "faceunlock") || ((str = (String) AbstractC6552oM.L(i3, arrayListG)) != null && AbstractC5269ja0.c(str2) && (AbstractC5269ja0.H.contains(str) || AbstractC5269ja0.I.contains(str)))) {
                        return AbstractC0094Ax.r("success", "message", "Phone lock NAHI kiya: user Maya ke Face Lock ki baat kar raha hai. Face Lock Settings → Advanced → Faces me hai, awaaz se nahi badalta.", false);
                    }
                }
            }
            if (Build.VERSION.SDK_INT < 28) {
                return AbstractC0094Ax.r("success", "message", "Phone lock karne ke liye Android 9+ chahiye.", false);
            }
            C3775e c3775e = C3775e.a;
            c6275nJ2.T = 1;
            objA = C3775e.a.a(2500L, c6275nJ2);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            return AbstractC0094Ax.r("success", "message", C3775e.f(), false);
        }
        return mayaAccessibilityService.performGlobalAction(8) ? AbstractC0094Ax.r("success", "message", "Phone lock kar diya 🔒", true) : AbstractC0094Ax.r("success", "message", "Lock nahi ho paya.", false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:28:0x00a6->B:54:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C6543oJ2 c6543oJ2;
        String strK;
        String str3;
        Object objA;
        int i;
        String str4;
        C6543oJ2 c6543oJ3;
        String str5;
        MayaAccessibilityService mayaAccessibilityService;
        int i2;
        long jCurrentTimeMillis;
        int i3;
        String strK2;
        if (interfaceC4174fU instanceof C6543oJ2) {
            c6543oJ2 = (C6543oJ2) interfaceC4174fU;
            int i4 = c6543oJ2.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c6543oJ2.Y = i4 - Integer.MIN_VALUE;
            } else {
                c6543oJ2 = new C6543oJ2(this, interfaceC4174fU);
            }
        } else {
            c6543oJ2 = new C6543oJ2(this, interfaceC4174fU);
        }
        Object obj = c6543oJ2.W;
        XU xu = XU.O;
        int i5 = c6543oJ2.Y;
        if (i5 != 0) {
            if (i5 == 1) {
                strK = c6543oJ2.S;
                String str6 = c6543oJ2.R;
                Gg3.i(obj);
                objA = obj;
                str3 = str6;
            } else {
                if (i5 == 2) {
                    jCurrentTimeMillis = c6543oJ2.V;
                    i2 = c6543oJ2.U;
                    mayaAccessibilityService = c6543oJ2.T;
                    str5 = c6543oJ2.S;
                    String str7 = c6543oJ2.R;
                    Gg3.i(obj);
                    c6543oJ3 = c6543oJ2;
                    str4 = str7;
                    while (System.currentTimeMillis() < jCurrentTimeMillis) {
                        strK2 = mayaAccessibilityService.k();
                        if (strK2 == null && !strK2.equals(str5)) {
                            i2 = 1;
                            break;
                        }
                        c6543oJ3.R = str4;
                        c6543oJ3.S = str5;
                        c6543oJ3.T = mayaAccessibilityService;
                        c6543oJ3.U = i2;
                        c6543oJ3.V = jCurrentTimeMillis;
                        c6543oJ3.Y = 2;
                        if (R03.b(150L, c6543oJ3) == xu) {
                            return xu;
                        }
                    }
                    if (i2 != 0) {
                        c6543oJ3.R = str4;
                        c6543oJ3.S = null;
                        c6543oJ3.T = null;
                        c6543oJ3.U = i2;
                        c6543oJ3.Y = 3;
                        if (R03.b(350L, c6543oJ3) == xu) {
                            return xu;
                        }
                        i3 = i2;
                    } else {
                        str3 = str4;
                        i = i2;
                    }
                    return i != 0 ? AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str3, " settings screen pe aa gayi. [NOTE — ye user ko mat bolo] Ab switch khud dabao: read_screen_elements → toggle ka [currently ON/OFF] dekho → zarurat ho to tap_element(id=N). Panel khol dena kaam poora nahi hai; user ko sirf final natija batao."), true) : AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str3, " settings launch kar di par wo abhi screen pe nahi dikhi. [NOTE — ye user ko mat bolo] Kuch tap mat karo, pehle read_screen_elements se confirm karo."), true);
                }
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c6543oJ2.U;
                str4 = c6543oJ2.R;
                Gg3.i(obj);
            }
            str3 = str4;
            i = i3;
            if (i != 0) {
            }
        }
        Gg3.i(obj);
        YZ1.b();
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
        strK = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
        this.a.startActivity(new Intent(str).addFlags(268435456));
        str3 = str2;
        c6543oJ2.R = str3;
        c6543oJ2.S = strK;
        c6543oJ2.Y = 1;
        objA = C3775e.a.a(2500L, c6543oJ2);
        if (objA == xu) {
            return xu;
        }
        MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) objA;
        i = 0;
        if (mayaAccessibilityService4 != null) {
            C6543oJ2 c6543oJ4 = c6543oJ2;
            str4 = str3;
            c6543oJ3 = c6543oJ4;
            str5 = strK;
            mayaAccessibilityService = mayaAccessibilityService4;
            i2 = 0;
            jCurrentTimeMillis = System.currentTimeMillis() + 3000;
            while (System.currentTimeMillis() < jCurrentTimeMillis) {
                strK2 = mayaAccessibilityService.k();
                if (strK2 == null) {
                }
                c6543oJ3.R = str4;
                c6543oJ3.S = str5;
                c6543oJ3.T = mayaAccessibilityService;
                c6543oJ3.U = i2;
                c6543oJ3.V = jCurrentTimeMillis;
                c6543oJ3.Y = 2;
                if (R03.b(150L, c6543oJ3) == xu) {
                    return xu;
                }
            }
            if (i2 != 0) {
                c6543oJ3.R = str4;
                c6543oJ3.S = null;
                c6543oJ3.T = null;
                c6543oJ3.U = i2;
                c6543oJ3.Y = 3;
                if (R03.b(350L, c6543oJ3) == xu) {
                    return xu;
                }
                i3 = i2;
                str3 = str4;
                i = i3;
            } else {
                str3 = str4;
                i = i2;
            }
        }
        if (i != 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:71:0x0109  */
    /* JADX WARN: Code duplicated, block: B:74:0x0119  */
    /* JADX WARN: Code duplicated, block: B:77:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0129 A[PHI: r7
  0x0129: PHI (r7v34 java.lang.Object) = (r7v29 java.lang.Object), (r7v1 java.lang.Object) binds: [B:76:0x0126, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6811pJ2 c6811pJ2;
        AJ2 aj2;
        String str2;
        String string;
        if (interfaceC4174fU instanceof C6811pJ2) {
            c6811pJ2 = (C6811pJ2) interfaceC4174fU;
            int i = c6811pJ2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6811pJ2.V = i - Integer.MIN_VALUE;
            } else {
                c6811pJ2 = new C6811pJ2(this, interfaceC4174fU);
            }
        } else {
            c6811pJ2 = new C6811pJ2(this, interfaceC4174fU);
        }
        Object objO = c6811pJ2.T;
        XU xu = XU.O;
        int i2 = c6811pJ2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c6811pJ2.S;
                aj2 = c6811pJ2.R;
                Gg3.i(objO);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objO);
            }
            return objO;
        }
        Gg3.i(objO);
        R82 r82F = T82.f(str);
        if (r82F != null) {
            c6811pJ2.R = this;
            c6811pJ2.S = str;
            c6811pJ2.V = 1;
            objO = o(r82F, "open_settings", c6811pJ2);
            if (objO == xu) {
                return xu;
            }
            aj2 = this;
        } else {
            aj2 = this;
        }
        C7191qj1.z("settings: " + str);
        switch (AbstractC5868ln2.s0(str.toLowerCase(Locale.ROOT)).toString()) {
            case "volume":
                str2 = "android.settings.SOUND_SETTINGS";
                break;
            case "battery":
                str2 = "android.settings.BATTERY_SAVER_SETTINGS";
                break;
            case "app":
                str2 = "android.settings.APPLICATION_SETTINGS";
                break;
            case "gps":
                str2 = "android.settings.LOCATION_SOURCE_SETTINGS";
                break;
            case "apps":
                str2 = "android.settings.APPLICATION_SETTINGS";
                break;
            case "wifi":
                str2 = "android.settings.WIFI_SETTINGS";
                break;
            case "sound":
                str2 = "android.settings.SOUND_SETTINGS";
                break;
            case "wi-fi":
                str2 = "android.settings.WIFI_SETTINGS";
                break;
            case "brightness":
            case "display":
                str2 = "android.settings.DISPLAY_SETTINGS";
                break;
            case "location":
                str2 = "android.settings.LOCATION_SOURCE_SETTINGS";
                break;
            case "bluetooth":
                str2 = "android.settings.BLUETOOTH_SETTINGS";
                break;
            default:
                str2 = "android.settings.SETTINGS";
                break;
        }
        string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = "Settings";
        }
        c6811pJ2.R = null;
        c6811pJ2.S = null;
        c6811pJ2.V = 2;
        objO = aj2.f(str2, string, c6811pJ2);
        if (objO == xu) {
            return xu;
        }
        return objO;
        JSONObject jSONObject = (JSONObject) objO;
        if (jSONObject != null) {
            return jSONObject;
        }
        C7191qj1.z("settings: " + str);
        switch (AbstractC5868ln2.s0(str.toLowerCase(Locale.ROOT)).toString()) {
            case -810883302:
                if (r7.equals("volume")) {
                    str2 = "android.settings.SOUND_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case -331239923:
                if (r7.equals("battery")) {
                    str2 = "android.settings.BATTERY_SAVER_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 96801:
                if (r7.equals("app")) {
                    str2 = "android.settings.APPLICATION_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 102570:
                if (r7.equals("gps")) {
                    str2 = "android.settings.LOCATION_SOURCE_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 3000946:
                if (r7.equals("apps")) {
                    str2 = "android.settings.APPLICATION_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 3649301:
                if (r7.equals("wifi")) {
                    str2 = "android.settings.WIFI_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 109627663:
                if (r7.equals("sound")) {
                    str2 = "android.settings.SOUND_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 113073566:
                if (r7.equals("wi-fi")) {
                    str2 = "android.settings.WIFI_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 648162385:
                if (r7.equals("brightness")) {
                    str2 = "android.settings.DISPLAY_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 1671764162:
                if (r7.equals("display")) {
                    str2 = "android.settings.DISPLAY_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 1901043637:
                if (r7.equals("location")) {
                    str2 = "android.settings.LOCATION_SOURCE_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            case 1968882350:
                if (r7.equals("bluetooth")) {
                    str2 = "android.settings.BLUETOOTH_SETTINGS";
                } else {
                    str2 = "android.settings.SETTINGS";
                }
                break;
            default:
                str2 = "android.settings.SETTINGS";
                break;
        }
        string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = "Settings";
        }
        c6811pJ2.R = null;
        c6811pJ2.S = null;
        c6811pJ2.V = 2;
        objO = aj2.f(str2, string, c6811pJ2);
        if (objO == xu) {
            return xu;
        }
        return objO;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0318  */
    /* JADX WARN: Code duplicated, block: B:105:0x0323 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0324  */
    /* JADX WARN: Code duplicated, block: B:109:0x032e  */
    /* JADX WARN: Code duplicated, block: B:111:0x036f  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:122:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0232  */
    /* JADX WARN: Code duplicated, block: B:76:0x023d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0258 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0259  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x026e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0324 -> B:107:0x0326). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.lang.String r28, defpackage.InterfaceC4174fU r29) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1120
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AJ2.h(java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7346rJ2 c7346rJ2;
        String string;
        ClipData.Item itemAt;
        CharSequence text;
        CharSequence text2;
        String string2;
        String string3;
        if (interfaceC4174fU instanceof C7346rJ2) {
            c7346rJ2 = (C7346rJ2) interfaceC4174fU;
            int i = c7346rJ2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7346rJ2.T = i - Integer.MIN_VALUE;
            } else {
                c7346rJ2 = new C7346rJ2(this, interfaceC4174fU);
            }
        } else {
            c7346rJ2 = new C7346rJ2(this, interfaceC4174fU);
        }
        Object objA = c7346rJ2.R;
        XU xu = XU.O;
        int i2 = c7346rJ2.T;
        String str = null;
        if (i2 == 0) {
            Gg3.i(objA);
            ClipData primaryClip = ((ClipboardManager) this.a.getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip == null) {
                string = null;
            } else {
                if (primaryClip.getItemCount() <= 0) {
                    primaryClip = null;
                }
                if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
                    string = null;
                } else {
                    string = text.toString();
                }
            }
            if (string != null && !AbstractC8011tn2.o(string)) {
                return AbstractC0094Ax.r("success", "message", "Clipboard me yeh hai: ".concat(string), true);
            }
            C3775e c3775e = C3775e.a;
            c7346rJ2.T = 1;
            objA = C3775e.a.a(2500L, c7346rJ2);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService != null) {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            AccessibilityNodeInfo accessibilityNodeInfoFindFocus = rootInActiveWindow != null ? rootInActiveWindow.findFocus(1) : null;
            if (accessibilityNodeInfoFindFocus != null && (text2 = accessibilityNodeInfoFindFocus.getText()) != null && (string2 = text2.toString()) != null && (string3 = AbstractC5868ln2.s0(string2).toString()) != null && string3.length() != 0) {
                str = string3;
            }
        }
        if (str != null && !AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", "Jo field abhi select hai usme yeh hai: ".concat(str), true);
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Clipboard khaali hai (ya background me Android ne read block kar diya). Maya app saamne rakh ke copy karo, phir bolo — ya text select karke.", false);
        if (!AbstractC8011tn2.o("blocked_by_os")) {
            jSONObjectR.put("_reason", "blocked_by_os");
        }
        return jSONObjectR;
    }

    public final JSONObject j(boolean z) {
        String str;
        try {
            CameraManager cameraManager = (CameraManager) this.a.getSystemService("camera");
            String[] cameraIdList = cameraManager.getCameraIdList();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                str = cameraIdList[i];
                if (AbstractC2894ag3.b(cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    break;
                }
                i++;
            }
            if (str == null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("message", "Is phone me torch nahi mila.");
                return jSONObject;
            }
            cameraManager.setTorchMode(str, z);
            String str2 = z ? "Torch on kar di 🔦" : "Torch off kar di.";
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("message", str2);
            return jSONObject2;
        } catch (Exception e) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Torch toggle fail: ", e.getMessage()), false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0254  */
    /* JADX WARN: Code duplicated, block: B:104:0x0261  */
    /* JADX WARN: Code duplicated, block: B:107:0x0280 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x0281  */
    /* JADX WARN: Code duplicated, block: B:111:0x028f  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:119:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:63:0x012b  */
    /* JADX WARN: Code duplicated, block: B:65:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0198  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fb  */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x01fb, please report this as an issue */
    public final Object k(String str, Boolean bool, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7614sJ2 c7614sJ2;
        long jCurrentTimeMillis;
        List listX0;
        R82 r82F;
        S82 s82;
        String str2;
        AJ2 aj2;
        Object objY;
        AJ2 aj3;
        long jCurrentTimeMillis2;
        JSONObject jSONObjectR;
        Iterator it;
        String str3;
        JSONObject jSONObjectR2;
        AJ2 aj4;
        String str4;
        String str5;
        Object objO;
        R82 r82;
        Boolean bool2;
        AJ2 aj5;
        Boolean boolH;
        JSONObject jSONObjectR3;
        boolean zBooleanValue;
        boolean z;
        String str6;
        long j;
        long jCurrentTimeMillis3;
        R82 r83;
        String str7;
        int iC;
        R82 r84;
        Object objE;
        AJ2 aj6;
        R82 r85;
        boolean z2;
        JSONObject jSONObjectR4;
        Boolean bool3 = bool;
        if (interfaceC4174fU instanceof C7614sJ2) {
            c7614sJ2 = (C7614sJ2) interfaceC4174fU;
            int i = c7614sJ2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7614sJ2.Y = i - Integer.MIN_VALUE;
            } else {
                c7614sJ2 = new C7614sJ2(this, interfaceC4174fU);
            }
        } else {
            c7614sJ2 = new C7614sJ2(this, interfaceC4174fU);
        }
        Object obj = c7614sJ2.W;
        XU xu = XU.O;
        int i2 = c7614sJ2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                jCurrentTimeMillis = c7614sJ2.U;
                R82 r86 = c7614sJ2.T;
                Boolean bool4 = (Boolean) c7614sJ2.S;
                aj3 = c7614sJ2.R;
                Gg3.i(obj);
                str2 = "success";
                r82F = r86;
                bool3 = bool4;
                objY = obj;
            } else if (i2 == 2) {
                R82 r87 = c7614sJ2.T;
                bool2 = (Boolean) c7614sJ2.S;
                AJ2 aj7 = c7614sJ2.R;
                Gg3.i(obj);
                str4 = "success";
                str5 = "message";
                r82 = r87;
                aj5 = aj7;
                String str8 = (String) obj;
                boolH = T82.h(str8, r82);
                if (boolH != null) {
                    zBooleanValue = boolH.booleanValue();
                } else {
                    if (bool2 != null) {
                        jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    zBooleanValue = bool2.booleanValue();
                }
                z = zBooleanValue;
                if (z) {
                    str6 = "on";
                } else {
                    str6 = "off";
                }
                if (boolH != null && bool2 != null && !boolH.equals(bool2)) {
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
                }
                j = C4133fJ2.b.get();
                jCurrentTimeMillis3 = System.currentTimeMillis();
                r83 = r82;
                str7 = str6;
                iC = AbstractC0094Ax.C(T82.b(str8, r82, z, aj5.c, j, jCurrentTimeMillis3));
                if (iC != 2) {
                    r84 = null;
                    aj5.c = null;
                } else {
                    if (iC != 3) {
                        aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                        String str9 = r83.O;
                        jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str9, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str9, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObjectR4.put("_reason", "blocked_by_policy");
                        }
                        return jSONObjectR4.put("_words_gate", true);
                    }
                    r84 = null;
                }
                C7755sq2 c7755sq2 = C7755sq2.a;
                Context context = aj5.a;
                c7614sJ2.R = aj5;
                c7614sJ2.S = r83;
                c7614sJ2.T = r84;
                c7614sJ2.V = z;
                c7614sJ2.Y = 3;
                objE = c7755sq2.e(context, r83, z, "settings_toggle", c7614sJ2);
                if (objE == xu) {
                    return xu;
                }
                aj6 = aj5;
                r85 = r83;
                z2 = z;
                obj = objE;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = c7614sJ2.V;
                r85 = (R82) c7614sJ2.S;
                aj6 = c7614sJ2.R;
                Gg3.i(obj);
            }
            aj6.getClass();
            return n(r85, z2, (AbstractC0069Aq2) obj);
        }
        Gg3.i(obj);
        jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayListG = T82.g(str);
        if (!arrayListG.isEmpty()) {
            Iterator it2 = arrayListG.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (T82.c.contains((String) it2.next())) {
                    }
                } else {
                    listX0 = AbstractC6552oM.x0(arrayListG);
                    if (!listX0.isEmpty()) {
                        it = listX0.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                C5911ly1 c5911ly1 = (C5911ly1) it.next();
                                str3 = (String) c5911ly1.O;
                                String str10 = (String) c5911ly1.P;
                                if (!AbstractC2894ag3.b(str3, "flash")) {
                                }
                            }
                        }
                    }
                    r82F = T82.f(str);
                    if (r82F == null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsi setting? wifi, bluetooth, mobile data, airplane mode, location, NFC, hotspot, dark mode, auto-rotate, battery saver ya DND. (Koi aur switch ho to open_settings se uska page kholo.)", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR;
                    }
                    s82 = this.c;
                    if (s82 != null) {
                        if (s82.a == r82F) {
                            str2 = "success";
                            jCurrentTimeMillis2 = System.currentTimeMillis() - s82.d;
                            if (0 <= jCurrentTimeMillis2) {
                            }
                            if (s82 != null) {
                                long j2 = s82.c;
                                c7614sJ2.R = this;
                                c7614sJ2.S = bool3;
                                c7614sJ2.T = r82F;
                                c7614sJ2.U = jCurrentTimeMillis;
                                c7614sJ2.Y = 1;
                                objY = Rg3.y(j2, c7614sJ2, "settings_toggle");
                                if (objY == xu) {
                                    return xu;
                                }
                                aj3 = this;
                            }
                            C8096u7 c8096u7 = new C8096u7(1, 4, null);
                            C0317Da2 c0317Da2 = new C0317Da2(r82F, bool3, aj2, 14);
                            c7614sJ2.R = aj2;
                            c7614sJ2.S = bool3;
                            c7614sJ2.T = r82F;
                            c7614sJ2.Y = 2;
                            aj4 = aj2;
                            str4 = str2;
                            str5 = "message";
                            objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u7, c0317Da2, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
                            if (objO == xu) {
                                return xu;
                            }
                            r82 = r82F;
                            obj = objO;
                            bool2 = bool3;
                            aj5 = aj4;
                            String str11 = (String) obj;
                            boolH = T82.h(str11, r82);
                            if (boolH != null) {
                                zBooleanValue = boolH.booleanValue();
                            } else {
                                if (bool2 != null) {
                                    jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                                    if (!AbstractC8011tn2.o("needs_input")) {
                                        jSONObjectR3.put("_reason", "needs_input");
                                    }
                                    return jSONObjectR3;
                                }
                                zBooleanValue = bool2.booleanValue();
                            }
                            z = zBooleanValue;
                            if (z) {
                                str6 = "on";
                            } else {
                                str6 = "off";
                            }
                            if (boolH != null) {
                                File file3 = AbstractC3806e6.a;
                                AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
                            }
                            j = C4133fJ2.b.get();
                            jCurrentTimeMillis3 = System.currentTimeMillis();
                            r83 = r82;
                            str7 = str6;
                            iC = AbstractC0094Ax.C(T82.b(str11, r82, z, aj5.c, j, jCurrentTimeMillis3));
                            if (iC != 2) {
                                r84 = null;
                                aj5.c = null;
                            } else {
                                if (iC != 3) {
                                    aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                                    File file4 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                                    String str12 = r83.O;
                                    jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str12, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str12, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                        jSONObjectR4.put("_reason", "blocked_by_policy");
                                    }
                                    return jSONObjectR4.put("_words_gate", true);
                                }
                                r84 = null;
                            }
                            C7755sq2 c7755sq3 = C7755sq2.a;
                            Context context2 = aj5.a;
                            c7614sJ2.R = aj5;
                            c7614sJ2.S = r83;
                            c7614sJ2.T = r84;
                            c7614sJ2.V = z;
                            c7614sJ2.Y = 3;
                            objE = c7755sq3.e(context2, r83, z, "settings_toggle", c7614sJ2);
                            if (objE == xu) {
                                return xu;
                            }
                            aj6 = aj5;
                            r85 = r83;
                            z2 = z;
                            obj = objE;
                        } else {
                            str2 = "success";
                        }
                        s82 = null;
                        if (s82 != null) {
                            long j3 = s82.c;
                            c7614sJ2.R = this;
                            c7614sJ2.S = bool3;
                            c7614sJ2.T = r82F;
                            c7614sJ2.U = jCurrentTimeMillis;
                            c7614sJ2.Y = 1;
                            objY = Rg3.y(j3, c7614sJ2, "settings_toggle");
                            if (objY == xu) {
                                return xu;
                            }
                            aj3 = this;
                        }
                        C8096u7 c8096u8 = new C8096u7(1, 4, null);
                        C0317Da2 c0317Da3 = new C0317Da2(r82F, bool3, aj2, 14);
                        c7614sJ2.R = aj2;
                        c7614sJ2.S = bool3;
                        c7614sJ2.T = r82F;
                        c7614sJ2.Y = 2;
                        aj4 = aj2;
                        str4 = str2;
                        str5 = "message";
                        objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u8, c0317Da3, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
                        if (objO == xu) {
                            return xu;
                        }
                        r82 = r82F;
                        obj = objO;
                        bool2 = bool3;
                        aj5 = aj4;
                        String str13 = (String) obj;
                        boolH = T82.h(str13, r82);
                        if (boolH != null) {
                            zBooleanValue = boolH.booleanValue();
                        } else {
                            if (bool2 != null) {
                                jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR3.put("_reason", "needs_input");
                                }
                                return jSONObjectR3;
                            }
                            zBooleanValue = bool2.booleanValue();
                        }
                        z = zBooleanValue;
                        if (z) {
                            str6 = "on";
                        } else {
                            str6 = "off";
                        }
                        if (boolH != null) {
                            File file5 = AbstractC3806e6.a;
                            AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
                        }
                        j = C4133fJ2.b.get();
                        jCurrentTimeMillis3 = System.currentTimeMillis();
                        r83 = r82;
                        str7 = str6;
                        iC = AbstractC0094Ax.C(T82.b(str13, r82, z, aj5.c, j, jCurrentTimeMillis3));
                        if (iC != 2) {
                            r84 = null;
                            aj5.c = null;
                        } else {
                            if (iC != 3) {
                                aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                                File file6 = AbstractC3806e6.a;
                                AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                                String str14 = r83.O;
                                jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str14, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str14, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObjectR4.put("_reason", "blocked_by_policy");
                                }
                                return jSONObjectR4.put("_words_gate", true);
                            }
                            r84 = null;
                        }
                        C7755sq2 c7755sq4 = C7755sq2.a;
                        Context context3 = aj5.a;
                        c7614sJ2.R = aj5;
                        c7614sJ2.S = r83;
                        c7614sJ2.T = r84;
                        c7614sJ2.V = z;
                        c7614sJ2.Y = 3;
                        objE = c7755sq4.e(context3, r83, z, "settings_toggle", c7614sJ2);
                        if (objE == xu) {
                            return xu;
                        }
                        aj6 = aj5;
                        r85 = r83;
                        z2 = z;
                        obj = objE;
                    } else {
                        str2 = "success";
                    }
                    aj2 = this;
                    C8096u7 c8096u9 = new C8096u7(1, 4, null);
                    C0317Da2 c0317Da4 = new C0317Da2(r82F, bool3, aj2, 14);
                    c7614sJ2.R = aj2;
                    c7614sJ2.S = bool3;
                    c7614sJ2.T = r82F;
                    c7614sJ2.Y = 2;
                    aj4 = aj2;
                    str4 = str2;
                    str5 = "message";
                    objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u9, c0317Da4, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
                    if (objO == xu) {
                        return xu;
                    }
                    r82 = r82F;
                    obj = objO;
                    bool2 = bool3;
                    aj5 = aj4;
                    String str15 = (String) obj;
                    boolH = T82.h(str15, r82);
                    if (boolH != null) {
                        zBooleanValue = boolH.booleanValue();
                    } else {
                        if (bool2 != null) {
                            jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR3.put("_reason", "needs_input");
                            }
                            return jSONObjectR3;
                        }
                        zBooleanValue = bool2.booleanValue();
                    }
                    z = zBooleanValue;
                    if (z) {
                        str6 = "on";
                    } else {
                        str6 = "off";
                    }
                    if (boolH != null) {
                        File file7 = AbstractC3806e6.a;
                        AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
                    }
                    j = C4133fJ2.b.get();
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                    r83 = r82;
                    str7 = str6;
                    iC = AbstractC0094Ax.C(T82.b(str15, r82, z, aj5.c, j, jCurrentTimeMillis3));
                    if (iC != 2) {
                        r84 = null;
                        aj5.c = null;
                    } else {
                        if (iC != 3) {
                            aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                            File file8 = AbstractC3806e6.a;
                            AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                            String str16 = r83.O;
                            jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str16, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str16, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObjectR4.put("_reason", "blocked_by_policy");
                            }
                            return jSONObjectR4.put("_words_gate", true);
                        }
                        r84 = null;
                    }
                    C7755sq2 c7755sq5 = C7755sq2.a;
                    Context context4 = aj5.a;
                    c7614sJ2.R = aj5;
                    c7614sJ2.S = r83;
                    c7614sJ2.T = r84;
                    c7614sJ2.V = z;
                    c7614sJ2.Y = 3;
                    objE = c7755sq5.e(context4, r83, z, "settings_toggle", c7614sJ2);
                    if (objE == xu) {
                        return xu;
                    }
                    aj6 = aj5;
                    r85 = r83;
                    z2 = z;
                    obj = objE;
                }
                if (bool3 != null) {
                    return j(bool.booleanValue());
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Torch on karun ya off?", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            }
        }
        listX0 = AbstractC6552oM.x0(arrayListG);
        if (!listX0.isEmpty()) {
            it = listX0.iterator();
            while (true) {
                if (it.hasNext()) {
                    C5911ly1 c5911ly2 = (C5911ly1) it.next();
                    str3 = (String) c5911ly2.O;
                    String str17 = (String) c5911ly2.P;
                    if (!AbstractC2894ag3.b(str3, "flash") && AbstractC2894ag3.b(str17, "light")) {
                        if (bool3 != null) {
                            return j(bool.booleanValue());
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Torch on karun ya off?", false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "needs_input");
                        return jSONObjectR2;
                    }
                }
            }
        }
        r82F = T82.f(str);
        if (r82F == null) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsi setting? wifi, bluetooth, mobile data, airplane mode, location, NFC, hotspot, dark mode, auto-rotate, battery saver ya DND. (Koi aur switch ho to open_settings se uska page kholo.)", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        s82 = this.c;
        if (s82 != null) {
            if (s82.a == r82F) {
                str2 = "success";
                jCurrentTimeMillis2 = System.currentTimeMillis() - s82.d;
                if (0 <= jCurrentTimeMillis2 || jCurrentTimeMillis2 >= 90001) {
                }
                if (s82 != null) {
                    long j4 = s82.c;
                    c7614sJ2.R = this;
                    c7614sJ2.S = bool3;
                    c7614sJ2.T = r82F;
                    c7614sJ2.U = jCurrentTimeMillis;
                    c7614sJ2.Y = 1;
                    objY = Rg3.y(j4, c7614sJ2, "settings_toggle");
                    if (objY == xu) {
                        return xu;
                    }
                    aj3 = this;
                }
                C8096u7 c8096u10 = new C8096u7(1, 4, null);
                C0317Da2 c0317Da5 = new C0317Da2(r82F, bool3, aj2, 14);
                c7614sJ2.R = aj2;
                c7614sJ2.S = bool3;
                c7614sJ2.T = r82F;
                c7614sJ2.Y = 2;
                aj4 = aj2;
                str4 = str2;
                str5 = "message";
                objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u10, c0317Da5, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
                if (objO == xu) {
                    return xu;
                }
                r82 = r82F;
                obj = objO;
                bool2 = bool3;
                aj5 = aj4;
                String str18 = (String) obj;
                boolH = T82.h(str18, r82);
                if (boolH != null) {
                    zBooleanValue = boolH.booleanValue();
                } else {
                    if (bool2 != null) {
                        jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    zBooleanValue = bool2.booleanValue();
                }
                z = zBooleanValue;
                if (z) {
                    str6 = "on";
                } else {
                    str6 = "off";
                }
                if (boolH != null) {
                    File file9 = AbstractC3806e6.a;
                    AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
                }
                j = C4133fJ2.b.get();
                jCurrentTimeMillis3 = System.currentTimeMillis();
                r83 = r82;
                str7 = str6;
                iC = AbstractC0094Ax.C(T82.b(str18, r82, z, aj5.c, j, jCurrentTimeMillis3));
                if (iC != 2) {
                    r84 = null;
                    aj5.c = null;
                } else {
                    if (iC != 3) {
                        aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                        File file10 = AbstractC3806e6.a;
                        AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                        String str19 = r83.O;
                        jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str19, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str19, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObjectR4.put("_reason", "blocked_by_policy");
                        }
                        return jSONObjectR4.put("_words_gate", true);
                    }
                    r84 = null;
                }
                C7755sq2 c7755sq6 = C7755sq2.a;
                Context context5 = aj5.a;
                c7614sJ2.R = aj5;
                c7614sJ2.S = r83;
                c7614sJ2.T = r84;
                c7614sJ2.V = z;
                c7614sJ2.Y = 3;
                objE = c7755sq6.e(context5, r83, z, "settings_toggle", c7614sJ2);
                if (objE == xu) {
                    return xu;
                }
                aj6 = aj5;
                r85 = r83;
                z2 = z;
                obj = objE;
            } else {
                str2 = "success";
            }
            s82 = null;
            if (s82 != null) {
                long j5 = s82.c;
                c7614sJ2.R = this;
                c7614sJ2.S = bool3;
                c7614sJ2.T = r82F;
                c7614sJ2.U = jCurrentTimeMillis;
                c7614sJ2.Y = 1;
                objY = Rg3.y(j5, c7614sJ2, "settings_toggle");
                if (objY == xu) {
                    return xu;
                }
                aj3 = this;
            }
            C8096u7 c8096u11 = new C8096u7(1, 4, null);
            C0317Da2 c0317Da6 = new C0317Da2(r82F, bool3, aj2, 14);
            c7614sJ2.R = aj2;
            c7614sJ2.S = bool3;
            c7614sJ2.T = r82F;
            c7614sJ2.Y = 2;
            aj4 = aj2;
            str4 = str2;
            str5 = "message";
            objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u11, c0317Da6, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
            if (objO == xu) {
                return xu;
            }
            r82 = r82F;
            obj = objO;
            bool2 = bool3;
            aj5 = aj4;
            String str110 = (String) obj;
            boolH = T82.h(str110, r82);
            if (boolH != null) {
                zBooleanValue = boolH.booleanValue();
            } else {
                if (bool2 != null) {
                    jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                    return jSONObjectR3;
                }
                zBooleanValue = bool2.booleanValue();
            }
            z = zBooleanValue;
            if (z) {
                str6 = "on";
            } else {
                str6 = "off";
            }
            if (boolH != null) {
                File file11 = AbstractC3806e6.a;
                AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
            }
            j = C4133fJ2.b.get();
            jCurrentTimeMillis3 = System.currentTimeMillis();
            r83 = r82;
            str7 = str6;
            iC = AbstractC0094Ax.C(T82.b(str110, r82, z, aj5.c, j, jCurrentTimeMillis3));
            if (iC != 2) {
                r84 = null;
                aj5.c = null;
            } else {
                if (iC != 3) {
                    aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                    File file12 = AbstractC3806e6.a;
                    AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                    String str111 = r83.O;
                    jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str111, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str111, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR4.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR4.put("_words_gate", true);
                }
                r84 = null;
            }
            C7755sq2 c7755sq7 = C7755sq2.a;
            Context context6 = aj5.a;
            c7614sJ2.R = aj5;
            c7614sJ2.S = r83;
            c7614sJ2.T = r84;
            c7614sJ2.V = z;
            c7614sJ2.Y = 3;
            objE = c7755sq7.e(context6, r83, z, "settings_toggle", c7614sJ2);
            if (objE == xu) {
                return xu;
            }
            aj6 = aj5;
            r85 = r83;
            z2 = z;
            obj = objE;
        } else {
            str2 = "success";
        }
        aj2 = this;
        C8096u7 c8096u12 = new C8096u7(1, 4, null);
        C0317Da2 c0317Da7 = new C0317Da2(r82F, bool3, aj2, 14);
        c7614sJ2.R = aj2;
        c7614sJ2.S = bool3;
        c7614sJ2.T = r82F;
        c7614sJ2.Y = 2;
        aj4 = aj2;
        str4 = str2;
        str5 = "message";
        objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u12, c0317Da7, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
        if (objO == xu) {
            return xu;
        }
        r82 = r82F;
        obj = objO;
        bool2 = bool3;
        aj5 = aj4;
        String str112 = (String) obj;
        boolH = T82.h(str112, r82);
        if (boolH != null) {
            zBooleanValue = boolH.booleanValue();
        } else {
            if (bool2 != null) {
                jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR3.put("_reason", "needs_input");
                }
                return jSONObjectR3;
            }
            zBooleanValue = bool2.booleanValue();
        }
        z = zBooleanValue;
        if (z) {
            str6 = "on";
        } else {
            str6 = "off";
        }
        if (boolH != null) {
            File file13 = AbstractC3806e6.a;
            AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
        }
        j = C4133fJ2.b.get();
        jCurrentTimeMillis3 = System.currentTimeMillis();
        r83 = r82;
        str7 = str6;
        iC = AbstractC0094Ax.C(T82.b(str112, r82, z, aj5.c, j, jCurrentTimeMillis3));
        if (iC != 2) {
            r84 = null;
            aj5.c = null;
        } else {
            if (iC != 3) {
                aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                File file14 = AbstractC3806e6.a;
                AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                String str113 = r83.O;
                jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str113, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str113, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR4.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR4.put("_words_gate", true);
            }
            r84 = null;
        }
        C7755sq2 c7755sq8 = C7755sq2.a;
        Context context7 = aj5.a;
        c7614sJ2.R = aj5;
        c7614sJ2.S = r83;
        c7614sJ2.T = r84;
        c7614sJ2.V = z;
        c7614sJ2.Y = 3;
        objE = c7755sq8.e(context7, r83, z, "settings_toggle", c7614sJ2);
        if (objE == xu) {
            return xu;
        }
        aj6 = aj5;
        r85 = r83;
        z2 = z;
        obj = objE;
        aj6.getClass();
        return n(r85, z2, (AbstractC0069Aq2) obj);
        ((Boolean) objY).getClass();
        aj2 = aj3;
        C8096u7 c8096u13 = new C8096u7(1, 4, null);
        C0317Da2 c0317Da8 = new C0317Da2(r82F, bool3, aj2, 14);
        c7614sJ2.R = aj2;
        c7614sJ2.S = bool3;
        c7614sJ2.T = r82F;
        c7614sJ2.Y = 2;
        aj4 = aj2;
        str4 = str2;
        str5 = "message";
        objO = Ki3.e0.O("settings_toggle", jCurrentTimeMillis, c8096u13, c0317Da8, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c7614sJ2);
        if (objO == xu) {
            return xu;
        }
        r82 = r82F;
        obj = objO;
        bool2 = bool3;
        aj5 = aj4;
        String str114 = (String) obj;
        boolH = T82.h(str114, r82);
        if (boolH != null) {
            zBooleanValue = boolH.booleanValue();
        } else {
            if (bool2 != null) {
                jSONObjectR3 = AbstractC0094Ax.r(str4, str5, AbstractC3708dj.j(r82.O, " on karun ya off?"), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR3.put("_reason", "needs_input");
                }
                return jSONObjectR3;
            }
            zBooleanValue = bool2.booleanValue();
        }
        z = zBooleanValue;
        if (z) {
            str6 = "on";
        } else {
            str6 = "off";
        }
        if (boolH != null) {
            File file15 = AbstractC3806e6.a;
            AbstractC0094Ax.z(AbstractC0094Ax.n("SETTINGS toggle ", r82.name().toLowerCase(Locale.ROOT), " words=", str6, " model="), bool2.booleanValue() ? "on" : "off", " -> words");
        }
        j = C4133fJ2.b.get();
        jCurrentTimeMillis3 = System.currentTimeMillis();
        r83 = r82;
        str7 = str6;
        iC = AbstractC0094Ax.C(T82.b(str114, r82, z, aj5.c, j, jCurrentTimeMillis3));
        if (iC != 2) {
            r84 = null;
            aj5.c = null;
        } else {
            if (iC != 3) {
                aj5.c = new S82(r83, z, j, jCurrentTimeMillis3);
                File file16 = AbstractC3806e6.a;
                AbstractC3806e6.c("SETTINGS toggle " + r83.name().toLowerCase(Locale.ROOT) + " want=" + str7 + " outcome=not_asked done=false src=settings_toggle");
                String str115 = r83.O;
                jSONObjectR4 = AbstractC0094Ax.r(str4, str5, NK.h(AbstractC0094Ax.n("User ki abhi ki baat me ", str115, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str115, " "), str7, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR4.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR4.put("_words_gate", true);
            }
            r84 = null;
        }
        C7755sq2 c7755sq9 = C7755sq2.a;
        Context context8 = aj5.a;
        c7614sJ2.R = aj5;
        c7614sJ2.S = r83;
        c7614sJ2.T = r84;
        c7614sJ2.V = z;
        c7614sJ2.Y = 3;
        objE = c7755sq9.e(context8, r83, z, "settings_toggle", c7614sJ2);
        if (objE == xu) {
            return xu;
        }
        aj6 = aj5;
        r85 = r83;
        z2 = z;
        obj = objE;
        aj6.getClass();
        return n(r85, z2, (AbstractC0069Aq2) obj);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0393 A[Catch: all -> 0x0398, TRY_LEAVE, TryCatch #1 {all -> 0x0398, blocks: (B:137:0x038a, B:139:0x0393), top: B:227:0x038a }] */
    /* JADX WARN: Code duplicated, block: B:143:0x039a  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:152:0x03cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x0446  */
    /* JADX WARN: Code duplicated, block: B:187:0x0490  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:227:0x038a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object l(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7882tJ2 c7882tJ2;
        Object nu1;
        String str3;
        ArrayList arrayList;
        XU xu;
        C2493Xz c2493Xz;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean zBooleanValue;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        String str8;
        String str9;
        Object obj;
        String str10;
        XU xu2;
        String str11;
        AJ2 aj2;
        C9632zr c9632zr;
        String str12;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        String str13;
        Object next;
        boolean z;
        Object next2;
        XU xu3;
        boolean zBooleanValue2;
        Object nu2;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService2;
        C9632zr c9632zr2;
        CharSequence text;
        String str14;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        AJ2 aj3;
        String str15;
        boolean z3;
        AccessibilityNodeInfo accessibilityNodeInfo7;
        String str16;
        Object objM;
        String str17;
        Object next3;
        MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService;
        String str18 = str;
        String str19 = str2;
        if (interfaceC4174fU instanceof C7882tJ2) {
            c7882tJ2 = (C7882tJ2) interfaceC4174fU;
            int i = c7882tJ2.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7882tJ2.c0 = i - Integer.MIN_VALUE;
            } else {
                c7882tJ2 = new C7882tJ2(this, interfaceC4174fU);
            }
        } else {
            c7882tJ2 = new C7882tJ2(this, interfaceC4174fU);
        }
        C7882tJ2 c7882tJ3 = c7882tJ2;
        Object objM2 = c7882tJ3.a0;
        XU xu4 = XU.O;
        int i2 = c7882tJ3.c0;
        String str20 = "Type kar diya: \"";
        String str21 = "message";
        String str22 = "success";
        if (i2 == 0) {
            Gg3.i(objM2);
            String strL = mayaAccessibilityService.L();
            try {
                accessibilityNodeInfo.refresh();
                nu1 = MayaAccessibilityService.e(accessibilityNodeInfo);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            C9632zr c9632zr3 = (C9632zr) nu1;
            ArrayList arrayListB = mayaAccessibilityService.b();
            str3 = "button:unlabeled";
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C8208uY0) it.next()).b);
            }
            if (c9632zr3 != null) {
                List list = AbstractC6140mo2.a;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ArrayList arrayList4 = arrayList2;
                    Object next4 = it2.next();
                    Iterator it3 = it2;
                    C2493Xz c2493Xz2 = (C2493Xz) next4;
                    if (!c2493Xz2.f || !c2493Xz2.h || c2493Xz2.g || AbstractC2894ag3.b(c2493Xz2.e, c9632zr3) || !AbstractC6140mo2.b(c9632zr3, c2493Xz2) || AbstractC6140mo2.c(c2493Xz2)) {
                        xu3 = xu4;
                    } else {
                        List list2 = AbstractC6140mo2.a;
                        xu3 = xu4;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                if (AbstractC6140mo2.a(AbstractC6140mo2.f(c2493Xz2), (String) it4.next())) {
                                    arrayList3.add(next4);
                                    break;
                                }
                                it4 = it5;
                            }
                        }
                    }
                    arrayList2 = arrayList4;
                    it2 = it3;
                    xu4 = xu3;
                }
                arrayList = arrayList2;
                xu = xu4;
                Iterator it6 = arrayList3.iterator();
                if (it6.hasNext()) {
                    next2 = it6.next();
                    if (it6.hasNext()) {
                        C2493Xz c2493Xz3 = (C2493Xz) next2;
                        int iD = c2493Xz3.e.d();
                        int i3 = c9632zr3.c;
                        int iAbs = Math.abs(iD - i3) + (c2493Xz3.e.d() >= c9632zr3.d() ? 0 : 10000);
                        next2 = next2;
                        while (true) {
                            Object next5 = it6.next();
                            Object obj2 = next2;
                            C2493Xz c2493Xz4 = (C2493Xz) next5;
                            int i4 = i3;
                            int iAbs2 = Math.abs(c2493Xz4.e.d() - i3) + (c2493Xz4.e.d() >= c9632zr3.d() ? 0 : 10000);
                            if (iAbs > iAbs2) {
                                iAbs = iAbs2;
                                next2 = next5;
                            } else {
                                next2 = obj2;
                            }
                            if (!it6.hasNext()) {
                                break;
                            }
                            i3 = i4;
                        }
                    }
                } else {
                    next2 = null;
                }
                c2493Xz = (C2493Xz) next2;
            } else {
                arrayList = arrayList2;
                xu = xu4;
                c2493Xz = null;
            }
            if (c2493Xz != null) {
                List list3 = C5037ih0.a;
                if (C5037ih0.n.contains(str19)) {
                    String strC = c2493Xz.c();
                    C8476vY0 c8476vY0F = mayaAccessibilityService.F();
                    if (C5037ih0.a(strC)) {
                        z = !AbstractC6642og3.h(AbstractC6642og3.g(strC), C5037ih0.l) ? true : !AbstractC6642og3.a(AbstractC6642og3.g(c8476vY0F.a), C5037ih0.m);
                    } else {
                        z = false;
                    }
                    if (z) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("TYPE submit held final=" + AbstractC5868ln2.p0(30, c2493Xz.c()) + " pkg=" + str19);
                        return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Type kar diya: \"", str18, "\". Bhejne wala button '", c2493Xz.c(), "' aakhri button hai (form jayega / paisa lagega), isliye khud NAHI dabaya. User se poochho, haan pe tap_text('"), c2493Xz.c(), "') karo."), true);
                    }
                }
            }
            if (c2493Xz != null) {
                Iterator it7 = arrayListB.iterator();
                do {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                } while (((C8208uY0) next).b != c2493Xz);
                C8208uY0 c8208uY0 = (C8208uY0) next;
                if (c8208uY0 != null) {
                    accessibilityNodeInfo2 = c8208uY0.a;
                } else {
                    accessibilityNodeInfo2 = null;
                }
            } else {
                accessibilityNodeInfo2 = null;
            }
            if (accessibilityNodeInfo2 == null || !mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                str21 = "message";
                str4 = "none";
                XU xu5 = xu;
                if (MayaAccessibilityService.v(accessibilityNodeInfo)) {
                    c7882tJ3.R = this;
                    c7882tJ3.S = mayaAccessibilityService3;
                    c7882tJ3.T = accessibilityNodeInfo;
                    c7882tJ3.U = str18;
                    c7882tJ3.V = str19;
                    c7882tJ3.W = strL;
                    c7882tJ3.X = c9632zr3;
                    c7882tJ3.Y = "ime";
                    c7882tJ3.c0 = 2;
                    str10 = " pkg=";
                    xu2 = xu5;
                    str11 = "ime_newline";
                    Object objM3 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, strL, c7882tJ3);
                    if (objM3 == xu2) {
                        return xu2;
                    }
                    aj2 = this;
                    c9632zr = c9632zr3;
                    objM2 = objM3;
                    str12 = "ime";
                    accessibilityNodeInfo4 = accessibilityNodeInfo;
                    str6 = str18;
                    str13 = strL;
                    zBooleanValue2 = ((Boolean) objM2).booleanValue();
                    if (!zBooleanValue2) {
                        accessibilityNodeInfo4.refresh();
                        text = accessibilityNodeInfo4.getText();
                        if (text != null) {
                            nu2 = text.toString();
                        } else {
                            nu2 = null;
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        if (AbstractC6140mo2.d(str6, (String) nu2)) {
                            c7882tJ3.R = aj2;
                            c7882tJ3.S = mayaAccessibilityService3;
                            c7882tJ3.T = accessibilityNodeInfo4;
                            c7882tJ3.U = str6;
                            c7882tJ3.V = str19;
                            c7882tJ3.W = str13;
                            c7882tJ3.X = c9632zr;
                            c7882tJ3.Y = null;
                            c7882tJ3.Z = zBooleanValue2;
                            c7882tJ3.c0 = 3;
                            if (mayaAccessibilityService3.R(accessibilityNodeInfo4, str6, c7882tJ3) == xu2) {
                                return xu2;
                            }
                            accessibilityNodeInfo5 = accessibilityNodeInfo4;
                            z2 = zBooleanValue2;
                            mayaAccessibilityService2 = mayaAccessibilityService3;
                            c9632zr2 = c9632zr;
                            c9632zr = c9632zr2;
                            zBooleanValue2 = z2;
                            str12 = str11;
                            aj3 = aj2;
                            str15 = str13;
                            accessibilityNodeInfo6 = accessibilityNodeInfo5;
                            str14 = str19;
                        }
                        if (zBooleanValue2) {
                            z3 = zBooleanValue2;
                        } else {
                            z3 = zBooleanValue2;
                        }
                        str19 = str14;
                        str5 = str10;
                        str22 = "success";
                        str7 = str12;
                        zBooleanValue = z3;
                    }
                    str14 = str19;
                    String str23 = str13;
                    accessibilityNodeInfo6 = accessibilityNodeInfo4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    aj3 = aj2;
                    str15 = str23;
                    if (zBooleanValue2) {
                        z3 = zBooleanValue2;
                    } else {
                        z3 = zBooleanValue2;
                    }
                    str19 = str14;
                    str5 = str10;
                    str22 = "success";
                    str7 = str12;
                    zBooleanValue = z3;
                } else {
                    str20 = "Type kar diya: \"";
                    if (c9632zr3 != null) {
                        C2493Xz c2493XzE = AbstractC6140mo2.e(c9632zr3, arrayList);
                        if (c2493XzE != null) {
                            Iterator it8 = arrayListB.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                Object next6 = it8.next();
                                if (((C8208uY0) next6).b == c2493XzE) {
                                    obj = next6;
                                    break;
                                }
                            }
                            C8208uY0 c8208uY1 = (C8208uY0) obj;
                            if (c8208uY1 != null) {
                                accessibilityNodeInfo3 = c8208uY1.a;
                            } else {
                                accessibilityNodeInfo3 = null;
                            }
                        } else {
                            accessibilityNodeInfo3 = null;
                        }
                        if (accessibilityNodeInfo3 != null && mayaAccessibilityService3.h(accessibilityNodeInfo3)) {
                            c7882tJ3.R = str18;
                            c7882tJ3.S = str19;
                            c7882tJ3.T = str3;
                            c7882tJ3.c0 = 5;
                            str5 = " pkg=";
                            objM2 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, strL, c7882tJ3);
                            if (objM2 == xu5) {
                                return xu5;
                            }
                            str8 = str18;
                            str9 = str3;
                            zBooleanValue = ((Boolean) objM2).booleanValue();
                            str6 = str8;
                            str7 = str9;
                        }
                    }
                    str5 = " pkg=";
                    str6 = str18;
                    str7 = str4;
                    zBooleanValue = false;
                }
            } else {
                String strC2 = c2493Xz.d;
                if (strC2 == null) {
                    strC2 = c2493Xz.c();
                }
                String strConcat = "button:".concat(AbstractC5868ln2.p0(40, strC2));
                c7882tJ3.R = str18;
                c7882tJ3.S = str19;
                c7882tJ3.T = strConcat;
                c7882tJ3.c0 = 1;
                str4 = "none";
                Object objM4 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, strL, c7882tJ3);
                XU xu6 = xu;
                if (objM4 == xu6) {
                    return xu6;
                }
                str7 = strConcat;
                objM2 = objM4;
                zBooleanValue = ((Boolean) objM2).booleanValue();
                str20 = "Type kar diya: \"";
                str6 = str18;
                str5 = " pkg=";
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                String str24 = c7882tJ3.Y;
                C9632zr c9632zr4 = c7882tJ3.X;
                str13 = c7882tJ3.W;
                str19 = c7882tJ3.V;
                str6 = c7882tJ3.U;
                AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) c7882tJ3.T;
                MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c7882tJ3.S;
                AJ2 aj4 = (AJ2) c7882tJ3.R;
                Gg3.i(objM2);
                str21 = "message";
                str10 = " pkg=";
                str11 = "ime_newline";
                str3 = "button:unlabeled";
                xu2 = xu4;
                str12 = str24;
                aj2 = aj4;
                str4 = "none";
                c9632zr = c9632zr4;
                accessibilityNodeInfo4 = accessibilityNodeInfo8;
                mayaAccessibilityService3 = mayaAccessibilityService4;
                zBooleanValue2 = ((Boolean) objM2).booleanValue();
                if (!zBooleanValue2) {
                    try {
                        accessibilityNodeInfo4.refresh();
                        text = accessibilityNodeInfo4.getText();
                        if (text != null) {
                            nu2 = text.toString();
                        } else {
                            nu2 = null;
                        }
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    if (AbstractC6140mo2.d(str6, (String) nu2)) {
                        c7882tJ3.R = aj2;
                        c7882tJ3.S = mayaAccessibilityService3;
                        c7882tJ3.T = accessibilityNodeInfo4;
                        c7882tJ3.U = str6;
                        c7882tJ3.V = str19;
                        c7882tJ3.W = str13;
                        c7882tJ3.X = c9632zr;
                        c7882tJ3.Y = null;
                        c7882tJ3.Z = zBooleanValue2;
                        c7882tJ3.c0 = 3;
                        if (mayaAccessibilityService3.R(accessibilityNodeInfo4, str6, c7882tJ3) == xu2) {
                            return xu2;
                        }
                        accessibilityNodeInfo5 = accessibilityNodeInfo4;
                        z2 = zBooleanValue2;
                        mayaAccessibilityService2 = mayaAccessibilityService3;
                        c9632zr2 = c9632zr;
                        c9632zr = c9632zr2;
                        zBooleanValue2 = z2;
                        str12 = str11;
                        aj3 = aj2;
                        str15 = str13;
                        accessibilityNodeInfo6 = accessibilityNodeInfo5;
                        str14 = str19;
                    }
                    if (zBooleanValue2) {
                        z3 = zBooleanValue2;
                    } else {
                        z3 = zBooleanValue2;
                    }
                    str19 = str14;
                    str5 = str10;
                    str22 = "success";
                    str7 = str12;
                    zBooleanValue = z3;
                }
                str14 = str19;
                String str25 = str13;
                accessibilityNodeInfo6 = accessibilityNodeInfo4;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                aj3 = aj2;
                str15 = str25;
                if (zBooleanValue2) {
                    z3 = zBooleanValue2;
                } else {
                    z3 = zBooleanValue2;
                }
                str19 = str14;
                str5 = str10;
                str22 = "success";
                str7 = str12;
                zBooleanValue = z3;
            } else if (i2 == 3) {
                boolean z4 = c7882tJ3.Z;
                c9632zr2 = c7882tJ3.X;
                str13 = c7882tJ3.W;
                str19 = c7882tJ3.V;
                str6 = c7882tJ3.U;
                z2 = z4;
                AccessibilityNodeInfo accessibilityNodeInfo9 = (AccessibilityNodeInfo) c7882tJ3.T;
                MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) c7882tJ3.S;
                AJ2 aj5 = (AJ2) c7882tJ3.R;
                Gg3.i(objM2);
                accessibilityNodeInfo5 = accessibilityNodeInfo9;
                str21 = "message";
                str10 = " pkg=";
                str20 = "Type kar diya: \"";
                str11 = "ime_newline";
                str3 = "button:unlabeled";
                xu2 = xu4;
                aj2 = aj5;
                str4 = "none";
                mayaAccessibilityService2 = mayaAccessibilityService5;
                c9632zr = c9632zr2;
                zBooleanValue2 = z2;
                str12 = str11;
                aj3 = aj2;
                str15 = str13;
                accessibilityNodeInfo6 = accessibilityNodeInfo5;
                str14 = str19;
                if (zBooleanValue2 || c9632zr == null) {
                    z3 = zBooleanValue2;
                } else {
                    List list4 = AbstractC6140mo2.a;
                    ArrayList arrayListB2 = mayaAccessibilityService2.b();
                    z3 = zBooleanValue2;
                    ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayListB2, 10));
                    Iterator it9 = arrayListB2.iterator();
                    while (it9.hasNext()) {
                        arrayList5.add(((C8208uY0) it9.next()).b);
                    }
                    C2493Xz c2493XzE2 = AbstractC6140mo2.e(c9632zr, arrayList5);
                    if (c2493XzE2 != null) {
                        Iterator it10 = mayaAccessibilityService2.b().iterator();
                        while (true) {
                            if (!it10.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it10.next();
                            Iterator it11 = it10;
                            if (AbstractC2894ag3.b(((C8208uY0) next3).b.e, c2493XzE2.e)) {
                                break;
                            }
                            it10 = it11;
                        }
                        C8208uY0 c8208uY2 = (C8208uY0) next3;
                        if (c8208uY2 != null) {
                            accessibilityNodeInfo7 = c8208uY2.a;
                        } else {
                            accessibilityNodeInfo7 = null;
                        }
                    } else {
                        accessibilityNodeInfo7 = null;
                    }
                    if (accessibilityNodeInfo7 != null && AbstractC2894ag3.b(str12, str11) && mayaAccessibilityService2.h(accessibilityNodeInfo7)) {
                        c7882tJ3.R = str6;
                        c7882tJ3.S = str14;
                        String str26 = str3;
                        c7882tJ3.T = str26;
                        c7882tJ3.U = null;
                        c7882tJ3.V = null;
                        c7882tJ3.W = null;
                        c7882tJ3.X = null;
                        c7882tJ3.Y = null;
                        c7882tJ3.c0 = 4;
                        XU xu7 = xu2;
                        str16 = str10;
                        objM = m(aj3, accessibilityNodeInfo6, str6, mayaAccessibilityService2, str15, c7882tJ3);
                        if (objM == xu7) {
                            return xu7;
                        }
                        str17 = str26;
                    }
                }
                str19 = str14;
                str5 = str10;
                str22 = "success";
                str7 = str12;
                zBooleanValue = z3;
            } else if (i2 == 4) {
                str17 = (String) c7882tJ3.T;
                String str27 = (String) c7882tJ3.S;
                String str28 = (String) c7882tJ3.R;
                Gg3.i(objM2);
                str21 = "message";
                str4 = "none";
                str16 = " pkg=";
                str20 = "Type kar diya: \"";
                str6 = str28;
                objM = objM2;
                str14 = str27;
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str9 = (String) c7882tJ3.T;
                String str29 = (String) c7882tJ3.S;
                str8 = (String) c7882tJ3.R;
                Gg3.i(objM2);
                str19 = str29;
                str21 = "message";
                str4 = "none";
                str5 = " pkg=";
                str20 = "Type kar diya: \"";
                zBooleanValue = ((Boolean) objM2).booleanValue();
                str6 = str8;
                str7 = str9;
            }
            str19 = str14;
            str5 = str16;
            str7 = str17;
            zBooleanValue = ((Boolean) objM).booleanValue();
            str22 = "success";
        } else {
            String str30 = (String) c7882tJ3.T;
            String str31 = (String) c7882tJ3.S;
            String str32 = (String) c7882tJ3.R;
            Gg3.i(objM2);
            str4 = "none";
            str19 = str31;
            str18 = str32;
            str7 = str30;
            zBooleanValue = ((Boolean) objM2).booleanValue();
            str20 = "Type kar diya: \"";
            str6 = str18;
            str5 = " pkg=";
        }
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("TYPE submit how=" + str7 + " sent=" + zBooleanValue + " len=" + str6.length() + str5 + str19);
        if (zBooleanValue) {
            return AbstractC0094Ax.r(str22, str21, AbstractC6079mb1.e("Type karke bhej diya: \"", str6, "\" (box khaali ho gaya / screen aage badh gayi)."), true);
        }
        if (AbstractC2894ag3.b(str7, str4)) {
            return AbstractC0094Ax.r(str22, str21, AbstractC6079mb1.e(str20, str6, "\" — par bhejne/search ka koi button ya keyboard ka send nahi mila, isliye kuch dabaya NAHI, BHEJA NAHI. Dobara type MAT karo. Search box tha to results shayad likhte hi aa gaye: screen padh lo. Bhejna tha to read_screen_elements se send ka #id lo aur tap_element karo."), true).put("typed", true).put("sent", false);
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r(str22, str21, AbstractC6079mb1.e("Type kiya aur send dabaya (", str7, "), par box me text ab bhi hai aur screen nahi badli — gaya ya nahi, pakka nahi. Dobara send MAT dabana (do baar ja sakta hai); screen padh ke dekho."), false);
        if (AbstractC8011tn2.o("unverified")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "unverified");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object o(R82 r82, String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8418vJ2 c8418vJ2;
        Boolean boolH;
        boolean zBooleanValue;
        Object objE;
        AJ2 aj2;
        if (interfaceC4174fU instanceof C8418vJ2) {
            c8418vJ2 = (C8418vJ2) interfaceC4174fU;
            int i = c8418vJ2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8418vJ2.W = i - Integer.MIN_VALUE;
            } else {
                c8418vJ2 = new C8418vJ2(this, interfaceC4174fU);
            }
        } else {
            c8418vJ2 = new C8418vJ2(this, interfaceC4174fU);
        }
        C8418vJ2 c8418vJ3 = c8418vJ2;
        Object obj = c8418vJ3.U;
        XU xu = XU.O;
        int i2 = c8418vJ3.W;
        if (i2 == 0) {
            Gg3.i(obj);
            String strD = UH0.d(UH0.a, 0L, 3);
            if (strD == null || (boolH = T82.h(strD, r82)) == null) {
                return null;
            }
            zBooleanValue = boolH.booleanValue();
            C7755sq2 c7755sq2 = C7755sq2.a;
            c8418vJ3.R = this;
            c8418vJ3.S = r82;
            c8418vJ3.T = zBooleanValue;
            c8418vJ3.W = 1;
            objE = c7755sq2.e(this.a, r82, zBooleanValue, str, c8418vJ3);
            if (objE == xu) {
                return xu;
            }
            aj2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z = c8418vJ3.T;
            R82 r83 = c8418vJ3.S;
            aj2 = c8418vJ3.R;
            Gg3.i(obj);
            zBooleanValue = z;
            r82 = r83;
            objE = obj;
        }
        aj2.getClass();
        return n(r82, zBooleanValue, (AbstractC0069Aq2) objE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8686wJ2 c8686wJ2;
        if (interfaceC4174fU instanceof C8686wJ2) {
            c8686wJ2 = (C8686wJ2) interfaceC4174fU;
            int i = c8686wJ2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8686wJ2.T = i - Integer.MIN_VALUE;
            } else {
                c8686wJ2 = new C8686wJ2(this, interfaceC4174fU);
            }
        } else {
            c8686wJ2 = new C8686wJ2(this, interfaceC4174fU);
        }
        Object objA = c8686wJ2.R;
        XU xu = XU.O;
        int i2 = c8686wJ2.T;
        if (i2 == 0) {
            Gg3.i(objA);
            C8868x02 c8868x02 = C8868x02.a;
            c8686wJ2.T = 1;
            objA = c8868x02.a(this.a, c8686wJ2);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        AbstractC8332v02 abstractC8332v02 = (AbstractC8332v02) objA;
        if (abstractC8332v02 instanceof C8064u02) {
            return AbstractC0094Ax.r("success", "message", "Screenshot le liya 📷 — gallery me save ho gaya. Kisi ko bhejna ho to bata do.", true);
        }
        if (!(abstractC8332v02 instanceof C7796t02)) {
            throw new C6288nN();
        }
        int iC = AbstractC0094Ax.C(((C7796t02) abstractC8332v02).a);
        if (iC == 0) {
            return AbstractC0094Ax.r("success", "message", C3775e.f(), false);
        }
        if (iC == 1) {
            return AbstractC0094Ax.r("success", "message", "Is phone pe screenshot support nahi (Android version purana hai).", false);
        }
        if (iC != 2) {
            if (iC == 3) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Screenshot save NAHI hua — gallery/photos permission OFF hai. Settings > Permissions me 'Gallery & files' allow kar do, phir dobara bolo.", false);
                if (AbstractC8011tn2.o("needs_permission")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_permission");
                return jSONObjectR;
            }
            if (iC != 4) {
                throw new C6288nN();
            }
        }
        return AbstractC0094Ax.r("success", "message", "Screenshot lene ki koshish ki par gallery me file nahi mili — dobara try karo.", false);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:88:0x023b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0249  */
    /* JADX WARN: Code duplicated, block: B:92:0x0258  */
    public final Object q(MayaAccessibilityService mayaAccessibilityService, C0794Hq c0794Hq, String str, boolean z, long j, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8954xJ2 c8954xJ2;
        String str2;
        long j2;
        boolean z2;
        C7191qj1 c7191qj1;
        Object obj;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        C0794Hq c0794Hq2;
        EnumC4770hh0 enumC4770hh0;
        String strName;
        C8954xJ2 c8954xJ3;
        C0690Gq c0690Gq;
        Integer numValueOf;
        String str4;
        String str5;
        Boolean bool;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C8954xJ2) {
            c8954xJ2 = (C8954xJ2) interfaceC4174fU;
            int i = c8954xJ2.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8954xJ2.a0 = i - Integer.MIN_VALUE;
            } else {
                c8954xJ2 = new C8954xJ2(this, interfaceC4174fU);
            }
        } else {
            c8954xJ2 = new C8954xJ2(this, interfaceC4174fU);
        }
        Object obj2 = c8954xJ2.Y;
        XU xu = XU.O;
        int i2 = c8954xJ2.a0;
        if (i2 != 0) {
            if (i2 == 1) {
                long j3 = c8954xJ2.X;
                z2 = c8954xJ2.W;
                String str6 = c8954xJ2.V;
                C7191qj1 c7191qj2 = c8954xJ2.U;
                str3 = c8954xJ2.T;
                c0794Hq2 = (C0794Hq) c8954xJ2.S;
                mayaAccessibilityService2 = (MayaAccessibilityService) c8954xJ2.R;
                Gg3.i(obj2);
                obj = obj2;
                c7191qj1 = c7191qj2;
                str2 = str6;
                j2 = j3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str5 = (String) c8954xJ2.S;
                str4 = (String) c8954xJ2.R;
                Gg3.i(obj2);
            }
            bool = (Boolean) obj2;
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("TYPE blind submit=ime sent=" + bool + " pkg=" + str5);
            if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Type karke bhej diya: \"", str4, "\" (keyboard ka send/search dabaya, field khaali ho gaya)."), true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Type kiya aur keyboard ka send/search dabaya, par pakka nahi ki gaya (field ab bhi bhara hai ya padha nahi ja saka). Dobara send MAT dabana (do baar ja sakta hai); screen dekh ke confirm karo.", false);
            if (!AbstractC8011tn2.o("unverified")) {
                jSONObjectR.put("_reason", "unverified");
            }
            return jSONObjectR.put("typed", true);
        }
        Gg3.i(obj2);
        C7191qj1 c7191qj3 = C7191qj1.Q;
        str2 = c0794Hq.f;
        if (str2 == null) {
            MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
            str2 = MayaAccessibilityService.W;
            if (str2 == null) {
                str2 = "";
            }
        }
        InterfaceC1002Jq interfaceC1002JqR = C7191qj1.r(c0794Hq);
        if (!interfaceC1002JqR.equals(C1799Rh1.Q)) {
            C0898Iq c0898Iq = interfaceC1002JqR instanceof C0898Iq ? (C0898Iq) interfaceC1002JqR : null;
            String lowerCase = (c0898Iq == null || (enumC4770hh0 = c0898Iq.O) == null || (strName = enumC4770hh0.name()) == null) ? "password" : strName.toLowerCase(Locale.ROOT);
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("TYPE blind refused field=" + lowerCase + " pkg=" + str2);
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", C7191qj1.L(interfaceC1002JqR), false);
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObjectR2.put("_reason", "blocked_by_policy");
            }
            return jSONObjectR2;
        }
        C0623Fz0 c0623Fz0S = mayaAccessibilityService.s();
        c8954xJ2.R = mayaAccessibilityService;
        c8954xJ2.S = c0794Hq;
        c8954xJ2.T = str;
        c8954xJ2.U = c7191qj3;
        c8954xJ2.V = str2;
        c8954xJ2.W = z;
        j2 = j;
        c8954xJ2.X = j2;
        c8954xJ2.a0 = 1;
        Object objI = c0623Fz0S.i(str, c8954xJ2);
        if (objI == xu) {
            return xu;
        }
        z2 = z;
        c7191qj1 = c7191qj3;
        obj = objI;
        str3 = str;
        mayaAccessibilityService2 = mayaAccessibilityService;
        c0794Hq2 = c0794Hq;
        EnumC1106Kq enumC1106Kq = (EnumC1106Kq) obj;
        c7191qj1.getClass();
        int iOrdinal = enumC1106Kq.ordinal();
        if (iOrdinal != 0) {
            c8954xJ3 = c8954xJ2;
            if (iOrdinal == 1) {
                c0690Gq = new C0690Gq(AbstractC6079mb1.e("Type kar diya: \"", str3, "\" - par field me pehle se likha kuch text bhi abhi hai (poora replace nahi hua). Dobara type MAT karo. Bhejne se pehle screen dekh lo; purana hatana ho to press_keys('clear') karke ek baar type_text."), true, false);
            } else if (iOrdinal == 2) {
                c0690Gq = new C0690Gq("Keyboard wale field me likhne ki koshish ki, par field me ye text nahi dikha. Screen dekho: text nahi hai to field pe tap_coordinates karke ek baar aur type_text; hai to aage badho. Bhejna MAT abhi.", false, true);
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                c0690Gq = new C0690Gq("Keyboard wale field me likh diya, par ye app field ka text wapas padhne nahi deta - pakka nahi ki poora gaya. Dobara type MAT karo (do baar likh jayega). Screen dekh ke confirm karo, phir aage badho; user ko 'ho gaya' tabhi bolo.", false, true);
            }
        } else {
            c8954xJ3 = c8954xJ2;
            c0690Gq = new C0690Gq(AbstractC6079mb1.e("Type kar diya: \"", str3, "\" ✍️ (ye screen field chhupati hai, isliye keyboard wale field me seedha likha, aur field padh ke check kiya)."), true, false);
        }
        File file3 = AbstractC3806e6.a;
        String lowerCase2 = enumC1106Kq.name().toLowerCase(Locale.ROOT);
        int length = str3.length();
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        String str7 = str3;
        StringBuilder sbL = AbstractC1329Mu.l("TYPE blind read=", length, lowerCase2, " len=", " submit=");
        sbL.append(z2);
        sbL.append(" wait_ms=");
        sbL.append(jCurrentTimeMillis);
        AbstractC0094Ax.z(sbL, " pkg=", str2);
        if (!c0690Gq.a) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", c0690Gq.b, false);
            if (!AbstractC8011tn2.o("unverified")) {
                jSONObjectR3.put("_reason", "unverified");
            }
            return jSONObjectR3.put("typed", true).put("verified", false);
        }
        if (!z2) {
            return AbstractC0094Ax.r("success", "message", c0690Gq.b, true);
        }
        int i3 = c0794Hq2.b;
        if ((1073741824 & i3) != 0) {
            numValueOf = null;
        } else {
            int i4 = i3 & 255;
            numValueOf = Integer.valueOf(i4);
            if (i4 != 2 && i4 != 3 && i4 != 4) {
                numValueOf = null;
            }
        }
        if (numValueOf == null || C5037ih0.n.contains(str2)) {
            AbstractC3806e6.c("TYPE blind submit=none pkg=" + str2);
            return AbstractC0094Ax.r("success", "message", "Type kar diya: \"" + str7 + "\" - par is field ke keyboard pe Send/Search/Go key nahi hai, isliye kuch dabaya NAHI, BHEJA NAHI. Dobara type MAT karo. Bhejna ho to screen dekh ke uska button tap_coordinates se dabao.", true).put("typed", true).put("sent", false);
        }
        C0623Fz0 c0623Fz0S2 = mayaAccessibilityService2.s();
        C8954xJ2 c8954xJ4 = c8954xJ3;
        c8954xJ4.R = str7;
        c8954xJ4.S = str2;
        c8954xJ4.T = null;
        c8954xJ4.U = null;
        c8954xJ4.V = null;
        c8954xJ4.a0 = 2;
        Object objE = c0623Fz0S2.e(numValueOf, c8954xJ4);
        if (objE == xu) {
            return xu;
        }
        str4 = str7;
        String str8 = str2;
        obj2 = objE;
        str5 = str8;
        bool = (Boolean) obj2;
        File file4 = AbstractC3806e6.a;
        AbstractC3806e6.c("TYPE blind submit=ime sent=" + bool + " pkg=" + str5);
        if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Type karke bhej diya: \"", str4, "\" (keyboard ka send/search dabaya, field khaali ho gaya)."), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Type kiya aur keyboard ka send/search dabaya, par pakka nahi ki gaya (field ab bhi bhara hai ya padha nahi ja saka). Dobara send MAT dabana (do baar ja sakta hai); screen dekh ke confirm karo.", false);
        if (!AbstractC8011tn2.o("unverified")) {
            jSONObjectR.put("_reason", "unverified");
        }
        return jSONObjectR.put("typed", true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0391  */
    /* JADX WARN: Code duplicated, block: B:104:0x0397  */
    /* JADX WARN: Code duplicated, block: B:105:0x039a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x039c  */
    /* JADX WARN: Code duplicated, block: B:107:0x039f  */
    /* JADX WARN: Code duplicated, block: B:109:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:115:0x03e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:119:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:121:0x0408  */
    /* JADX WARN: Code duplicated, block: B:124:0x0420  */
    /* JADX WARN: Code duplicated, block: B:127:0x042e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0430  */
    /* JADX WARN: Code duplicated, block: B:131:0x0435  */
    /* JADX WARN: Code duplicated, block: B:133:0x0441  */
    /* JADX WARN: Code duplicated, block: B:135:0x045d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x045e A[PHI: r0
  0x045e: PHI (r0v83 java.lang.Object) = (r0v80 java.lang.Object), (r0v1 java.lang.Object) binds: [B:134:0x045b, B:17:0x0117] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x045f  */
    /* JADX WARN: Code duplicated, block: B:140:0x046d  */
    /* JADX WARN: Code duplicated, block: B:141:0x046f A[Catch: all -> 0x0488, TryCatch #3 {all -> 0x0488, blocks: (B:138:0x0463, B:149:0x048a, B:141:0x046f, B:142:0x0473, B:144:0x0479), top: B:339:0x0463 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0479 A[Catch: all -> 0x0488, TryCatch #3 {all -> 0x0488, blocks: (B:138:0x0463, B:149:0x048a, B:141:0x046f, B:142:0x0473, B:144:0x0479), top: B:339:0x0463 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x049b  */
    /* JADX WARN: Code duplicated, block: B:157:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:159:0x04af  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:162:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:164:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:165:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:168:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:169:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:172:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:174:0x0504 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0512 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0514  */
    /* JADX WARN: Code duplicated, block: B:182:0x0517  */
    /* JADX WARN: Code duplicated, block: B:185:0x0527  */
    /* JADX WARN: Code duplicated, block: B:187:0x052a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0534 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x053e  */
    /* JADX WARN: Code duplicated, block: B:197:0x054c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0552  */
    /* JADX WARN: Code duplicated, block: B:202:0x0564 A[Catch: all -> 0x0569, TRY_LEAVE, TryCatch #4 {all -> 0x0569, blocks: (B:200:0x055c, B:202:0x0564), top: B:341:0x055c }] */
    /* JADX WARN: Code duplicated, block: B:206:0x056d  */
    /* JADX WARN: Code duplicated, block: B:211:0x057b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0588 A[Catch: all -> 0x0593, TryCatch #1 {all -> 0x0593, blocks: (B:213:0x057e, B:215:0x0588, B:217:0x058e), top: B:335:0x057e }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0595  */
    /* JADX WARN: Code duplicated, block: B:226:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:229:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:230:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:233:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:234:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:237:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:240:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:242:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:244:0x0635 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:245:0x0636  */
    /* JADX WARN: Code duplicated, block: B:248:0x0651  */
    /* JADX WARN: Code duplicated, block: B:250:0x0655  */
    /* JADX WARN: Code duplicated, block: B:252:0x065b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0660  */
    /* JADX WARN: Code duplicated, block: B:257:0x0675  */
    /* JADX WARN: Code duplicated, block: B:260:0x067f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0693  */
    /* JADX WARN: Code duplicated, block: B:265:0x06a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:270:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:271:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:273:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:274:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:277:0x06ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:278:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:280:0x0704  */
    /* JADX WARN: Code duplicated, block: B:282:0x0726 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:283:0x0727  */
    /* JADX WARN: Code duplicated, block: B:286:0x0739  */
    /* JADX WARN: Code duplicated, block: B:288:0x075a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:289:0x075b  */
    /* JADX WARN: Code duplicated, block: B:28:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:291:0x0774  */
    /* JADX WARN: Code duplicated, block: B:294:0x078c A[Catch: all -> 0x0793, TRY_LEAVE, TryCatch #2 {all -> 0x0793, blocks: (B:292:0x077b, B:294:0x078c), top: B:337:0x077b }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0797  */
    /* JADX WARN: Code duplicated, block: B:305:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:308:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:309:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:312:0x0816 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x0846  */
    /* JADX WARN: Code duplicated, block: B:31:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:320:0x085a  */
    /* JADX WARN: Code duplicated, block: B:322:0x0864 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:331:0x0889  */
    /* JADX WARN: Code duplicated, block: B:33:0x01db  */
    /* JADX WARN: Code duplicated, block: B:343:0x065d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x046d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:? A[LOOP:1: B:142:0x0473->B:349:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x022c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x022d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0243  */
    /* JADX WARN: Code duplicated, block: B:41:0x024f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0252  */
    /* JADX WARN: Code duplicated, block: B:44:0x0255  */
    /* JADX WARN: Code duplicated, block: B:46:0x0276 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0277 A[PHI: r0
  0x0277: PHI (r0v21 java.lang.Object) = (r0v19 java.lang.Object), (r0v1 java.lang.Object) binds: [B:45:0x0274, B:19:0x0151] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0278  */
    /* JADX WARN: Code duplicated, block: B:51:0x0291  */
    /* JADX WARN: Code duplicated, block: B:53:0x029b A[LOOP:2: B:49:0x028b->B:53:0x029b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x02d4 A[LOOP:3: B:57:0x02ce->B:59:0x02d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0302  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:95:0x0373  */
    /* JADX WARN: Code duplicated, block: B:98:0x0384  */
    public final Object r(String str, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C9222yJ2 c9222yJ2;
        String str2;
        boolean z3;
        boolean z4;
        Object objA;
        AJ2 aj2;
        MayaAccessibilityService mayaAccessibilityService;
        long jCurrentTimeMillis;
        C5766lQ1 c5766lQ1;
        boolean z5;
        boolean z6;
        int i;
        String str3;
        String str4;
        AJ2 aj3;
        XU xu;
        Object objB0;
        String str5;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z7;
        AJ2 aj4;
        C5766lQ1 c5766lQ2;
        C5766lQ1 c5766lQ3;
        String str6;
        boolean z8;
        long j;
        JSONObject jSONObjectR;
        String str7;
        String str8;
        String str9;
        boolean z9;
        long j2;
        String str10;
        AJ2 aj5;
        MayaAccessibilityService mayaAccessibilityService3;
        InterfaceC9665zz0 interfaceC9665zz0H;
        C9129xz0 c9129xz0;
        boolean z10;
        ArrayList arrayList;
        Iterator it;
        int i2;
        ArrayList arrayList2;
        Iterator it2;
        Iterator it3;
        C2493Xz c2493XzB;
        AccessibilityNodeInfo accessibilityNodeInfo;
        long j3;
        MayaAccessibilityService mayaAccessibilityService4;
        AJ2 aj6;
        C5766lQ1 c5766lQ4;
        Object objB1;
        C5766lQ1 c5766lQ5;
        long j4;
        String str11;
        boolean z11;
        C5766lQ1 c5766lQ6;
        C8208uY0 c8208uY0;
        C2493Xz c2493Xz;
        String str12;
        String str13;
        Object next;
        int i3;
        String str14;
        String str15;
        String str16;
        Object obj;
        String str17;
        XU xu2;
        String str18;
        String str19;
        Object nu1;
        Object nu2;
        String viewIdResourceName;
        boolean z12;
        String strJ0;
        CharSequence contentDescription;
        String string;
        EnumC4770hh0 enumC4770hh0C;
        boolean zIsPassword;
        String str20;
        boolean z13;
        long j5;
        XU xu3;
        String str21;
        long j6;
        String str22;
        boolean z14;
        String str23;
        C5766lQ1 c5766lQ7;
        boolean z15;
        String str24;
        boolean z16;
        JSONObject jSONObjectR2;
        AccessibilityNodeInfo labeledBy;
        Object string2;
        CharSequence text;
        CharSequence hintText;
        Object string3;
        InterfaceC9665zz0 interfaceC9665zz0H2;
        int i4;
        Object nu3;
        Object obj2;
        boolean zBooleanValue;
        String str25;
        String str26;
        String strE;
        int i5;
        String strG;
        String str27;
        JSONObject jSONObjectR3;
        int iC;
        String str28;
        String strE2;
        List<AccessibilityWindowInfo> windows;
        Iterator<T> it4;
        boolean z17;
        C4205fb1 c4205fb1;
        String str29;
        EnumC6799pG2 enumC6799pG2;
        boolean z18;
        String str30;
        List listE0;
        Iterator it5;
        String str31;
        EnumC6799pG2 enumC6799pG3;
        boolean z19;
        MayaAccessibilityService mayaAccessibilityService5;
        EnumC6799pG2 enumC6799pG4;
        AJ2 aj7;
        String lowerCase;
        EnumC7067qG2 enumC7067qG2;
        EnumC6799pG2 enumC6799pG5;
        boolean z20;
        MayaAccessibilityService mayaAccessibilityService6;
        String str32;
        boolean z21;
        boolean zBooleanValue2;
        MayaAccessibilityService mayaAccessibilityService7;
        boolean zI;
        MayaAccessibilityService mayaAccessibilityService8;
        EnumC6799pG2 enumC6799pG6;
        AJ2 aj8;
        String str33;
        boolean z22;
        MayaAccessibilityService mayaAccessibilityService9;
        AJ2 aj9;
        boolean z23;
        boolean z24;
        String str34;
        MayaAccessibilityService mayaAccessibilityService10;
        C5766lQ1 c5766lQ8;
        Object nu4;
        Object num;
        int iIntValue;
        boolean z25;
        String str35;
        String str36;
        String str37;
        String str38;
        JSONObject jSONObjectR4;
        CharSequence text2;
        int length;
        if (interfaceC4174fU instanceof C9222yJ2) {
            c9222yJ2 = (C9222yJ2) interfaceC4174fU;
            int i6 = c9222yJ2.e0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c9222yJ2.e0 = i6 - Integer.MIN_VALUE;
            } else {
                c9222yJ2 = new C9222yJ2(this, interfaceC4174fU);
            }
        } else {
            c9222yJ2 = new C9222yJ2(this, interfaceC4174fU);
        }
        Object objQ = c9222yJ2.c0;
        XU xu4 = XU.O;
        String str39 = " pkg=";
        String str40 = "_reason";
        String str41 = "message";
        String str42 = "success";
        switch (c9222yJ2.e0) {
            case 0:
                Gg3.i(objQ);
                C3775e c3775e = C3775e.a;
                c9222yJ2.R = this;
                str2 = str;
                c9222yJ2.S = str2;
                z3 = z;
                c9222yJ2.Y = z3;
                z4 = z2;
                c9222yJ2.Z = z4;
                c9222yJ2.e0 = 1;
                objA = C3775e.a.a(2500L, c9222yJ2);
                if (objA == xu4) {
                    return xu4;
                }
                aj2 = this;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR.put("_reason", "needs_permission");
                    }
                    return jSONObjectR;
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                c5766lQ1 = new C5766lQ1();
                C2413Xf c2413Xf = new C2413Xf(mayaAccessibilityService, 9);
                c9222yJ2.R = aj2;
                c9222yJ2.S = str2;
                c9222yJ2.T = mayaAccessibilityService;
                c9222yJ2.U = "none";
                c9222yJ2.V = c5766lQ1;
                c9222yJ2.W = c5766lQ1;
                c9222yJ2.Y = z3;
                c9222yJ2.Z = z4;
                c9222yJ2.b0 = jCurrentTimeMillis;
                c9222yJ2.e0 = 2;
                z5 = z3;
                z6 = z4;
                i = 10;
                str3 = " search=";
                str4 = "no_unique_control";
                aj3 = aj2;
                xu = xu4;
                objB0 = mayaAccessibilityService.b0(2500L, 200L, c2413Xf, c9222yJ2);
                if (objB0 == xu) {
                    return xu;
                }
                str5 = str2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                objQ = objB0;
                z7 = z6;
                aj4 = aj3;
                c5766lQ2 = c5766lQ1;
                c5766lQ3 = c5766lQ2;
                str6 = "none";
                z8 = z5;
                j = jCurrentTimeMillis;
                c5766lQ2.O = objQ;
                if (c5766lQ3.O == null) {
                    interfaceC9665zz0H = mayaAccessibilityService2.s().h();
                    if (interfaceC9665zz0H instanceof C9129xz0) {
                        c9129xz0 = (C9129xz0) interfaceC9665zz0H;
                    } else {
                        c9129xz0 = null;
                    }
                    if (c9129xz0 != null) {
                        C0794Hq c0794Hq = c9129xz0.a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 3;
                        objQ = aj4.q(mayaAccessibilityService2, c0794Hq, str5, z7, j, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    z10 = z7;
                    ArrayList arrayListB = mayaAccessibilityService2.b();
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, i));
                    it = arrayListB.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C8208uY0 c8208uY1 = (C8208uY0) next;
                        arrayList.add(new C8208uY0(c8208uY1.a, C2493Xz.a(c8208uY1.b, i2)));
                        it = it;
                        i2 = i3;
                    }
                    List list = AbstractC4057f22.a;
                    arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C8208uY0) it2.next()).b);
                    }
                    Set set = GH0.a;
                    ArrayList arrayList3 = new ArrayList();
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Iterator it6 = it3;
                        c2493Xz = (C2493Xz) next2;
                        List list2 = AbstractC4057f22.a;
                        String str43 = str40;
                        if (!c2493Xz.g || c2493Xz.i || !c2493Xz.h || c2493Xz.e.i()) {
                            str12 = str42;
                            str13 = str41;
                        } else {
                            String str44 = c2493Xz.d;
                            str12 = str42;
                            if (str44 != null) {
                                String lowerCase2 = str44.toLowerCase(Locale.ROOT);
                                str13 = str41;
                                if (AbstractC5868ln2.x(lowerCase2, "search", false)) {
                                    List list3 = AbstractC4057f22.c;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it7 = list3.iterator();
                                        while (true) {
                                            if (it7.hasNext()) {
                                                Iterator it8 = it7;
                                                if (!AbstractC5868ln2.x(lowerCase2, (String) it7.next(), false)) {
                                                    it7 = it8;
                                                }
                                            }
                                        }
                                    }
                                    arrayList3.add(next2);
                                }
                            } else {
                                str13 = str41;
                            }
                            if (AbstractC4057f22.a(c2493Xz.b) || AbstractC4057f22.a(c2493Xz.c)) {
                                arrayList3.add(next2);
                            }
                        }
                        it3 = it6;
                        str40 = str43;
                        str42 = str12;
                        str41 = str13;
                    }
                    str7 = str40;
                    str8 = str42;
                    str9 = str41;
                    c2493XzB = GH0.b(arrayList3);
                    if (c2493XzB != null || (c8208uY0 = (C8208uY0) AbstractC6552oM.L(c2493XzB.a, arrayList)) == null) {
                        accessibilityNodeInfo = null;
                    } else {
                        accessibilityNodeInfo = c8208uY0.a;
                    }
                    if (c2493XzB == null) {
                        str10 = str4;
                    } else if (accessibilityNodeInfo == null) {
                        str10 = "control_gone";
                    } else if (mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                        str10 = "tapped";
                    } else {
                        str10 = "tap_refused";
                    }
                    if (str10.equals("tapped")) {
                        C2413Xf c2413Xf2 = new C2413Xf(mayaAccessibilityService2, 8);
                        c9222yJ2.R = aj4;
                        c9222yJ2.S = str5;
                        c9222yJ2.T = mayaAccessibilityService2;
                        c9222yJ2.U = str10;
                        c9222yJ2.V = c5766lQ3;
                        c9222yJ2.W = c5766lQ3;
                        c9222yJ2.Y = z8;
                        c9222yJ2.Z = z10;
                        j3 = j;
                        c9222yJ2.b0 = j3;
                        c9222yJ2.e0 = 4;
                        mayaAccessibilityService4 = mayaAccessibilityService2;
                        str5 = str5;
                        aj6 = aj4;
                        c5766lQ4 = c5766lQ3;
                        objB1 = mayaAccessibilityService2.b0(2000L, 200L, c2413Xf2, c9222yJ2);
                        if (objB1 == xu) {
                            return xu;
                        }
                        c5766lQ5 = c5766lQ4;
                        j4 = j3;
                        str11 = str10;
                        z11 = z10;
                        objQ = objB1;
                        c5766lQ6 = c5766lQ5;
                        c5766lQ6.O = objQ;
                        z9 = z11;
                        str10 = str11;
                        c5766lQ3 = c5766lQ5;
                        aj5 = aj6;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        j2 = j4;
                        str14 = str5;
                        if (c5766lQ3.O == null) {
                            c5766lQ3.O = mayaAccessibilityService3.r();
                        }
                        MayaAccessibilityService mayaAccessibilityService11 = MayaAccessibilityService.V;
                        str15 = MayaAccessibilityService.W;
                        if (str15 == null) {
                            str16 = "";
                        } else {
                            str16 = str15;
                        }
                        obj = c5766lQ3.O;
                        if (obj == null) {
                            interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                            if (interfaceC9665zz0H2 instanceof C9129xz0) {
                                C0794Hq c0794Hq2 = ((C9129xz0) interfaceC9665zz0H2).a;
                                c9222yJ2.R = null;
                                c9222yJ2.S = null;
                                c9222yJ2.T = null;
                                c9222yJ2.U = null;
                                c9222yJ2.V = null;
                                c9222yJ2.W = null;
                                c9222yJ2.e0 = 5;
                                objQ = aj5.q(mayaAccessibilityService3, c0794Hq2, str14, z9, j2, c9222yJ2);
                                if (objQ == xu) {
                                    return xu;
                                }
                                return objQ;
                            }
                            i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                            try {
                                windows = mayaAccessibilityService3.getWindows();
                                if (windows.isEmpty()) {
                                    z17 = false;
                                } else {
                                    it4 = windows.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            z17 = false;
                                        } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                            z17 = true;
                                        }
                                    }
                                }
                                nu3 = Boolean.valueOf(z17);
                                break;
                            } catch (Throwable th) {
                                nu3 = new NU1(th);
                            }
                            obj2 = Boolean.FALSE;
                            if (nu3 instanceof NU1) {
                                nu3 = obj2;
                            }
                            zBooleanValue = ((Boolean) nu3).booleanValue();
                            File file = AbstractC3806e6.a;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
                            if (i4 == 1) {
                                str25 = "OLD_ANDROID";
                            } else if (i4 == 2) {
                                str25 = "NOT_GRANTED";
                            } else {
                                if (i4 != 3) {
                                    throw null;
                                }
                                str25 = "NO_KEYBOARD";
                            }
                            String lowerCase3 = str25.toLowerCase(Locale.ROOT);
                            StringBuilder sbL = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis2, str3, str10);
                            sbL.append(" ime=");
                            sbL.append(lowerCase3);
                            sbL.append(" kb=");
                            sbL.append(zBooleanValue);
                            sbL.append(str39);
                            sbL.append(str16);
                            AbstractC3806e6.c(sbL.toString());
                            if (AbstractC2894ag3.b(str10, str4)) {
                                str26 = ", aur ek akela search button bhi nahi tha";
                            } else {
                                str26 = "";
                            }
                            strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                            if (zBooleanValue) {
                                iC = AbstractC0094Ax.C(i4);
                                if (iC != 0 || iC == 1) {
                                    if (i4 == 1) {
                                        str28 = "Android 12 ya purana hai, jo ";
                                    } else {
                                        str28 = "Android ";
                                    }
                                    strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                                } else {
                                    if (iC != 2) {
                                        throw new C6288nN();
                                    }
                                    strE2 = "Keyboard khula dikh raha hai par us field tak meri pahunch abhi nahi bani. Keyboard band karo (press_keys('esc')), field pe ek baar phir tap_coordinates karo taaki keyboard naye sire se khule, phir ek baar type_text. Tab bhi na ho to user ko sach batao.";
                                }
                                strG = AbstractC3708dj.j(strE, strE2);
                                i5 = 3;
                            } else {
                                i5 = 3;
                                strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                            }
                            if (zBooleanValue || i4 == i5) {
                                str27 = "not_found";
                            } else {
                                str27 = "blocked_by_os";
                            }
                            jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                            if (!AbstractC8011tn2.o(str27)) {
                                jSONObjectR3.put(str7, str27);
                            }
                            return jSONObjectR3;
                        }
                        str17 = str7;
                        xu2 = xu;
                        str18 = str8;
                        str19 = str9;
                        List list4 = C5037ih0.a;
                        try {
                            hintText = ((AccessibilityNodeInfo) obj).getHintText();
                            if (hintText != null) {
                                string3 = hintText.toString();
                            } else {
                                string3 = null;
                            }
                            nu1 = string3;
                            break;
                        } catch (Throwable th2) {
                            nu1 = new NU1(th2);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        String str45 = (String) nu1;
                        try {
                            labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                            if (labeledBy == null && (text = labeledBy.getText()) != null) {
                                string2 = text.toString();
                            } else {
                                string2 = null;
                            }
                            nu2 = string2;
                            break;
                        } catch (Throwable th3) {
                            nu2 = new NU1(th3);
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        String str46 = (String) nu2;
                        viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                        z12 = z9;
                        if (viewIdResourceName != null) {
                            strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                        } else {
                            strJ0 = null;
                        }
                        contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                        if (contentDescription != null) {
                            string = contentDescription.toString();
                        } else {
                            string = null;
                        }
                        enumC4770hh0C = C5037ih0.c(str45, str46, strJ0, string);
                        if (enumC4770hh0C != null) {
                            File file2 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                            jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObjectR2.put(str17, "blocked_by_policy");
                            }
                            return jSONObjectR2;
                        }
                        zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                        S72 s72D = S72.g.d(aj5.a);
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str10;
                        c9222yJ2.V = c5766lQ3;
                        c9222yJ2.W = str16;
                        c9222yJ2.Y = z8;
                        c9222yJ2.Z = z12;
                        str20 = str16;
                        z13 = z8;
                        j5 = j2;
                        c9222yJ2.b0 = j5;
                        c9222yJ2.a0 = zIsPassword;
                        c9222yJ2.e0 = 6;
                        objQ = AbstractC7301r83.d(s72D.f, c9222yJ2);
                        xu3 = xu2;
                        if (objQ == xu3) {
                            return xu3;
                        }
                        str21 = str19;
                        j6 = j5;
                        str22 = str17;
                        z14 = z13;
                        str23 = str20;
                        c5766lQ7 = c5766lQ3;
                        z15 = zIsPassword;
                        str24 = str10;
                        z16 = z12;
                        c4205fb1 = (C4205fb1) objQ;
                        aj5.getClass();
                        str29 = str18;
                        enumC6799pG2 = EnumC6799pG2.P;
                        if (z14) {
                            z18 = c4205fb1.d0;
                            EnumC6799pG2 enumC6799pG7 = EnumC6799pG2.O;
                            if (z18) {
                                str30 = str39;
                                listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                                if (!listE0.isEmpty()) {
                                    it5 = listE0.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            str31 = (String) it5.next();
                                            if (AbstractC5868ln2.s0(str31).toString().length() <= 0 && AbstractC8011tn2.u(str23, AbstractC5868ln2.s0(str31).toString(), false)) {
                                            }
                                            it5 = it5;
                                        }
                                    }
                                }
                            } else {
                                str30 = str39;
                            }
                            enumC6799pG3 = enumC6799pG7;
                            if (enumC6799pG3 == enumC6799pG2) {
                                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) c5766lQ7.O;
                                c9222yJ2.R = aj5;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService3;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG3;
                                c9222yJ2.Y = z16;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 8;
                                objQ = mayaAccessibilityService3.R(accessibilityNodeInfo2, str14, c9222yJ2);
                                if (objQ == xu3) {
                                    return xu3;
                                }
                                z19 = z16;
                                mayaAccessibilityService5 = mayaAccessibilityService3;
                                AJ2 aj10 = aj5;
                                enumC6799pG4 = enumC6799pG3;
                                aj7 = aj10;
                                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                                mayaAccessibilityService7 = mayaAccessibilityService5;
                                if (zBooleanValue2) {
                                    MayaAccessibilityService mayaAccessibilityService12 = mayaAccessibilityService7;
                                    zI = zBooleanValue2;
                                    mayaAccessibilityService8 = mayaAccessibilityService12;
                                    enumC6799pG6 = enumC6799pG4;
                                    aj8 = aj7;
                                    str33 = str24;
                                    z22 = false;
                                } else {
                                    c9222yJ2.R = aj7;
                                    c9222yJ2.S = str14;
                                    c9222yJ2.T = mayaAccessibilityService7;
                                    c9222yJ2.U = str24;
                                    c9222yJ2.V = c5766lQ7;
                                    c9222yJ2.W = str23;
                                    c9222yJ2.X = enumC6799pG4;
                                    c9222yJ2.Y = z19;
                                    c9222yJ2.b0 = j6;
                                    c9222yJ2.Z = z15;
                                    c9222yJ2.e0 = 9;
                                    mayaAccessibilityService9 = mayaAccessibilityService7;
                                    if (R03.b(400L, c9222yJ2) == xu3) {
                                        return xu3;
                                    }
                                    aj9 = aj7;
                                    z23 = z15;
                                    z24 = z19;
                                    str34 = str24;
                                    mayaAccessibilityService10 = mayaAccessibilityService9;
                                    c5766lQ8 = c5766lQ7;
                                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                    mayaAccessibilityService8 = mayaAccessibilityService10;
                                    str33 = str34;
                                    enumC6799pG6 = enumC6799pG4;
                                    c5766lQ7 = c5766lQ8;
                                    aj8 = aj9;
                                    z22 = zI;
                                    z19 = z24;
                                    z15 = z23;
                                }
                                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                                if (text2 != null) {
                                    length = text2.length();
                                } else {
                                    length = 0;
                                }
                                nu4 = new Integer(length);
                                MayaAccessibilityService mayaAccessibilityService13 = mayaAccessibilityService8;
                                num = new Integer(-1);
                                if (nu4 instanceof NU1) {
                                    nu4 = num;
                                }
                                iIntValue = ((Number) nu4).intValue();
                                File file3 = AbstractC3806e6.a;
                                int length2 = str14.length();
                                if (iIntValue <= 0) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                str35 = str14;
                                String lowerCase4 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                                long jCurrentTimeMillis3 = System.currentTimeMillis() - j6;
                                AJ2 aj11 = aj8;
                                C9222yJ2 c9222yJ3 = c9222yJ2;
                                StringBuilder sbD = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                                AbstractC0094Ax.x(sbD, length2, " got_len=", iIntValue, " empty=");
                                sbD.append(z25);
                                sbD.append(" pwd=");
                                sbD.append(z15);
                                sbD.append(" mode=");
                                AbstractC0707Gu0.p(sbD, lowerCase4, str3, str33, " wait_ms=");
                                sbD.append(jCurrentTimeMillis3);
                                sbD.append(str30);
                                sbD.append(str23);
                                AbstractC3806e6.c(sbD.toString());
                                if (!zI) {
                                }
                                if (zI) {
                                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                                }
                                str36 = str29;
                                str37 = str21;
                                if (!z15) {
                                }
                                str38 = str22;
                                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                                if (!AbstractC8011tn2.o("unverified")) {
                                    jSONObjectR4.put(str38, "unverified");
                                }
                                return jSONObjectR4;
                            }
                            AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) c5766lQ7.O;
                            lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                            if (lowerCase.equals("slow")) {
                                enumC7067qG2 = EnumC7067qG2.O;
                            } else if (lowerCase.equals("fast")) {
                                enumC7067qG2 = EnumC7067qG2.Q;
                            } else {
                                enumC7067qG2 = EnumC7067qG2.P;
                            }
                            c9222yJ2.R = aj5;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService3;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG3;
                            c9222yJ2.Y = z16;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 7;
                            objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo3, str14, enumC7067qG2, c9222yJ2);
                            if (objQ == xu3) {
                                return xu3;
                            }
                            enumC6799pG5 = enumC6799pG3;
                            z20 = z15;
                            aj7 = aj5;
                            mayaAccessibilityService6 = mayaAccessibilityService3;
                            str32 = str23;
                            z21 = z16;
                            zBooleanValue2 = ((Boolean) objQ).booleanValue();
                            str23 = str32;
                            mayaAccessibilityService7 = mayaAccessibilityService6;
                            enumC6799pG4 = enumC6799pG5;
                            z19 = z21;
                            z15 = z20;
                            if (zBooleanValue2) {
                                c9222yJ2.R = aj7;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService7;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG4;
                                c9222yJ2.Y = z19;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 9;
                                mayaAccessibilityService9 = mayaAccessibilityService7;
                                if (R03.b(400L, c9222yJ2) == xu3) {
                                    return xu3;
                                }
                                aj9 = aj7;
                                z23 = z15;
                                z24 = z19;
                                str34 = str24;
                                mayaAccessibilityService10 = mayaAccessibilityService9;
                                c5766lQ8 = c5766lQ7;
                                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                mayaAccessibilityService8 = mayaAccessibilityService10;
                                str33 = str34;
                                enumC6799pG6 = enumC6799pG4;
                                c5766lQ7 = c5766lQ8;
                                aj8 = aj9;
                                z22 = zI;
                                z19 = z24;
                                z15 = z23;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService14 = mayaAccessibilityService7;
                                zI = zBooleanValue2;
                                mayaAccessibilityService8 = mayaAccessibilityService14;
                                enumC6799pG6 = enumC6799pG4;
                                aj8 = aj7;
                                str33 = str24;
                                z22 = false;
                            }
                            try {
                                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                                if (text2 != null) {
                                    length = text2.length();
                                } else {
                                    length = 0;
                                }
                                try {
                                    nu4 = new Integer(length);
                                } catch (Throwable th4) {
                                    th = th4;
                                    nu4 = new NU1(th);
                                }
                                break;
                            } catch (Throwable th5) {
                                th = th5;
                                xu3 = xu3;
                            }
                            MayaAccessibilityService mayaAccessibilityService15 = mayaAccessibilityService8;
                            num = new Integer(-1);
                            if (nu4 instanceof NU1) {
                                nu4 = num;
                            }
                            iIntValue = ((Number) nu4).intValue();
                            File file4 = AbstractC3806e6.a;
                            int length3 = str14.length();
                            if (iIntValue <= 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            str35 = str14;
                            String lowerCase5 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - j6;
                            AJ2 aj12 = aj8;
                            C9222yJ2 c9222yJ4 = c9222yJ2;
                            StringBuilder sbD2 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                            AbstractC0094Ax.x(sbD2, length3, " got_len=", iIntValue, " empty=");
                            sbD2.append(z25);
                            sbD2.append(" pwd=");
                            sbD2.append(z15);
                            sbD2.append(" mode=");
                            AbstractC0707Gu0.p(sbD2, lowerCase5, str3, str33, " wait_ms=");
                            sbD2.append(jCurrentTimeMillis4);
                            sbD2.append(str30);
                            sbD2.append(str23);
                            AbstractC3806e6.c(sbD2.toString());
                            if (!zI && z19) {
                                AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) c5766lQ7.O;
                                c9222yJ4.R = null;
                                c9222yJ4.S = null;
                                c9222yJ4.T = null;
                                c9222yJ4.U = null;
                                c9222yJ4.V = null;
                                c9222yJ4.W = null;
                                c9222yJ4.X = null;
                                c9222yJ4.e0 = 10;
                                XU xu5 = xu3;
                                objQ = aj12.l(mayaAccessibilityService15, accessibilityNodeInfo4, str35, str23, c9222yJ4);
                                return objQ == xu5 ? xu5 : objQ;
                            }
                            if (zI) {
                                return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                            }
                            str36 = str29;
                            str37 = str21;
                            if (!z15 && iIntValue <= 0) {
                                JSONObject jSONObjectR5 = AbstractC0094Ax.r(str36, str37, "Password field me type kiya, par Android password field padhne nahi deta, isliye confirm nahi kar sakti ki poora gaya. Aage badhne se pehle user se screen pe check karwa lo.", true);
                                if (!AbstractC8011tn2.o("unverified")) {
                                    jSONObjectR5.put(str22, "unverified");
                                }
                                return jSONObjectR5;
                            }
                            str38 = str22;
                            jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                            if (!AbstractC8011tn2.o("unverified")) {
                                jSONObjectR4.put(str38, "unverified");
                            }
                            return jSONObjectR4;
                        }
                        str30 = str39;
                        enumC6799pG3 = enumC6799pG2;
                        if (enumC6799pG3 == enumC6799pG2) {
                            AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) c5766lQ7.O;
                            c9222yJ2.R = aj5;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService3;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG3;
                            c9222yJ2.Y = z16;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 8;
                            objQ = mayaAccessibilityService3.R(accessibilityNodeInfo5, str14, c9222yJ2);
                            if (objQ == xu3) {
                                return xu3;
                            }
                            z19 = z16;
                            mayaAccessibilityService5 = mayaAccessibilityService3;
                            AJ2 aj13 = aj5;
                            enumC6799pG4 = enumC6799pG3;
                            aj7 = aj13;
                            zBooleanValue2 = ((Boolean) objQ).booleanValue();
                            mayaAccessibilityService7 = mayaAccessibilityService5;
                            if (zBooleanValue2) {
                                c9222yJ2.R = aj7;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService7;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG4;
                                c9222yJ2.Y = z19;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 9;
                                mayaAccessibilityService9 = mayaAccessibilityService7;
                                if (R03.b(400L, c9222yJ2) == xu3) {
                                    return xu3;
                                }
                                aj9 = aj7;
                                z23 = z15;
                                z24 = z19;
                                str34 = str24;
                                mayaAccessibilityService10 = mayaAccessibilityService9;
                                c5766lQ8 = c5766lQ7;
                                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                mayaAccessibilityService8 = mayaAccessibilityService10;
                                str33 = str34;
                                enumC6799pG6 = enumC6799pG4;
                                c5766lQ7 = c5766lQ8;
                                aj8 = aj9;
                                z22 = zI;
                                z19 = z24;
                                z15 = z23;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService16 = mayaAccessibilityService7;
                                zI = zBooleanValue2;
                                mayaAccessibilityService8 = mayaAccessibilityService16;
                                enumC6799pG6 = enumC6799pG4;
                                aj8 = aj7;
                                str33 = str24;
                                z22 = false;
                            }
                            ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                            text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                            if (text2 != null) {
                                length = text2.length();
                            } else {
                                length = 0;
                            }
                            nu4 = new Integer(length);
                            MayaAccessibilityService mayaAccessibilityService17 = mayaAccessibilityService8;
                            num = new Integer(-1);
                            if (nu4 instanceof NU1) {
                                nu4 = num;
                            }
                            iIntValue = ((Number) nu4).intValue();
                            File file5 = AbstractC3806e6.a;
                            int length4 = str14.length();
                            if (iIntValue <= 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            str35 = str14;
                            String lowerCase6 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                            long jCurrentTimeMillis5 = System.currentTimeMillis() - j6;
                            AJ2 aj14 = aj8;
                            C9222yJ2 c9222yJ5 = c9222yJ2;
                            StringBuilder sbD3 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                            AbstractC0094Ax.x(sbD3, length4, " got_len=", iIntValue, " empty=");
                            sbD3.append(z25);
                            sbD3.append(" pwd=");
                            sbD3.append(z15);
                            sbD3.append(" mode=");
                            AbstractC0707Gu0.p(sbD3, lowerCase6, str3, str33, " wait_ms=");
                            sbD3.append(jCurrentTimeMillis5);
                            sbD3.append(str30);
                            sbD3.append(str23);
                            AbstractC3806e6.c(sbD3.toString());
                            if (!zI) {
                            }
                            if (zI) {
                                return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                            }
                            str36 = str29;
                            str37 = str21;
                            if (!z15) {
                            }
                            str38 = str22;
                            jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                            if (!AbstractC8011tn2.o("unverified")) {
                                jSONObjectR4.put(str38, "unverified");
                            }
                            return jSONObjectR4;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo6 = (AccessibilityNodeInfo) c5766lQ7.O;
                        lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                        if (lowerCase.equals("slow")) {
                            enumC7067qG2 = EnumC7067qG2.O;
                        } else if (lowerCase.equals("fast")) {
                            enumC7067qG2 = EnumC7067qG2.Q;
                        } else {
                            enumC7067qG2 = EnumC7067qG2.P;
                        }
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 7;
                        objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo6, str14, enumC7067qG2, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        enumC6799pG5 = enumC6799pG3;
                        z20 = z15;
                        aj7 = aj5;
                        mayaAccessibilityService6 = mayaAccessibilityService3;
                        str32 = str23;
                        z21 = z16;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        str23 = str32;
                        mayaAccessibilityService7 = mayaAccessibilityService6;
                        enumC6799pG4 = enumC6799pG5;
                        z19 = z21;
                        z15 = z20;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService18 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService18;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService19 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file6 = AbstractC3806e6.a;
                        int length5 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase7 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis6 = System.currentTimeMillis() - j6;
                        AJ2 aj15 = aj8;
                        C9222yJ2 c9222yJ6 = c9222yJ2;
                        StringBuilder sbD4 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD4, length5, " got_len=", iIntValue, " empty=");
                        sbD4.append(z25);
                        sbD4.append(" pwd=");
                        sbD4.append(z15);
                        sbD4.append(" mode=");
                        AbstractC0707Gu0.p(sbD4, lowerCase7, str3, str33, " wait_ms=");
                        sbD4.append(jCurrentTimeMillis6);
                        sbD4.append(str30);
                        sbD4.append(str23);
                        AbstractC3806e6.c(sbD4.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    z9 = z10;
                    j2 = j;
                } else {
                    str7 = "_reason";
                    str8 = "success";
                    str9 = "message";
                    z9 = z7;
                    j2 = j;
                    str10 = str6;
                }
                aj5 = aj4;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str14 = str5;
                if (c5766lQ3.O == null) {
                    c5766lQ3.O = mayaAccessibilityService3.r();
                }
                MayaAccessibilityService mayaAccessibilityService110 = MayaAccessibilityService.V;
                str15 = MayaAccessibilityService.W;
                if (str15 == null) {
                    str16 = "";
                } else {
                    str16 = str15;
                }
                obj = c5766lQ3.O;
                if (obj == null) {
                    interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                    if (interfaceC9665zz0H2 instanceof C9129xz0) {
                        C0794Hq c0794Hq3 = ((C9129xz0) interfaceC9665zz0H2).a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 5;
                        objQ = aj5.q(mayaAccessibilityService3, c0794Hq3, str14, z9, j2, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                    windows = mayaAccessibilityService3.getWindows();
                    if (windows.isEmpty()) {
                        z17 = false;
                    } else {
                        it4 = windows.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z17 = false;
                            } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                z17 = true;
                            }
                        }
                    }
                    nu3 = Boolean.valueOf(z17);
                    obj2 = Boolean.FALSE;
                    if (nu3 instanceof NU1) {
                        nu3 = obj2;
                    }
                    zBooleanValue = ((Boolean) nu3).booleanValue();
                    File file7 = AbstractC3806e6.a;
                    long jCurrentTimeMillis7 = System.currentTimeMillis() - j2;
                    if (i4 == 1) {
                        str25 = "OLD_ANDROID";
                    } else if (i4 == 2) {
                        str25 = "NOT_GRANTED";
                    } else {
                        if (i4 != 3) {
                            throw null;
                        }
                        str25 = "NO_KEYBOARD";
                    }
                    String lowerCase8 = str25.toLowerCase(Locale.ROOT);
                    StringBuilder sbL2 = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis7, str3, str10);
                    sbL2.append(" ime=");
                    sbL2.append(lowerCase8);
                    sbL2.append(" kb=");
                    sbL2.append(zBooleanValue);
                    sbL2.append(str39);
                    sbL2.append(str16);
                    AbstractC3806e6.c(sbL2.toString());
                    if (AbstractC2894ag3.b(str10, str4)) {
                        str26 = ", aur ek akela search button bhi nahi tha";
                    } else {
                        str26 = "";
                    }
                    strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                    if (zBooleanValue) {
                        iC = AbstractC0094Ax.C(i4);
                        if (iC != 0) {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        } else {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        }
                        strG = AbstractC3708dj.j(strE, strE2);
                        i5 = 3;
                    } else {
                        i5 = 3;
                        strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                    }
                    if (zBooleanValue) {
                        str27 = "not_found";
                    } else {
                        str27 = "not_found";
                    }
                    jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                    if (!AbstractC8011tn2.o(str27)) {
                        jSONObjectR3.put(str7, str27);
                    }
                    return jSONObjectR3;
                }
                str17 = str7;
                xu2 = xu;
                str18 = str8;
                str19 = str9;
                List list5 = C5037ih0.a;
                hintText = ((AccessibilityNodeInfo) obj).getHintText();
                if (hintText != null) {
                    string3 = hintText.toString();
                    break;
                } else {
                    string3 = null;
                }
                nu1 = string3;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str47 = (String) nu1;
                labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                if (labeledBy == null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                nu2 = string2;
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                String str48 = (String) nu2;
                viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                z12 = z9;
                if (viewIdResourceName != null) {
                    strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                } else {
                    strJ0 = null;
                }
                contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                if (contentDescription != null) {
                    string = contentDescription.toString();
                } else {
                    string = null;
                }
                enumC4770hh0C = C5037ih0.c(str47, str48, strJ0, string);
                if (enumC4770hh0C != null) {
                    File file8 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                    jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR2.put(str17, "blocked_by_policy");
                    }
                    return jSONObjectR2;
                }
                zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                S72 s72D2 = S72.g.d(aj5.a);
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str10;
                c9222yJ2.V = c5766lQ3;
                c9222yJ2.W = str16;
                c9222yJ2.Y = z8;
                c9222yJ2.Z = z12;
                str20 = str16;
                z13 = z8;
                j5 = j2;
                c9222yJ2.b0 = j5;
                c9222yJ2.a0 = zIsPassword;
                c9222yJ2.e0 = 6;
                objQ = AbstractC7301r83.d(s72D2.f, c9222yJ2);
                xu3 = xu2;
                if (objQ == xu3) {
                    return xu3;
                }
                str21 = str19;
                j6 = j5;
                str22 = str17;
                z14 = z13;
                str23 = str20;
                c5766lQ7 = c5766lQ3;
                z15 = zIsPassword;
                str24 = str10;
                z16 = z12;
                c4205fb1 = (C4205fb1) objQ;
                aj5.getClass();
                str29 = str18;
                enumC6799pG2 = EnumC6799pG2.P;
                if (z14) {
                    z18 = c4205fb1.d0;
                    EnumC6799pG2 enumC6799pG8 = EnumC6799pG2.O;
                    if (z18) {
                        str30 = str39;
                    } else {
                        str30 = str39;
                        listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                        if (!listE0.isEmpty()) {
                            it5 = listE0.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    str31 = (String) it5.next();
                                    if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                    }
                                    it5 = it5;
                                }
                            }
                        }
                    }
                    enumC6799pG3 = enumC6799pG8;
                    if (enumC6799pG3 == enumC6799pG2) {
                        AccessibilityNodeInfo accessibilityNodeInfo7 = (AccessibilityNodeInfo) c5766lQ7.O;
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 8;
                        objQ = mayaAccessibilityService3.R(accessibilityNodeInfo7, str14, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        z19 = z16;
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        AJ2 aj16 = aj5;
                        enumC6799pG4 = enumC6799pG3;
                        aj7 = aj16;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        mayaAccessibilityService7 = mayaAccessibilityService5;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService111 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService111;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService112 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file9 = AbstractC3806e6.a;
                        int length6 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase9 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis8 = System.currentTimeMillis() - j6;
                        AJ2 aj17 = aj8;
                        C9222yJ2 c9222yJ7 = c9222yJ2;
                        StringBuilder sbD5 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD5, length6, " got_len=", iIntValue, " empty=");
                        sbD5.append(z25);
                        sbD5.append(" pwd=");
                        sbD5.append(z15);
                        sbD5.append(" mode=");
                        AbstractC0707Gu0.p(sbD5, lowerCase9, str3, str33, " wait_ms=");
                        sbD5.append(jCurrentTimeMillis8);
                        sbD5.append(str30);
                        sbD5.append(str23);
                        AbstractC3806e6.c(sbD5.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) c5766lQ7.O;
                    lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                    if (lowerCase.equals("slow")) {
                        enumC7067qG2 = EnumC7067qG2.O;
                    } else if (lowerCase.equals("fast")) {
                        enumC7067qG2 = EnumC7067qG2.Q;
                    } else {
                        enumC7067qG2 = EnumC7067qG2.P;
                    }
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 7;
                    objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo8, str14, enumC7067qG2, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    enumC6799pG5 = enumC6799pG3;
                    z20 = z15;
                    aj7 = aj5;
                    mayaAccessibilityService6 = mayaAccessibilityService3;
                    str32 = str23;
                    z21 = z16;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    str23 = str32;
                    mayaAccessibilityService7 = mayaAccessibilityService6;
                    enumC6799pG4 = enumC6799pG5;
                    z19 = z21;
                    z15 = z20;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService113 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService113;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService114 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file10 = AbstractC3806e6.a;
                    int length7 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase10 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis9 = System.currentTimeMillis() - j6;
                    AJ2 aj18 = aj8;
                    C9222yJ2 c9222yJ8 = c9222yJ2;
                    StringBuilder sbD6 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD6, length7, " got_len=", iIntValue, " empty=");
                    sbD6.append(z25);
                    sbD6.append(" pwd=");
                    sbD6.append(z15);
                    sbD6.append(" mode=");
                    AbstractC0707Gu0.p(sbD6, lowerCase10, str3, str33, " wait_ms=");
                    sbD6.append(jCurrentTimeMillis9);
                    sbD6.append(str30);
                    sbD6.append(str23);
                    AbstractC3806e6.c(sbD6.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                str30 = str39;
                enumC6799pG3 = enumC6799pG2;
                if (enumC6799pG3 == enumC6799pG2) {
                    AccessibilityNodeInfo accessibilityNodeInfo9 = (AccessibilityNodeInfo) c5766lQ7.O;
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 8;
                    objQ = mayaAccessibilityService3.R(accessibilityNodeInfo9, str14, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    z19 = z16;
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    AJ2 aj19 = aj5;
                    enumC6799pG4 = enumC6799pG3;
                    aj7 = aj19;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    mayaAccessibilityService7 = mayaAccessibilityService5;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService115 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService115;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService116 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file11 = AbstractC3806e6.a;
                    int length8 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase11 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis10 = System.currentTimeMillis() - j6;
                    AJ2 aj110 = aj8;
                    C9222yJ2 c9222yJ9 = c9222yJ2;
                    StringBuilder sbD7 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD7, length8, " got_len=", iIntValue, " empty=");
                    sbD7.append(z25);
                    sbD7.append(" pwd=");
                    sbD7.append(z15);
                    sbD7.append(" mode=");
                    AbstractC0707Gu0.p(sbD7, lowerCase11, str3, str33, " wait_ms=");
                    sbD7.append(jCurrentTimeMillis10);
                    sbD7.append(str30);
                    sbD7.append(str23);
                    AbstractC3806e6.c(sbD7.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                AccessibilityNodeInfo accessibilityNodeInfo10 = (AccessibilityNodeInfo) c5766lQ7.O;
                lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                if (lowerCase.equals("slow")) {
                    enumC7067qG2 = EnumC7067qG2.O;
                } else if (lowerCase.equals("fast")) {
                    enumC7067qG2 = EnumC7067qG2.Q;
                } else {
                    enumC7067qG2 = EnumC7067qG2.P;
                }
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str24;
                c9222yJ2.V = c5766lQ7;
                c9222yJ2.W = str23;
                c9222yJ2.X = enumC6799pG3;
                c9222yJ2.Y = z16;
                c9222yJ2.b0 = j6;
                c9222yJ2.Z = z15;
                c9222yJ2.e0 = 7;
                objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo10, str14, enumC7067qG2, c9222yJ2);
                if (objQ == xu3) {
                    return xu3;
                }
                enumC6799pG5 = enumC6799pG3;
                z20 = z15;
                aj7 = aj5;
                mayaAccessibilityService6 = mayaAccessibilityService3;
                str32 = str23;
                z21 = z16;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                str23 = str32;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                enumC6799pG4 = enumC6799pG5;
                z19 = z21;
                z15 = z20;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService117 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService117;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService118 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file12 = AbstractC3806e6.a;
                int length9 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase12 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis11 = System.currentTimeMillis() - j6;
                AJ2 aj111 = aj8;
                C9222yJ2 c9222yJ10 = c9222yJ2;
                StringBuilder sbD8 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD8, length9, " got_len=", iIntValue, " empty=");
                sbD8.append(z25);
                sbD8.append(" pwd=");
                sbD8.append(z15);
                sbD8.append(" mode=");
                AbstractC0707Gu0.p(sbD8, lowerCase12, str3, str33, " wait_ms=");
                sbD8.append(jCurrentTimeMillis11);
                sbD8.append(str30);
                sbD8.append(str23);
                AbstractC3806e6.c(sbD8.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 1:
                boolean z26 = c9222yJ2.Z;
                boolean z27 = c9222yJ2.Y;
                String str49 = c9222yJ2.S;
                AJ2 aj20 = c9222yJ2.R;
                Gg3.i(objQ);
                aj2 = aj20;
                objA = objQ;
                str2 = str49;
                z4 = z26;
                z3 = z27;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR.put("_reason", "needs_permission");
                    }
                    return jSONObjectR;
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                c5766lQ1 = new C5766lQ1();
                C2413Xf c2413Xf3 = new C2413Xf(mayaAccessibilityService, 9);
                c9222yJ2.R = aj2;
                c9222yJ2.S = str2;
                c9222yJ2.T = mayaAccessibilityService;
                c9222yJ2.U = "none";
                c9222yJ2.V = c5766lQ1;
                c9222yJ2.W = c5766lQ1;
                c9222yJ2.Y = z3;
                c9222yJ2.Z = z4;
                c9222yJ2.b0 = jCurrentTimeMillis;
                c9222yJ2.e0 = 2;
                z5 = z3;
                z6 = z4;
                i = 10;
                str3 = " search=";
                str4 = "no_unique_control";
                aj3 = aj2;
                xu = xu4;
                objB0 = mayaAccessibilityService.b0(2500L, 200L, c2413Xf3, c9222yJ2);
                if (objB0 == xu) {
                    return xu;
                }
                str5 = str2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                objQ = objB0;
                z7 = z6;
                aj4 = aj3;
                c5766lQ2 = c5766lQ1;
                c5766lQ3 = c5766lQ2;
                str6 = "none";
                z8 = z5;
                j = jCurrentTimeMillis;
                c5766lQ2.O = objQ;
                if (c5766lQ3.O == null) {
                    interfaceC9665zz0H = mayaAccessibilityService2.s().h();
                    if (interfaceC9665zz0H instanceof C9129xz0) {
                        c9129xz0 = (C9129xz0) interfaceC9665zz0H;
                    } else {
                        c9129xz0 = null;
                    }
                    if (c9129xz0 != null) {
                        C0794Hq c0794Hq4 = c9129xz0.a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 3;
                        objQ = aj4.q(mayaAccessibilityService2, c0794Hq4, str5, z7, j, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    z10 = z7;
                    ArrayList arrayListB2 = mayaAccessibilityService2.b();
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayListB2, i));
                    it = arrayListB2.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C8208uY0 c8208uY2 = (C8208uY0) next;
                        arrayList.add(new C8208uY0(c8208uY2.a, C2493Xz.a(c8208uY2.b, i2)));
                        it = it;
                        i2 = i3;
                    }
                    List list6 = AbstractC4057f22.a;
                    arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C8208uY0) it2.next()).b);
                    }
                    Set set2 = GH0.a;
                    ArrayList arrayList4 = new ArrayList();
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        Iterator it9 = it3;
                        c2493Xz = (C2493Xz) next3;
                        List list7 = AbstractC4057f22.a;
                        String str410 = str40;
                        if (c2493Xz.g) {
                            str12 = str42;
                            str13 = str41;
                        } else {
                            str12 = str42;
                            str13 = str41;
                        }
                        it3 = it9;
                        str40 = str410;
                        str42 = str12;
                        str41 = str13;
                    }
                    str7 = str40;
                    str8 = str42;
                    str9 = str41;
                    c2493XzB = GH0.b(arrayList4);
                    if (c2493XzB != null) {
                        accessibilityNodeInfo = null;
                    } else {
                        accessibilityNodeInfo = null;
                    }
                    if (c2493XzB == null) {
                        str10 = str4;
                    } else if (accessibilityNodeInfo == null) {
                        str10 = "control_gone";
                    } else if (mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                        str10 = "tapped";
                    } else {
                        str10 = "tap_refused";
                    }
                    if (str10.equals("tapped")) {
                        C2413Xf c2413Xf4 = new C2413Xf(mayaAccessibilityService2, 8);
                        c9222yJ2.R = aj4;
                        c9222yJ2.S = str5;
                        c9222yJ2.T = mayaAccessibilityService2;
                        c9222yJ2.U = str10;
                        c9222yJ2.V = c5766lQ3;
                        c9222yJ2.W = c5766lQ3;
                        c9222yJ2.Y = z8;
                        c9222yJ2.Z = z10;
                        j3 = j;
                        c9222yJ2.b0 = j3;
                        c9222yJ2.e0 = 4;
                        mayaAccessibilityService4 = mayaAccessibilityService2;
                        str5 = str5;
                        aj6 = aj4;
                        c5766lQ4 = c5766lQ3;
                        objB1 = mayaAccessibilityService2.b0(2000L, 200L, c2413Xf4, c9222yJ2);
                        if (objB1 == xu) {
                            return xu;
                        }
                        c5766lQ5 = c5766lQ4;
                        j4 = j3;
                        str11 = str10;
                        z11 = z10;
                        objQ = objB1;
                        c5766lQ6 = c5766lQ5;
                        c5766lQ6.O = objQ;
                        z9 = z11;
                        str10 = str11;
                        c5766lQ3 = c5766lQ5;
                        aj5 = aj6;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        j2 = j4;
                        str14 = str5;
                        if (c5766lQ3.O == null) {
                            c5766lQ3.O = mayaAccessibilityService3.r();
                        }
                        MayaAccessibilityService mayaAccessibilityService119 = MayaAccessibilityService.V;
                        str15 = MayaAccessibilityService.W;
                        if (str15 == null) {
                            str16 = "";
                        } else {
                            str16 = str15;
                        }
                        obj = c5766lQ3.O;
                        if (obj == null) {
                            interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                            if (interfaceC9665zz0H2 instanceof C9129xz0) {
                                C0794Hq c0794Hq5 = ((C9129xz0) interfaceC9665zz0H2).a;
                                c9222yJ2.R = null;
                                c9222yJ2.S = null;
                                c9222yJ2.T = null;
                                c9222yJ2.U = null;
                                c9222yJ2.V = null;
                                c9222yJ2.W = null;
                                c9222yJ2.e0 = 5;
                                objQ = aj5.q(mayaAccessibilityService3, c0794Hq5, str14, z9, j2, c9222yJ2);
                                if (objQ == xu) {
                                    return xu;
                                }
                                return objQ;
                            }
                            i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                            windows = mayaAccessibilityService3.getWindows();
                            if (windows.isEmpty()) {
                                z17 = false;
                            } else {
                                it4 = windows.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        z17 = false;
                                    } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                        z17 = true;
                                    }
                                }
                            }
                            nu3 = Boolean.valueOf(z17);
                            obj2 = Boolean.FALSE;
                            if (nu3 instanceof NU1) {
                                nu3 = obj2;
                            }
                            zBooleanValue = ((Boolean) nu3).booleanValue();
                            File file13 = AbstractC3806e6.a;
                            long jCurrentTimeMillis12 = System.currentTimeMillis() - j2;
                            if (i4 == 1) {
                                str25 = "OLD_ANDROID";
                            } else if (i4 == 2) {
                                str25 = "NOT_GRANTED";
                            } else {
                                if (i4 != 3) {
                                    throw null;
                                }
                                str25 = "NO_KEYBOARD";
                            }
                            String lowerCase13 = str25.toLowerCase(Locale.ROOT);
                            StringBuilder sbL3 = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis12, str3, str10);
                            sbL3.append(" ime=");
                            sbL3.append(lowerCase13);
                            sbL3.append(" kb=");
                            sbL3.append(zBooleanValue);
                            sbL3.append(str39);
                            sbL3.append(str16);
                            AbstractC3806e6.c(sbL3.toString());
                            if (AbstractC2894ag3.b(str10, str4)) {
                                str26 = ", aur ek akela search button bhi nahi tha";
                            } else {
                                str26 = "";
                            }
                            strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                            if (zBooleanValue) {
                                iC = AbstractC0094Ax.C(i4);
                                if (iC != 0) {
                                    if (i4 == 1) {
                                        str28 = "Android 12 ya purana hai, jo ";
                                    } else {
                                        str28 = "Android ";
                                    }
                                    strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                                } else {
                                    if (i4 == 1) {
                                        str28 = "Android 12 ya purana hai, jo ";
                                    } else {
                                        str28 = "Android ";
                                    }
                                    strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                                }
                                strG = AbstractC3708dj.j(strE, strE2);
                                i5 = 3;
                            } else {
                                i5 = 3;
                                strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                            }
                            if (zBooleanValue) {
                                str27 = "not_found";
                            } else {
                                str27 = "not_found";
                            }
                            jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                            if (!AbstractC8011tn2.o(str27)) {
                                jSONObjectR3.put(str7, str27);
                            }
                            return jSONObjectR3;
                        }
                        str17 = str7;
                        xu2 = xu;
                        str18 = str8;
                        str19 = str9;
                        List list8 = C5037ih0.a;
                        hintText = ((AccessibilityNodeInfo) obj).getHintText();
                        if (hintText != null) {
                            string3 = hintText.toString();
                            break;
                        } else {
                            string3 = null;
                        }
                        nu1 = string3;
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        String str411 = (String) nu1;
                        labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                        if (labeledBy == null) {
                            string2 = null;
                        } else {
                            string2 = null;
                        }
                        nu2 = string2;
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        String str412 = (String) nu2;
                        viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                        z12 = z9;
                        if (viewIdResourceName != null) {
                            strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                        } else {
                            strJ0 = null;
                        }
                        contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                        if (contentDescription != null) {
                            string = contentDescription.toString();
                        } else {
                            string = null;
                        }
                        enumC4770hh0C = C5037ih0.c(str411, str412, strJ0, string);
                        if (enumC4770hh0C != null) {
                            File file14 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                            jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObjectR2.put(str17, "blocked_by_policy");
                            }
                            return jSONObjectR2;
                        }
                        zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                        S72 s72D3 = S72.g.d(aj5.a);
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str10;
                        c9222yJ2.V = c5766lQ3;
                        c9222yJ2.W = str16;
                        c9222yJ2.Y = z8;
                        c9222yJ2.Z = z12;
                        str20 = str16;
                        z13 = z8;
                        j5 = j2;
                        c9222yJ2.b0 = j5;
                        c9222yJ2.a0 = zIsPassword;
                        c9222yJ2.e0 = 6;
                        objQ = AbstractC7301r83.d(s72D3.f, c9222yJ2);
                        xu3 = xu2;
                        if (objQ == xu3) {
                            return xu3;
                        }
                        str21 = str19;
                        j6 = j5;
                        str22 = str17;
                        z14 = z13;
                        str23 = str20;
                        c5766lQ7 = c5766lQ3;
                        z15 = zIsPassword;
                        str24 = str10;
                        z16 = z12;
                        c4205fb1 = (C4205fb1) objQ;
                        aj5.getClass();
                        str29 = str18;
                        enumC6799pG2 = EnumC6799pG2.P;
                        if (z14) {
                            z18 = c4205fb1.d0;
                            EnumC6799pG2 enumC6799pG9 = EnumC6799pG2.O;
                            if (z18) {
                                str30 = str39;
                            } else {
                                str30 = str39;
                                listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                                if (!listE0.isEmpty()) {
                                    it5 = listE0.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            str31 = (String) it5.next();
                                            if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                            }
                                            it5 = it5;
                                        }
                                    }
                                }
                            }
                            enumC6799pG3 = enumC6799pG9;
                            if (enumC6799pG3 == enumC6799pG2) {
                                AccessibilityNodeInfo accessibilityNodeInfo11 = (AccessibilityNodeInfo) c5766lQ7.O;
                                c9222yJ2.R = aj5;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService3;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG3;
                                c9222yJ2.Y = z16;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 8;
                                objQ = mayaAccessibilityService3.R(accessibilityNodeInfo11, str14, c9222yJ2);
                                if (objQ == xu3) {
                                    return xu3;
                                }
                                z19 = z16;
                                mayaAccessibilityService5 = mayaAccessibilityService3;
                                AJ2 aj112 = aj5;
                                enumC6799pG4 = enumC6799pG3;
                                aj7 = aj112;
                                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                                mayaAccessibilityService7 = mayaAccessibilityService5;
                                if (zBooleanValue2) {
                                    c9222yJ2.R = aj7;
                                    c9222yJ2.S = str14;
                                    c9222yJ2.T = mayaAccessibilityService7;
                                    c9222yJ2.U = str24;
                                    c9222yJ2.V = c5766lQ7;
                                    c9222yJ2.W = str23;
                                    c9222yJ2.X = enumC6799pG4;
                                    c9222yJ2.Y = z19;
                                    c9222yJ2.b0 = j6;
                                    c9222yJ2.Z = z15;
                                    c9222yJ2.e0 = 9;
                                    mayaAccessibilityService9 = mayaAccessibilityService7;
                                    if (R03.b(400L, c9222yJ2) == xu3) {
                                        return xu3;
                                    }
                                    aj9 = aj7;
                                    z23 = z15;
                                    z24 = z19;
                                    str34 = str24;
                                    mayaAccessibilityService10 = mayaAccessibilityService9;
                                    c5766lQ8 = c5766lQ7;
                                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                    mayaAccessibilityService8 = mayaAccessibilityService10;
                                    str33 = str34;
                                    enumC6799pG6 = enumC6799pG4;
                                    c5766lQ7 = c5766lQ8;
                                    aj8 = aj9;
                                    z22 = zI;
                                    z19 = z24;
                                    z15 = z23;
                                } else {
                                    MayaAccessibilityService mayaAccessibilityService1110 = mayaAccessibilityService7;
                                    zI = zBooleanValue2;
                                    mayaAccessibilityService8 = mayaAccessibilityService1110;
                                    enumC6799pG6 = enumC6799pG4;
                                    aj8 = aj7;
                                    str33 = str24;
                                    z22 = false;
                                }
                                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                                if (text2 != null) {
                                    length = text2.length();
                                } else {
                                    length = 0;
                                }
                                nu4 = new Integer(length);
                                MayaAccessibilityService mayaAccessibilityService1111 = mayaAccessibilityService8;
                                num = new Integer(-1);
                                if (nu4 instanceof NU1) {
                                    nu4 = num;
                                }
                                iIntValue = ((Number) nu4).intValue();
                                File file15 = AbstractC3806e6.a;
                                int length10 = str14.length();
                                if (iIntValue <= 0) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                str35 = str14;
                                String lowerCase14 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                                long jCurrentTimeMillis13 = System.currentTimeMillis() - j6;
                                AJ2 aj113 = aj8;
                                C9222yJ2 c9222yJ11 = c9222yJ2;
                                StringBuilder sbD9 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                                AbstractC0094Ax.x(sbD9, length10, " got_len=", iIntValue, " empty=");
                                sbD9.append(z25);
                                sbD9.append(" pwd=");
                                sbD9.append(z15);
                                sbD9.append(" mode=");
                                AbstractC0707Gu0.p(sbD9, lowerCase14, str3, str33, " wait_ms=");
                                sbD9.append(jCurrentTimeMillis13);
                                sbD9.append(str30);
                                sbD9.append(str23);
                                AbstractC3806e6.c(sbD9.toString());
                                if (!zI) {
                                }
                                if (zI) {
                                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                                }
                                str36 = str29;
                                str37 = str21;
                                if (!z15) {
                                }
                                str38 = str22;
                                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                                if (!AbstractC8011tn2.o("unverified")) {
                                    jSONObjectR4.put(str38, "unverified");
                                }
                                return jSONObjectR4;
                            }
                            AccessibilityNodeInfo accessibilityNodeInfo12 = (AccessibilityNodeInfo) c5766lQ7.O;
                            lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                            if (lowerCase.equals("slow")) {
                                enumC7067qG2 = EnumC7067qG2.O;
                            } else if (lowerCase.equals("fast")) {
                                enumC7067qG2 = EnumC7067qG2.Q;
                            } else {
                                enumC7067qG2 = EnumC7067qG2.P;
                            }
                            c9222yJ2.R = aj5;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService3;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG3;
                            c9222yJ2.Y = z16;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 7;
                            objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo12, str14, enumC7067qG2, c9222yJ2);
                            if (objQ == xu3) {
                                return xu3;
                            }
                            enumC6799pG5 = enumC6799pG3;
                            z20 = z15;
                            aj7 = aj5;
                            mayaAccessibilityService6 = mayaAccessibilityService3;
                            str32 = str23;
                            z21 = z16;
                            zBooleanValue2 = ((Boolean) objQ).booleanValue();
                            str23 = str32;
                            mayaAccessibilityService7 = mayaAccessibilityService6;
                            enumC6799pG4 = enumC6799pG5;
                            z19 = z21;
                            z15 = z20;
                            if (zBooleanValue2) {
                                c9222yJ2.R = aj7;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService7;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG4;
                                c9222yJ2.Y = z19;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 9;
                                mayaAccessibilityService9 = mayaAccessibilityService7;
                                if (R03.b(400L, c9222yJ2) == xu3) {
                                    return xu3;
                                }
                                aj9 = aj7;
                                z23 = z15;
                                z24 = z19;
                                str34 = str24;
                                mayaAccessibilityService10 = mayaAccessibilityService9;
                                c5766lQ8 = c5766lQ7;
                                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                mayaAccessibilityService8 = mayaAccessibilityService10;
                                str33 = str34;
                                enumC6799pG6 = enumC6799pG4;
                                c5766lQ7 = c5766lQ8;
                                aj8 = aj9;
                                z22 = zI;
                                z19 = z24;
                                z15 = z23;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService1112 = mayaAccessibilityService7;
                                zI = zBooleanValue2;
                                mayaAccessibilityService8 = mayaAccessibilityService1112;
                                enumC6799pG6 = enumC6799pG4;
                                aj8 = aj7;
                                str33 = str24;
                                z22 = false;
                            }
                            ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                            text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                            if (text2 != null) {
                                length = text2.length();
                            } else {
                                length = 0;
                            }
                            nu4 = new Integer(length);
                            MayaAccessibilityService mayaAccessibilityService1113 = mayaAccessibilityService8;
                            num = new Integer(-1);
                            if (nu4 instanceof NU1) {
                                nu4 = num;
                            }
                            iIntValue = ((Number) nu4).intValue();
                            File file16 = AbstractC3806e6.a;
                            int length11 = str14.length();
                            if (iIntValue <= 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            str35 = str14;
                            String lowerCase15 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                            long jCurrentTimeMillis14 = System.currentTimeMillis() - j6;
                            AJ2 aj114 = aj8;
                            C9222yJ2 c9222yJ12 = c9222yJ2;
                            StringBuilder sbD10 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                            AbstractC0094Ax.x(sbD10, length11, " got_len=", iIntValue, " empty=");
                            sbD10.append(z25);
                            sbD10.append(" pwd=");
                            sbD10.append(z15);
                            sbD10.append(" mode=");
                            AbstractC0707Gu0.p(sbD10, lowerCase15, str3, str33, " wait_ms=");
                            sbD10.append(jCurrentTimeMillis14);
                            sbD10.append(str30);
                            sbD10.append(str23);
                            AbstractC3806e6.c(sbD10.toString());
                            if (!zI) {
                            }
                            if (zI) {
                                return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                            }
                            str36 = str29;
                            str37 = str21;
                            if (!z15) {
                            }
                            str38 = str22;
                            jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                            if (!AbstractC8011tn2.o("unverified")) {
                                jSONObjectR4.put(str38, "unverified");
                            }
                            return jSONObjectR4;
                        }
                        str30 = str39;
                        enumC6799pG3 = enumC6799pG2;
                        if (enumC6799pG3 == enumC6799pG2) {
                            AccessibilityNodeInfo accessibilityNodeInfo13 = (AccessibilityNodeInfo) c5766lQ7.O;
                            c9222yJ2.R = aj5;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService3;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG3;
                            c9222yJ2.Y = z16;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 8;
                            objQ = mayaAccessibilityService3.R(accessibilityNodeInfo13, str14, c9222yJ2);
                            if (objQ == xu3) {
                                return xu3;
                            }
                            z19 = z16;
                            mayaAccessibilityService5 = mayaAccessibilityService3;
                            AJ2 aj115 = aj5;
                            enumC6799pG4 = enumC6799pG3;
                            aj7 = aj115;
                            zBooleanValue2 = ((Boolean) objQ).booleanValue();
                            mayaAccessibilityService7 = mayaAccessibilityService5;
                            if (zBooleanValue2) {
                                c9222yJ2.R = aj7;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService7;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG4;
                                c9222yJ2.Y = z19;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 9;
                                mayaAccessibilityService9 = mayaAccessibilityService7;
                                if (R03.b(400L, c9222yJ2) == xu3) {
                                    return xu3;
                                }
                                aj9 = aj7;
                                z23 = z15;
                                z24 = z19;
                                str34 = str24;
                                mayaAccessibilityService10 = mayaAccessibilityService9;
                                c5766lQ8 = c5766lQ7;
                                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                mayaAccessibilityService8 = mayaAccessibilityService10;
                                str33 = str34;
                                enumC6799pG6 = enumC6799pG4;
                                c5766lQ7 = c5766lQ8;
                                aj8 = aj9;
                                z22 = zI;
                                z19 = z24;
                                z15 = z23;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService1114 = mayaAccessibilityService7;
                                zI = zBooleanValue2;
                                mayaAccessibilityService8 = mayaAccessibilityService1114;
                                enumC6799pG6 = enumC6799pG4;
                                aj8 = aj7;
                                str33 = str24;
                                z22 = false;
                            }
                            ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                            text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                            if (text2 != null) {
                                length = text2.length();
                            } else {
                                length = 0;
                            }
                            nu4 = new Integer(length);
                            MayaAccessibilityService mayaAccessibilityService1115 = mayaAccessibilityService8;
                            num = new Integer(-1);
                            if (nu4 instanceof NU1) {
                                nu4 = num;
                            }
                            iIntValue = ((Number) nu4).intValue();
                            File file17 = AbstractC3806e6.a;
                            int length12 = str14.length();
                            if (iIntValue <= 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            str35 = str14;
                            String lowerCase16 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                            long jCurrentTimeMillis15 = System.currentTimeMillis() - j6;
                            AJ2 aj116 = aj8;
                            C9222yJ2 c9222yJ13 = c9222yJ2;
                            StringBuilder sbD11 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                            AbstractC0094Ax.x(sbD11, length12, " got_len=", iIntValue, " empty=");
                            sbD11.append(z25);
                            sbD11.append(" pwd=");
                            sbD11.append(z15);
                            sbD11.append(" mode=");
                            AbstractC0707Gu0.p(sbD11, lowerCase16, str3, str33, " wait_ms=");
                            sbD11.append(jCurrentTimeMillis15);
                            sbD11.append(str30);
                            sbD11.append(str23);
                            AbstractC3806e6.c(sbD11.toString());
                            if (!zI) {
                            }
                            if (zI) {
                                return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                            }
                            str36 = str29;
                            str37 = str21;
                            if (!z15) {
                            }
                            str38 = str22;
                            jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                            if (!AbstractC8011tn2.o("unverified")) {
                                jSONObjectR4.put(str38, "unverified");
                            }
                            return jSONObjectR4;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo14 = (AccessibilityNodeInfo) c5766lQ7.O;
                        lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                        if (lowerCase.equals("slow")) {
                            enumC7067qG2 = EnumC7067qG2.O;
                        } else if (lowerCase.equals("fast")) {
                            enumC7067qG2 = EnumC7067qG2.Q;
                        } else {
                            enumC7067qG2 = EnumC7067qG2.P;
                        }
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 7;
                        objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo14, str14, enumC7067qG2, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        enumC6799pG5 = enumC6799pG3;
                        z20 = z15;
                        aj7 = aj5;
                        mayaAccessibilityService6 = mayaAccessibilityService3;
                        str32 = str23;
                        z21 = z16;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        str23 = str32;
                        mayaAccessibilityService7 = mayaAccessibilityService6;
                        enumC6799pG4 = enumC6799pG5;
                        z19 = z21;
                        z15 = z20;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService1116 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService1116;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService1117 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file18 = AbstractC3806e6.a;
                        int length13 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase17 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis16 = System.currentTimeMillis() - j6;
                        AJ2 aj117 = aj8;
                        C9222yJ2 c9222yJ14 = c9222yJ2;
                        StringBuilder sbD12 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD12, length13, " got_len=", iIntValue, " empty=");
                        sbD12.append(z25);
                        sbD12.append(" pwd=");
                        sbD12.append(z15);
                        sbD12.append(" mode=");
                        AbstractC0707Gu0.p(sbD12, lowerCase17, str3, str33, " wait_ms=");
                        sbD12.append(jCurrentTimeMillis16);
                        sbD12.append(str30);
                        sbD12.append(str23);
                        AbstractC3806e6.c(sbD12.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    z9 = z10;
                    j2 = j;
                } else {
                    str7 = "_reason";
                    str8 = "success";
                    str9 = "message";
                    z9 = z7;
                    j2 = j;
                    str10 = str6;
                }
                aj5 = aj4;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str14 = str5;
                if (c5766lQ3.O == null) {
                    c5766lQ3.O = mayaAccessibilityService3.r();
                }
                MayaAccessibilityService mayaAccessibilityService1118 = MayaAccessibilityService.V;
                str15 = MayaAccessibilityService.W;
                if (str15 == null) {
                    str16 = "";
                } else {
                    str16 = str15;
                }
                obj = c5766lQ3.O;
                if (obj == null) {
                    interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                    if (interfaceC9665zz0H2 instanceof C9129xz0) {
                        C0794Hq c0794Hq6 = ((C9129xz0) interfaceC9665zz0H2).a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 5;
                        objQ = aj5.q(mayaAccessibilityService3, c0794Hq6, str14, z9, j2, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                    windows = mayaAccessibilityService3.getWindows();
                    if (windows.isEmpty()) {
                        z17 = false;
                    } else {
                        it4 = windows.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z17 = false;
                            } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                z17 = true;
                            }
                        }
                    }
                    nu3 = Boolean.valueOf(z17);
                    obj2 = Boolean.FALSE;
                    if (nu3 instanceof NU1) {
                        nu3 = obj2;
                    }
                    zBooleanValue = ((Boolean) nu3).booleanValue();
                    File file19 = AbstractC3806e6.a;
                    long jCurrentTimeMillis17 = System.currentTimeMillis() - j2;
                    if (i4 == 1) {
                        str25 = "OLD_ANDROID";
                    } else if (i4 == 2) {
                        str25 = "NOT_GRANTED";
                    } else {
                        if (i4 != 3) {
                            throw null;
                        }
                        str25 = "NO_KEYBOARD";
                    }
                    String lowerCase18 = str25.toLowerCase(Locale.ROOT);
                    StringBuilder sbL4 = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis17, str3, str10);
                    sbL4.append(" ime=");
                    sbL4.append(lowerCase18);
                    sbL4.append(" kb=");
                    sbL4.append(zBooleanValue);
                    sbL4.append(str39);
                    sbL4.append(str16);
                    AbstractC3806e6.c(sbL4.toString());
                    if (AbstractC2894ag3.b(str10, str4)) {
                        str26 = ", aur ek akela search button bhi nahi tha";
                    } else {
                        str26 = "";
                    }
                    strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                    if (zBooleanValue) {
                        iC = AbstractC0094Ax.C(i4);
                        if (iC != 0) {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        } else {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        }
                        strG = AbstractC3708dj.j(strE, strE2);
                        i5 = 3;
                    } else {
                        i5 = 3;
                        strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                    }
                    if (zBooleanValue) {
                        str27 = "not_found";
                    } else {
                        str27 = "not_found";
                    }
                    jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                    if (!AbstractC8011tn2.o(str27)) {
                        jSONObjectR3.put(str7, str27);
                    }
                    return jSONObjectR3;
                }
                str17 = str7;
                xu2 = xu;
                str18 = str8;
                str19 = str9;
                List list9 = C5037ih0.a;
                hintText = ((AccessibilityNodeInfo) obj).getHintText();
                if (hintText != null) {
                    string3 = hintText.toString();
                    break;
                } else {
                    string3 = null;
                }
                nu1 = string3;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str413 = (String) nu1;
                labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                if (labeledBy == null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                nu2 = string2;
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                String str414 = (String) nu2;
                viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                z12 = z9;
                if (viewIdResourceName != null) {
                    strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                } else {
                    strJ0 = null;
                }
                contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                if (contentDescription != null) {
                    string = contentDescription.toString();
                } else {
                    string = null;
                }
                enumC4770hh0C = C5037ih0.c(str413, str414, strJ0, string);
                if (enumC4770hh0C != null) {
                    File file110 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                    jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR2.put(str17, "blocked_by_policy");
                    }
                    return jSONObjectR2;
                }
                zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                S72 s72D4 = S72.g.d(aj5.a);
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str10;
                c9222yJ2.V = c5766lQ3;
                c9222yJ2.W = str16;
                c9222yJ2.Y = z8;
                c9222yJ2.Z = z12;
                str20 = str16;
                z13 = z8;
                j5 = j2;
                c9222yJ2.b0 = j5;
                c9222yJ2.a0 = zIsPassword;
                c9222yJ2.e0 = 6;
                objQ = AbstractC7301r83.d(s72D4.f, c9222yJ2);
                xu3 = xu2;
                if (objQ == xu3) {
                    return xu3;
                }
                str21 = str19;
                j6 = j5;
                str22 = str17;
                z14 = z13;
                str23 = str20;
                c5766lQ7 = c5766lQ3;
                z15 = zIsPassword;
                str24 = str10;
                z16 = z12;
                c4205fb1 = (C4205fb1) objQ;
                aj5.getClass();
                str29 = str18;
                enumC6799pG2 = EnumC6799pG2.P;
                if (z14) {
                    z18 = c4205fb1.d0;
                    EnumC6799pG2 enumC6799pG10 = EnumC6799pG2.O;
                    if (z18) {
                        str30 = str39;
                    } else {
                        str30 = str39;
                        listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                        if (!listE0.isEmpty()) {
                            it5 = listE0.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    str31 = (String) it5.next();
                                    if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                    }
                                    it5 = it5;
                                }
                            }
                        }
                    }
                    enumC6799pG3 = enumC6799pG10;
                    if (enumC6799pG3 == enumC6799pG2) {
                        AccessibilityNodeInfo accessibilityNodeInfo15 = (AccessibilityNodeInfo) c5766lQ7.O;
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 8;
                        objQ = mayaAccessibilityService3.R(accessibilityNodeInfo15, str14, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        z19 = z16;
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        AJ2 aj118 = aj5;
                        enumC6799pG4 = enumC6799pG3;
                        aj7 = aj118;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        mayaAccessibilityService7 = mayaAccessibilityService5;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService1119 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService1119;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService11110 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file111 = AbstractC3806e6.a;
                        int length14 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase19 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis18 = System.currentTimeMillis() - j6;
                        AJ2 aj119 = aj8;
                        C9222yJ2 c9222yJ15 = c9222yJ2;
                        StringBuilder sbD13 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD13, length14, " got_len=", iIntValue, " empty=");
                        sbD13.append(z25);
                        sbD13.append(" pwd=");
                        sbD13.append(z15);
                        sbD13.append(" mode=");
                        AbstractC0707Gu0.p(sbD13, lowerCase19, str3, str33, " wait_ms=");
                        sbD13.append(jCurrentTimeMillis18);
                        sbD13.append(str30);
                        sbD13.append(str23);
                        AbstractC3806e6.c(sbD13.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo16 = (AccessibilityNodeInfo) c5766lQ7.O;
                    lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                    if (lowerCase.equals("slow")) {
                        enumC7067qG2 = EnumC7067qG2.O;
                    } else if (lowerCase.equals("fast")) {
                        enumC7067qG2 = EnumC7067qG2.Q;
                    } else {
                        enumC7067qG2 = EnumC7067qG2.P;
                    }
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 7;
                    objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo16, str14, enumC7067qG2, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    enumC6799pG5 = enumC6799pG3;
                    z20 = z15;
                    aj7 = aj5;
                    mayaAccessibilityService6 = mayaAccessibilityService3;
                    str32 = str23;
                    z21 = z16;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    str23 = str32;
                    mayaAccessibilityService7 = mayaAccessibilityService6;
                    enumC6799pG4 = enumC6799pG5;
                    z19 = z21;
                    z15 = z20;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService11111 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService11111;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService11112 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file112 = AbstractC3806e6.a;
                    int length15 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase110 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis19 = System.currentTimeMillis() - j6;
                    AJ2 aj1110 = aj8;
                    C9222yJ2 c9222yJ16 = c9222yJ2;
                    StringBuilder sbD14 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD14, length15, " got_len=", iIntValue, " empty=");
                    sbD14.append(z25);
                    sbD14.append(" pwd=");
                    sbD14.append(z15);
                    sbD14.append(" mode=");
                    AbstractC0707Gu0.p(sbD14, lowerCase110, str3, str33, " wait_ms=");
                    sbD14.append(jCurrentTimeMillis19);
                    sbD14.append(str30);
                    sbD14.append(str23);
                    AbstractC3806e6.c(sbD14.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                str30 = str39;
                enumC6799pG3 = enumC6799pG2;
                if (enumC6799pG3 == enumC6799pG2) {
                    AccessibilityNodeInfo accessibilityNodeInfo17 = (AccessibilityNodeInfo) c5766lQ7.O;
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 8;
                    objQ = mayaAccessibilityService3.R(accessibilityNodeInfo17, str14, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    z19 = z16;
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    AJ2 aj1111 = aj5;
                    enumC6799pG4 = enumC6799pG3;
                    aj7 = aj1111;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    mayaAccessibilityService7 = mayaAccessibilityService5;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService11113 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService11113;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService11114 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file113 = AbstractC3806e6.a;
                    int length16 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase111 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis110 = System.currentTimeMillis() - j6;
                    AJ2 aj1112 = aj8;
                    C9222yJ2 c9222yJ17 = c9222yJ2;
                    StringBuilder sbD15 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD15, length16, " got_len=", iIntValue, " empty=");
                    sbD15.append(z25);
                    sbD15.append(" pwd=");
                    sbD15.append(z15);
                    sbD15.append(" mode=");
                    AbstractC0707Gu0.p(sbD15, lowerCase111, str3, str33, " wait_ms=");
                    sbD15.append(jCurrentTimeMillis110);
                    sbD15.append(str30);
                    sbD15.append(str23);
                    AbstractC3806e6.c(sbD15.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                AccessibilityNodeInfo accessibilityNodeInfo18 = (AccessibilityNodeInfo) c5766lQ7.O;
                lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                if (lowerCase.equals("slow")) {
                    enumC7067qG2 = EnumC7067qG2.O;
                } else if (lowerCase.equals("fast")) {
                    enumC7067qG2 = EnumC7067qG2.Q;
                } else {
                    enumC7067qG2 = EnumC7067qG2.P;
                }
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str24;
                c9222yJ2.V = c5766lQ7;
                c9222yJ2.W = str23;
                c9222yJ2.X = enumC6799pG3;
                c9222yJ2.Y = z16;
                c9222yJ2.b0 = j6;
                c9222yJ2.Z = z15;
                c9222yJ2.e0 = 7;
                objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo18, str14, enumC7067qG2, c9222yJ2);
                if (objQ == xu3) {
                    return xu3;
                }
                enumC6799pG5 = enumC6799pG3;
                z20 = z15;
                aj7 = aj5;
                mayaAccessibilityService6 = mayaAccessibilityService3;
                str32 = str23;
                z21 = z16;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                str23 = str32;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                enumC6799pG4 = enumC6799pG5;
                z19 = z21;
                z15 = z20;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService11115 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService11115;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService11116 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file114 = AbstractC3806e6.a;
                int length17 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase112 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis111 = System.currentTimeMillis() - j6;
                AJ2 aj1113 = aj8;
                C9222yJ2 c9222yJ18 = c9222yJ2;
                StringBuilder sbD16 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD16, length17, " got_len=", iIntValue, " empty=");
                sbD16.append(z25);
                sbD16.append(" pwd=");
                sbD16.append(z15);
                sbD16.append(" mode=");
                AbstractC0707Gu0.p(sbD16, lowerCase112, str3, str33, " wait_ms=");
                sbD16.append(jCurrentTimeMillis111);
                sbD16.append(str30);
                sbD16.append(str23);
                AbstractC3806e6.c(sbD16.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 2:
                long j7 = c9222yJ2.b0;
                boolean z28 = c9222yJ2.Z;
                boolean z29 = c9222yJ2.Y;
                c5766lQ2 = (C5766lQ1) c9222yJ2.W;
                C5766lQ1 c5766lQ9 = c9222yJ2.V;
                String str50 = c9222yJ2.U;
                j = j7;
                MayaAccessibilityService mayaAccessibilityService20 = c9222yJ2.T;
                String str51 = c9222yJ2.S;
                AJ2 aj21 = c9222yJ2.R;
                Gg3.i(objQ);
                str3 = " search=";
                str4 = "no_unique_control";
                xu = xu4;
                str5 = str51;
                c5766lQ3 = c5766lQ9;
                i = 10;
                mayaAccessibilityService2 = mayaAccessibilityService20;
                aj4 = aj21;
                z7 = z28;
                z8 = z29;
                str6 = str50;
                c5766lQ2.O = objQ;
                if (c5766lQ3.O == null) {
                    interfaceC9665zz0H = mayaAccessibilityService2.s().h();
                    if (interfaceC9665zz0H instanceof C9129xz0) {
                        c9129xz0 = (C9129xz0) interfaceC9665zz0H;
                    } else {
                        c9129xz0 = null;
                    }
                    if (c9129xz0 != null) {
                        C0794Hq c0794Hq7 = c9129xz0.a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 3;
                        objQ = aj4.q(mayaAccessibilityService2, c0794Hq7, str5, z7, j, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    z10 = z7;
                    ArrayList arrayListB3 = mayaAccessibilityService2.b();
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayListB3, i));
                    it = arrayListB3.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C8208uY0 c8208uY3 = (C8208uY0) next;
                        arrayList.add(new C8208uY0(c8208uY3.a, C2493Xz.a(c8208uY3.b, i2)));
                        it = it;
                        i2 = i3;
                    }
                    List list10 = AbstractC4057f22.a;
                    arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C8208uY0) it2.next()).b);
                    }
                    Set set3 = GH0.a;
                    ArrayList arrayList5 = new ArrayList();
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object next4 = it3.next();
                        Iterator it10 = it3;
                        c2493Xz = (C2493Xz) next4;
                        List list11 = AbstractC4057f22.a;
                        String str415 = str40;
                        if (c2493Xz.g) {
                            str12 = str42;
                            str13 = str41;
                        } else {
                            str12 = str42;
                            str13 = str41;
                        }
                        it3 = it10;
                        str40 = str415;
                        str42 = str12;
                        str41 = str13;
                    }
                    str7 = str40;
                    str8 = str42;
                    str9 = str41;
                    c2493XzB = GH0.b(arrayList5);
                    if (c2493XzB != null) {
                        accessibilityNodeInfo = null;
                    } else {
                        accessibilityNodeInfo = null;
                    }
                    if (c2493XzB == null) {
                        str10 = str4;
                    } else if (accessibilityNodeInfo == null) {
                        str10 = "control_gone";
                    } else if (mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                        str10 = "tapped";
                    } else {
                        str10 = "tap_refused";
                    }
                    if (str10.equals("tapped")) {
                        C2413Xf c2413Xf5 = new C2413Xf(mayaAccessibilityService2, 8);
                        c9222yJ2.R = aj4;
                        c9222yJ2.S = str5;
                        c9222yJ2.T = mayaAccessibilityService2;
                        c9222yJ2.U = str10;
                        c9222yJ2.V = c5766lQ3;
                        c9222yJ2.W = c5766lQ3;
                        c9222yJ2.Y = z8;
                        c9222yJ2.Z = z10;
                        j3 = j;
                        c9222yJ2.b0 = j3;
                        c9222yJ2.e0 = 4;
                        mayaAccessibilityService4 = mayaAccessibilityService2;
                        str5 = str5;
                        aj6 = aj4;
                        c5766lQ4 = c5766lQ3;
                        objB1 = mayaAccessibilityService2.b0(2000L, 200L, c2413Xf5, c9222yJ2);
                        if (objB1 == xu) {
                            return xu;
                        }
                        c5766lQ5 = c5766lQ4;
                        j4 = j3;
                        str11 = str10;
                        z11 = z10;
                        objQ = objB1;
                        c5766lQ6 = c5766lQ5;
                        c5766lQ6.O = objQ;
                        z9 = z11;
                        str10 = str11;
                        c5766lQ3 = c5766lQ5;
                        aj5 = aj6;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        j2 = j4;
                        str14 = str5;
                        if (c5766lQ3.O == null) {
                            c5766lQ3.O = mayaAccessibilityService3.r();
                        }
                        MayaAccessibilityService mayaAccessibilityService11117 = MayaAccessibilityService.V;
                        str15 = MayaAccessibilityService.W;
                        if (str15 == null) {
                            str16 = "";
                        } else {
                            str16 = str15;
                        }
                        obj = c5766lQ3.O;
                        if (obj == null) {
                            interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                            if (interfaceC9665zz0H2 instanceof C9129xz0) {
                                C0794Hq c0794Hq8 = ((C9129xz0) interfaceC9665zz0H2).a;
                                c9222yJ2.R = null;
                                c9222yJ2.S = null;
                                c9222yJ2.T = null;
                                c9222yJ2.U = null;
                                c9222yJ2.V = null;
                                c9222yJ2.W = null;
                                c9222yJ2.e0 = 5;
                                objQ = aj5.q(mayaAccessibilityService3, c0794Hq8, str14, z9, j2, c9222yJ2);
                                if (objQ == xu) {
                                    return xu;
                                }
                                return objQ;
                            }
                            i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                            windows = mayaAccessibilityService3.getWindows();
                            if (windows.isEmpty()) {
                                z17 = false;
                            } else {
                                it4 = windows.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        z17 = false;
                                    } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                        z17 = true;
                                    }
                                }
                            }
                            nu3 = Boolean.valueOf(z17);
                            obj2 = Boolean.FALSE;
                            if (nu3 instanceof NU1) {
                                nu3 = obj2;
                            }
                            zBooleanValue = ((Boolean) nu3).booleanValue();
                            File file115 = AbstractC3806e6.a;
                            long jCurrentTimeMillis112 = System.currentTimeMillis() - j2;
                            if (i4 == 1) {
                                str25 = "OLD_ANDROID";
                            } else if (i4 == 2) {
                                str25 = "NOT_GRANTED";
                            } else {
                                if (i4 != 3) {
                                    throw null;
                                }
                                str25 = "NO_KEYBOARD";
                            }
                            String lowerCase113 = str25.toLowerCase(Locale.ROOT);
                            StringBuilder sbL5 = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis112, str3, str10);
                            sbL5.append(" ime=");
                            sbL5.append(lowerCase113);
                            sbL5.append(" kb=");
                            sbL5.append(zBooleanValue);
                            sbL5.append(str39);
                            sbL5.append(str16);
                            AbstractC3806e6.c(sbL5.toString());
                            if (AbstractC2894ag3.b(str10, str4)) {
                                str26 = ", aur ek akela search button bhi nahi tha";
                            } else {
                                str26 = "";
                            }
                            strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                            if (zBooleanValue) {
                                iC = AbstractC0094Ax.C(i4);
                                if (iC != 0) {
                                    if (i4 == 1) {
                                        str28 = "Android 12 ya purana hai, jo ";
                                    } else {
                                        str28 = "Android ";
                                    }
                                    strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                                } else {
                                    if (i4 == 1) {
                                        str28 = "Android 12 ya purana hai, jo ";
                                    } else {
                                        str28 = "Android ";
                                    }
                                    strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                                }
                                strG = AbstractC3708dj.j(strE, strE2);
                                i5 = 3;
                            } else {
                                i5 = 3;
                                strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                            }
                            if (zBooleanValue) {
                                str27 = "not_found";
                            } else {
                                str27 = "not_found";
                            }
                            jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                            if (!AbstractC8011tn2.o(str27)) {
                                jSONObjectR3.put(str7, str27);
                            }
                            return jSONObjectR3;
                        }
                        str17 = str7;
                        xu2 = xu;
                        str18 = str8;
                        str19 = str9;
                        List list12 = C5037ih0.a;
                        hintText = ((AccessibilityNodeInfo) obj).getHintText();
                        if (hintText != null) {
                            string3 = hintText.toString();
                            break;
                        } else {
                            string3 = null;
                        }
                        nu1 = string3;
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        String str416 = (String) nu1;
                        labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                        if (labeledBy == null) {
                            string2 = null;
                        } else {
                            string2 = null;
                        }
                        nu2 = string2;
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        String str417 = (String) nu2;
                        viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                        z12 = z9;
                        if (viewIdResourceName != null) {
                            strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                        } else {
                            strJ0 = null;
                        }
                        contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                        if (contentDescription != null) {
                            string = contentDescription.toString();
                        } else {
                            string = null;
                        }
                        enumC4770hh0C = C5037ih0.c(str416, str417, strJ0, string);
                        if (enumC4770hh0C != null) {
                            File file116 = AbstractC3806e6.a;
                            AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                            jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObjectR2.put(str17, "blocked_by_policy");
                            }
                            return jSONObjectR2;
                        }
                        zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                        S72 s72D5 = S72.g.d(aj5.a);
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str10;
                        c9222yJ2.V = c5766lQ3;
                        c9222yJ2.W = str16;
                        c9222yJ2.Y = z8;
                        c9222yJ2.Z = z12;
                        str20 = str16;
                        z13 = z8;
                        j5 = j2;
                        c9222yJ2.b0 = j5;
                        c9222yJ2.a0 = zIsPassword;
                        c9222yJ2.e0 = 6;
                        objQ = AbstractC7301r83.d(s72D5.f, c9222yJ2);
                        xu3 = xu2;
                        if (objQ == xu3) {
                            return xu3;
                        }
                        str21 = str19;
                        j6 = j5;
                        str22 = str17;
                        z14 = z13;
                        str23 = str20;
                        c5766lQ7 = c5766lQ3;
                        z15 = zIsPassword;
                        str24 = str10;
                        z16 = z12;
                        c4205fb1 = (C4205fb1) objQ;
                        aj5.getClass();
                        str29 = str18;
                        enumC6799pG2 = EnumC6799pG2.P;
                        if (z14) {
                            z18 = c4205fb1.d0;
                            EnumC6799pG2 enumC6799pG11 = EnumC6799pG2.O;
                            if (z18) {
                                str30 = str39;
                            } else {
                                str30 = str39;
                                listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                                if (!listE0.isEmpty()) {
                                    it5 = listE0.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            str31 = (String) it5.next();
                                            if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                            }
                                            it5 = it5;
                                        }
                                    }
                                }
                            }
                            enumC6799pG3 = enumC6799pG11;
                            if (enumC6799pG3 == enumC6799pG2) {
                                AccessibilityNodeInfo accessibilityNodeInfo19 = (AccessibilityNodeInfo) c5766lQ7.O;
                                c9222yJ2.R = aj5;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService3;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG3;
                                c9222yJ2.Y = z16;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 8;
                                objQ = mayaAccessibilityService3.R(accessibilityNodeInfo19, str14, c9222yJ2);
                                if (objQ == xu3) {
                                    return xu3;
                                }
                                z19 = z16;
                                mayaAccessibilityService5 = mayaAccessibilityService3;
                                AJ2 aj1114 = aj5;
                                enumC6799pG4 = enumC6799pG3;
                                aj7 = aj1114;
                                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                                mayaAccessibilityService7 = mayaAccessibilityService5;
                                if (zBooleanValue2) {
                                    c9222yJ2.R = aj7;
                                    c9222yJ2.S = str14;
                                    c9222yJ2.T = mayaAccessibilityService7;
                                    c9222yJ2.U = str24;
                                    c9222yJ2.V = c5766lQ7;
                                    c9222yJ2.W = str23;
                                    c9222yJ2.X = enumC6799pG4;
                                    c9222yJ2.Y = z19;
                                    c9222yJ2.b0 = j6;
                                    c9222yJ2.Z = z15;
                                    c9222yJ2.e0 = 9;
                                    mayaAccessibilityService9 = mayaAccessibilityService7;
                                    if (R03.b(400L, c9222yJ2) == xu3) {
                                        return xu3;
                                    }
                                    aj9 = aj7;
                                    z23 = z15;
                                    z24 = z19;
                                    str34 = str24;
                                    mayaAccessibilityService10 = mayaAccessibilityService9;
                                    c5766lQ8 = c5766lQ7;
                                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                    mayaAccessibilityService8 = mayaAccessibilityService10;
                                    str33 = str34;
                                    enumC6799pG6 = enumC6799pG4;
                                    c5766lQ7 = c5766lQ8;
                                    aj8 = aj9;
                                    z22 = zI;
                                    z19 = z24;
                                    z15 = z23;
                                } else {
                                    MayaAccessibilityService mayaAccessibilityService11118 = mayaAccessibilityService7;
                                    zI = zBooleanValue2;
                                    mayaAccessibilityService8 = mayaAccessibilityService11118;
                                    enumC6799pG6 = enumC6799pG4;
                                    aj8 = aj7;
                                    str33 = str24;
                                    z22 = false;
                                }
                                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                                if (text2 != null) {
                                    length = text2.length();
                                } else {
                                    length = 0;
                                }
                                nu4 = new Integer(length);
                                MayaAccessibilityService mayaAccessibilityService11119 = mayaAccessibilityService8;
                                num = new Integer(-1);
                                if (nu4 instanceof NU1) {
                                    nu4 = num;
                                }
                                iIntValue = ((Number) nu4).intValue();
                                File file117 = AbstractC3806e6.a;
                                int length18 = str14.length();
                                if (iIntValue <= 0) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                str35 = str14;
                                String lowerCase114 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                                long jCurrentTimeMillis113 = System.currentTimeMillis() - j6;
                                AJ2 aj1115 = aj8;
                                C9222yJ2 c9222yJ19 = c9222yJ2;
                                StringBuilder sbD17 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                                AbstractC0094Ax.x(sbD17, length18, " got_len=", iIntValue, " empty=");
                                sbD17.append(z25);
                                sbD17.append(" pwd=");
                                sbD17.append(z15);
                                sbD17.append(" mode=");
                                AbstractC0707Gu0.p(sbD17, lowerCase114, str3, str33, " wait_ms=");
                                sbD17.append(jCurrentTimeMillis113);
                                sbD17.append(str30);
                                sbD17.append(str23);
                                AbstractC3806e6.c(sbD17.toString());
                                if (!zI) {
                                }
                                if (zI) {
                                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                                }
                                str36 = str29;
                                str37 = str21;
                                if (!z15) {
                                }
                                str38 = str22;
                                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                                if (!AbstractC8011tn2.o("unverified")) {
                                    jSONObjectR4.put(str38, "unverified");
                                }
                                return jSONObjectR4;
                            }
                            AccessibilityNodeInfo accessibilityNodeInfo110 = (AccessibilityNodeInfo) c5766lQ7.O;
                            lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                            if (lowerCase.equals("slow")) {
                                enumC7067qG2 = EnumC7067qG2.O;
                            } else if (lowerCase.equals("fast")) {
                                enumC7067qG2 = EnumC7067qG2.Q;
                            } else {
                                enumC7067qG2 = EnumC7067qG2.P;
                            }
                            c9222yJ2.R = aj5;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService3;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG3;
                            c9222yJ2.Y = z16;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 7;
                            objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo110, str14, enumC7067qG2, c9222yJ2);
                            if (objQ == xu3) {
                                return xu3;
                            }
                            enumC6799pG5 = enumC6799pG3;
                            z20 = z15;
                            aj7 = aj5;
                            mayaAccessibilityService6 = mayaAccessibilityService3;
                            str32 = str23;
                            z21 = z16;
                            zBooleanValue2 = ((Boolean) objQ).booleanValue();
                            str23 = str32;
                            mayaAccessibilityService7 = mayaAccessibilityService6;
                            enumC6799pG4 = enumC6799pG5;
                            z19 = z21;
                            z15 = z20;
                            if (zBooleanValue2) {
                                c9222yJ2.R = aj7;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService7;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG4;
                                c9222yJ2.Y = z19;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 9;
                                mayaAccessibilityService9 = mayaAccessibilityService7;
                                if (R03.b(400L, c9222yJ2) == xu3) {
                                    return xu3;
                                }
                                aj9 = aj7;
                                z23 = z15;
                                z24 = z19;
                                str34 = str24;
                                mayaAccessibilityService10 = mayaAccessibilityService9;
                                c5766lQ8 = c5766lQ7;
                                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                mayaAccessibilityService8 = mayaAccessibilityService10;
                                str33 = str34;
                                enumC6799pG6 = enumC6799pG4;
                                c5766lQ7 = c5766lQ8;
                                aj8 = aj9;
                                z22 = zI;
                                z19 = z24;
                                z15 = z23;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService111110 = mayaAccessibilityService7;
                                zI = zBooleanValue2;
                                mayaAccessibilityService8 = mayaAccessibilityService111110;
                                enumC6799pG6 = enumC6799pG4;
                                aj8 = aj7;
                                str33 = str24;
                                z22 = false;
                            }
                            ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                            text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                            if (text2 != null) {
                                length = text2.length();
                            } else {
                                length = 0;
                            }
                            nu4 = new Integer(length);
                            MayaAccessibilityService mayaAccessibilityService111111 = mayaAccessibilityService8;
                            num = new Integer(-1);
                            if (nu4 instanceof NU1) {
                                nu4 = num;
                            }
                            iIntValue = ((Number) nu4).intValue();
                            File file118 = AbstractC3806e6.a;
                            int length19 = str14.length();
                            if (iIntValue <= 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            str35 = str14;
                            String lowerCase115 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                            long jCurrentTimeMillis114 = System.currentTimeMillis() - j6;
                            AJ2 aj1116 = aj8;
                            C9222yJ2 c9222yJ110 = c9222yJ2;
                            StringBuilder sbD18 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                            AbstractC0094Ax.x(sbD18, length19, " got_len=", iIntValue, " empty=");
                            sbD18.append(z25);
                            sbD18.append(" pwd=");
                            sbD18.append(z15);
                            sbD18.append(" mode=");
                            AbstractC0707Gu0.p(sbD18, lowerCase115, str3, str33, " wait_ms=");
                            sbD18.append(jCurrentTimeMillis114);
                            sbD18.append(str30);
                            sbD18.append(str23);
                            AbstractC3806e6.c(sbD18.toString());
                            if (!zI) {
                            }
                            if (zI) {
                                return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                            }
                            str36 = str29;
                            str37 = str21;
                            if (!z15) {
                            }
                            str38 = str22;
                            jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                            if (!AbstractC8011tn2.o("unverified")) {
                                jSONObjectR4.put(str38, "unverified");
                            }
                            return jSONObjectR4;
                        }
                        str30 = str39;
                        enumC6799pG3 = enumC6799pG2;
                        if (enumC6799pG3 == enumC6799pG2) {
                            AccessibilityNodeInfo accessibilityNodeInfo111 = (AccessibilityNodeInfo) c5766lQ7.O;
                            c9222yJ2.R = aj5;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService3;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG3;
                            c9222yJ2.Y = z16;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 8;
                            objQ = mayaAccessibilityService3.R(accessibilityNodeInfo111, str14, c9222yJ2);
                            if (objQ == xu3) {
                                return xu3;
                            }
                            z19 = z16;
                            mayaAccessibilityService5 = mayaAccessibilityService3;
                            AJ2 aj1117 = aj5;
                            enumC6799pG4 = enumC6799pG3;
                            aj7 = aj1117;
                            zBooleanValue2 = ((Boolean) objQ).booleanValue();
                            mayaAccessibilityService7 = mayaAccessibilityService5;
                            if (zBooleanValue2) {
                                c9222yJ2.R = aj7;
                                c9222yJ2.S = str14;
                                c9222yJ2.T = mayaAccessibilityService7;
                                c9222yJ2.U = str24;
                                c9222yJ2.V = c5766lQ7;
                                c9222yJ2.W = str23;
                                c9222yJ2.X = enumC6799pG4;
                                c9222yJ2.Y = z19;
                                c9222yJ2.b0 = j6;
                                c9222yJ2.Z = z15;
                                c9222yJ2.e0 = 9;
                                mayaAccessibilityService9 = mayaAccessibilityService7;
                                if (R03.b(400L, c9222yJ2) == xu3) {
                                    return xu3;
                                }
                                aj9 = aj7;
                                z23 = z15;
                                z24 = z19;
                                str34 = str24;
                                mayaAccessibilityService10 = mayaAccessibilityService9;
                                c5766lQ8 = c5766lQ7;
                                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                                mayaAccessibilityService8 = mayaAccessibilityService10;
                                str33 = str34;
                                enumC6799pG6 = enumC6799pG4;
                                c5766lQ7 = c5766lQ8;
                                aj8 = aj9;
                                z22 = zI;
                                z19 = z24;
                                z15 = z23;
                            } else {
                                MayaAccessibilityService mayaAccessibilityService111112 = mayaAccessibilityService7;
                                zI = zBooleanValue2;
                                mayaAccessibilityService8 = mayaAccessibilityService111112;
                                enumC6799pG6 = enumC6799pG4;
                                aj8 = aj7;
                                str33 = str24;
                                z22 = false;
                            }
                            ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                            text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                            if (text2 != null) {
                                length = text2.length();
                            } else {
                                length = 0;
                            }
                            nu4 = new Integer(length);
                            MayaAccessibilityService mayaAccessibilityService111113 = mayaAccessibilityService8;
                            num = new Integer(-1);
                            if (nu4 instanceof NU1) {
                                nu4 = num;
                            }
                            iIntValue = ((Number) nu4).intValue();
                            File file119 = AbstractC3806e6.a;
                            int length110 = str14.length();
                            if (iIntValue <= 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            str35 = str14;
                            String lowerCase116 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                            long jCurrentTimeMillis115 = System.currentTimeMillis() - j6;
                            AJ2 aj1118 = aj8;
                            C9222yJ2 c9222yJ111 = c9222yJ2;
                            StringBuilder sbD19 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                            AbstractC0094Ax.x(sbD19, length110, " got_len=", iIntValue, " empty=");
                            sbD19.append(z25);
                            sbD19.append(" pwd=");
                            sbD19.append(z15);
                            sbD19.append(" mode=");
                            AbstractC0707Gu0.p(sbD19, lowerCase116, str3, str33, " wait_ms=");
                            sbD19.append(jCurrentTimeMillis115);
                            sbD19.append(str30);
                            sbD19.append(str23);
                            AbstractC3806e6.c(sbD19.toString());
                            if (!zI) {
                            }
                            if (zI) {
                                return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                            }
                            str36 = str29;
                            str37 = str21;
                            if (!z15) {
                            }
                            str38 = str22;
                            jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                            if (!AbstractC8011tn2.o("unverified")) {
                                jSONObjectR4.put(str38, "unverified");
                            }
                            return jSONObjectR4;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo112 = (AccessibilityNodeInfo) c5766lQ7.O;
                        lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                        if (lowerCase.equals("slow")) {
                            enumC7067qG2 = EnumC7067qG2.O;
                        } else if (lowerCase.equals("fast")) {
                            enumC7067qG2 = EnumC7067qG2.Q;
                        } else {
                            enumC7067qG2 = EnumC7067qG2.P;
                        }
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 7;
                        objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo112, str14, enumC7067qG2, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        enumC6799pG5 = enumC6799pG3;
                        z20 = z15;
                        aj7 = aj5;
                        mayaAccessibilityService6 = mayaAccessibilityService3;
                        str32 = str23;
                        z21 = z16;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        str23 = str32;
                        mayaAccessibilityService7 = mayaAccessibilityService6;
                        enumC6799pG4 = enumC6799pG5;
                        z19 = z21;
                        z15 = z20;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService111114 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService111114;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService111115 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file1110 = AbstractC3806e6.a;
                        int length111 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase117 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis116 = System.currentTimeMillis() - j6;
                        AJ2 aj1119 = aj8;
                        C9222yJ2 c9222yJ112 = c9222yJ2;
                        StringBuilder sbD110 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD110, length111, " got_len=", iIntValue, " empty=");
                        sbD110.append(z25);
                        sbD110.append(" pwd=");
                        sbD110.append(z15);
                        sbD110.append(" mode=");
                        AbstractC0707Gu0.p(sbD110, lowerCase117, str3, str33, " wait_ms=");
                        sbD110.append(jCurrentTimeMillis116);
                        sbD110.append(str30);
                        sbD110.append(str23);
                        AbstractC3806e6.c(sbD110.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    z9 = z10;
                    j2 = j;
                } else {
                    str7 = "_reason";
                    str8 = "success";
                    str9 = "message";
                    z9 = z7;
                    j2 = j;
                    str10 = str6;
                }
                aj5 = aj4;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str14 = str5;
                if (c5766lQ3.O == null) {
                    c5766lQ3.O = mayaAccessibilityService3.r();
                }
                MayaAccessibilityService mayaAccessibilityService111116 = MayaAccessibilityService.V;
                str15 = MayaAccessibilityService.W;
                if (str15 == null) {
                    str16 = "";
                } else {
                    str16 = str15;
                }
                obj = c5766lQ3.O;
                if (obj == null) {
                    interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                    if (interfaceC9665zz0H2 instanceof C9129xz0) {
                        C0794Hq c0794Hq9 = ((C9129xz0) interfaceC9665zz0H2).a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 5;
                        objQ = aj5.q(mayaAccessibilityService3, c0794Hq9, str14, z9, j2, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                    windows = mayaAccessibilityService3.getWindows();
                    if (windows.isEmpty()) {
                        z17 = false;
                    } else {
                        it4 = windows.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z17 = false;
                            } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                z17 = true;
                            }
                        }
                    }
                    nu3 = Boolean.valueOf(z17);
                    obj2 = Boolean.FALSE;
                    if (nu3 instanceof NU1) {
                        nu3 = obj2;
                    }
                    zBooleanValue = ((Boolean) nu3).booleanValue();
                    File file1111 = AbstractC3806e6.a;
                    long jCurrentTimeMillis117 = System.currentTimeMillis() - j2;
                    if (i4 == 1) {
                        str25 = "OLD_ANDROID";
                    } else if (i4 == 2) {
                        str25 = "NOT_GRANTED";
                    } else {
                        if (i4 != 3) {
                            throw null;
                        }
                        str25 = "NO_KEYBOARD";
                    }
                    String lowerCase118 = str25.toLowerCase(Locale.ROOT);
                    StringBuilder sbL6 = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis117, str3, str10);
                    sbL6.append(" ime=");
                    sbL6.append(lowerCase118);
                    sbL6.append(" kb=");
                    sbL6.append(zBooleanValue);
                    sbL6.append(str39);
                    sbL6.append(str16);
                    AbstractC3806e6.c(sbL6.toString());
                    if (AbstractC2894ag3.b(str10, str4)) {
                        str26 = ", aur ek akela search button bhi nahi tha";
                    } else {
                        str26 = "";
                    }
                    strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                    if (zBooleanValue) {
                        iC = AbstractC0094Ax.C(i4);
                        if (iC != 0) {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        } else {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        }
                        strG = AbstractC3708dj.j(strE, strE2);
                        i5 = 3;
                    } else {
                        i5 = 3;
                        strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                    }
                    if (zBooleanValue) {
                        str27 = "not_found";
                    } else {
                        str27 = "not_found";
                    }
                    jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                    if (!AbstractC8011tn2.o(str27)) {
                        jSONObjectR3.put(str7, str27);
                    }
                    return jSONObjectR3;
                }
                str17 = str7;
                xu2 = xu;
                str18 = str8;
                str19 = str9;
                List list13 = C5037ih0.a;
                hintText = ((AccessibilityNodeInfo) obj).getHintText();
                if (hintText != null) {
                    string3 = hintText.toString();
                    break;
                } else {
                    string3 = null;
                }
                nu1 = string3;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str418 = (String) nu1;
                labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                if (labeledBy == null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                nu2 = string2;
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                String str419 = (String) nu2;
                viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                z12 = z9;
                if (viewIdResourceName != null) {
                    strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                } else {
                    strJ0 = null;
                }
                contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                if (contentDescription != null) {
                    string = contentDescription.toString();
                } else {
                    string = null;
                }
                enumC4770hh0C = C5037ih0.c(str418, str419, strJ0, string);
                if (enumC4770hh0C != null) {
                    File file1112 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                    jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR2.put(str17, "blocked_by_policy");
                    }
                    return jSONObjectR2;
                }
                zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                S72 s72D6 = S72.g.d(aj5.a);
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str10;
                c9222yJ2.V = c5766lQ3;
                c9222yJ2.W = str16;
                c9222yJ2.Y = z8;
                c9222yJ2.Z = z12;
                str20 = str16;
                z13 = z8;
                j5 = j2;
                c9222yJ2.b0 = j5;
                c9222yJ2.a0 = zIsPassword;
                c9222yJ2.e0 = 6;
                objQ = AbstractC7301r83.d(s72D6.f, c9222yJ2);
                xu3 = xu2;
                if (objQ == xu3) {
                    return xu3;
                }
                str21 = str19;
                j6 = j5;
                str22 = str17;
                z14 = z13;
                str23 = str20;
                c5766lQ7 = c5766lQ3;
                z15 = zIsPassword;
                str24 = str10;
                z16 = z12;
                c4205fb1 = (C4205fb1) objQ;
                aj5.getClass();
                str29 = str18;
                enumC6799pG2 = EnumC6799pG2.P;
                if (z14) {
                    z18 = c4205fb1.d0;
                    EnumC6799pG2 enumC6799pG12 = EnumC6799pG2.O;
                    if (z18) {
                        str30 = str39;
                    } else {
                        str30 = str39;
                        listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                        if (!listE0.isEmpty()) {
                            it5 = listE0.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    str31 = (String) it5.next();
                                    if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                    }
                                    it5 = it5;
                                }
                            }
                        }
                    }
                    enumC6799pG3 = enumC6799pG12;
                    if (enumC6799pG3 == enumC6799pG2) {
                        AccessibilityNodeInfo accessibilityNodeInfo113 = (AccessibilityNodeInfo) c5766lQ7.O;
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 8;
                        objQ = mayaAccessibilityService3.R(accessibilityNodeInfo113, str14, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        z19 = z16;
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        AJ2 aj11110 = aj5;
                        enumC6799pG4 = enumC6799pG3;
                        aj7 = aj11110;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        mayaAccessibilityService7 = mayaAccessibilityService5;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService111117 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService111117;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService111118 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file1113 = AbstractC3806e6.a;
                        int length112 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase119 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis118 = System.currentTimeMillis() - j6;
                        AJ2 aj11111 = aj8;
                        C9222yJ2 c9222yJ113 = c9222yJ2;
                        StringBuilder sbD111 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD111, length112, " got_len=", iIntValue, " empty=");
                        sbD111.append(z25);
                        sbD111.append(" pwd=");
                        sbD111.append(z15);
                        sbD111.append(" mode=");
                        AbstractC0707Gu0.p(sbD111, lowerCase119, str3, str33, " wait_ms=");
                        sbD111.append(jCurrentTimeMillis118);
                        sbD111.append(str30);
                        sbD111.append(str23);
                        AbstractC3806e6.c(sbD111.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo114 = (AccessibilityNodeInfo) c5766lQ7.O;
                    lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                    if (lowerCase.equals("slow")) {
                        enumC7067qG2 = EnumC7067qG2.O;
                    } else if (lowerCase.equals("fast")) {
                        enumC7067qG2 = EnumC7067qG2.Q;
                    } else {
                        enumC7067qG2 = EnumC7067qG2.P;
                    }
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 7;
                    objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo114, str14, enumC7067qG2, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    enumC6799pG5 = enumC6799pG3;
                    z20 = z15;
                    aj7 = aj5;
                    mayaAccessibilityService6 = mayaAccessibilityService3;
                    str32 = str23;
                    z21 = z16;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    str23 = str32;
                    mayaAccessibilityService7 = mayaAccessibilityService6;
                    enumC6799pG4 = enumC6799pG5;
                    z19 = z21;
                    z15 = z20;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService111119 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService111119;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService1111110 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file1114 = AbstractC3806e6.a;
                    int length113 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase1110 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis119 = System.currentTimeMillis() - j6;
                    AJ2 aj11112 = aj8;
                    C9222yJ2 c9222yJ114 = c9222yJ2;
                    StringBuilder sbD112 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD112, length113, " got_len=", iIntValue, " empty=");
                    sbD112.append(z25);
                    sbD112.append(" pwd=");
                    sbD112.append(z15);
                    sbD112.append(" mode=");
                    AbstractC0707Gu0.p(sbD112, lowerCase1110, str3, str33, " wait_ms=");
                    sbD112.append(jCurrentTimeMillis119);
                    sbD112.append(str30);
                    sbD112.append(str23);
                    AbstractC3806e6.c(sbD112.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                str30 = str39;
                enumC6799pG3 = enumC6799pG2;
                if (enumC6799pG3 == enumC6799pG2) {
                    AccessibilityNodeInfo accessibilityNodeInfo115 = (AccessibilityNodeInfo) c5766lQ7.O;
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 8;
                    objQ = mayaAccessibilityService3.R(accessibilityNodeInfo115, str14, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    z19 = z16;
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    AJ2 aj11113 = aj5;
                    enumC6799pG4 = enumC6799pG3;
                    aj7 = aj11113;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    mayaAccessibilityService7 = mayaAccessibilityService5;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService1111111 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService1111111;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService1111112 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file1115 = AbstractC3806e6.a;
                    int length114 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase1111 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis1110 = System.currentTimeMillis() - j6;
                    AJ2 aj11114 = aj8;
                    C9222yJ2 c9222yJ115 = c9222yJ2;
                    StringBuilder sbD113 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD113, length114, " got_len=", iIntValue, " empty=");
                    sbD113.append(z25);
                    sbD113.append(" pwd=");
                    sbD113.append(z15);
                    sbD113.append(" mode=");
                    AbstractC0707Gu0.p(sbD113, lowerCase1111, str3, str33, " wait_ms=");
                    sbD113.append(jCurrentTimeMillis1110);
                    sbD113.append(str30);
                    sbD113.append(str23);
                    AbstractC3806e6.c(sbD113.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                AccessibilityNodeInfo accessibilityNodeInfo116 = (AccessibilityNodeInfo) c5766lQ7.O;
                lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                if (lowerCase.equals("slow")) {
                    enumC7067qG2 = EnumC7067qG2.O;
                } else if (lowerCase.equals("fast")) {
                    enumC7067qG2 = EnumC7067qG2.Q;
                } else {
                    enumC7067qG2 = EnumC7067qG2.P;
                }
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str24;
                c9222yJ2.V = c5766lQ7;
                c9222yJ2.W = str23;
                c9222yJ2.X = enumC6799pG3;
                c9222yJ2.Y = z16;
                c9222yJ2.b0 = j6;
                c9222yJ2.Z = z15;
                c9222yJ2.e0 = 7;
                objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo116, str14, enumC7067qG2, c9222yJ2);
                if (objQ == xu3) {
                    return xu3;
                }
                enumC6799pG5 = enumC6799pG3;
                z20 = z15;
                aj7 = aj5;
                mayaAccessibilityService6 = mayaAccessibilityService3;
                str32 = str23;
                z21 = z16;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                str23 = str32;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                enumC6799pG4 = enumC6799pG5;
                z19 = z21;
                z15 = z20;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService1111113 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService1111113;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService1111114 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file1116 = AbstractC3806e6.a;
                int length115 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase1112 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis1111 = System.currentTimeMillis() - j6;
                AJ2 aj11115 = aj8;
                C9222yJ2 c9222yJ116 = c9222yJ2;
                StringBuilder sbD114 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD114, length115, " got_len=", iIntValue, " empty=");
                sbD114.append(z25);
                sbD114.append(" pwd=");
                sbD114.append(z15);
                sbD114.append(" mode=");
                AbstractC0707Gu0.p(sbD114, lowerCase1112, str3, str33, " wait_ms=");
                sbD114.append(jCurrentTimeMillis1111);
                sbD114.append(str30);
                sbD114.append(str23);
                AbstractC3806e6.c(sbD114.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 3:
                Gg3.i(objQ);
                return objQ;
            case 4:
                j4 = c9222yJ2.b0;
                boolean z30 = c9222yJ2.Z;
                z8 = c9222yJ2.Y;
                c5766lQ6 = (C5766lQ1) c9222yJ2.W;
                c5766lQ5 = c9222yJ2.V;
                str11 = c9222yJ2.U;
                MayaAccessibilityService mayaAccessibilityService21 = c9222yJ2.T;
                String str52 = c9222yJ2.S;
                AJ2 aj22 = c9222yJ2.R;
                Gg3.i(objQ);
                mayaAccessibilityService4 = mayaAccessibilityService21;
                str5 = str52;
                str3 = " search=";
                str7 = "_reason";
                aj6 = aj22;
                str8 = "success";
                str9 = "message";
                str39 = " pkg=";
                str4 = "no_unique_control";
                xu = xu4;
                z11 = z30;
                c5766lQ6.O = objQ;
                z9 = z11;
                str10 = str11;
                c5766lQ3 = c5766lQ5;
                aj5 = aj6;
                mayaAccessibilityService3 = mayaAccessibilityService4;
                j2 = j4;
                str14 = str5;
                if (c5766lQ3.O == null) {
                    c5766lQ3.O = mayaAccessibilityService3.r();
                }
                MayaAccessibilityService mayaAccessibilityService1111115 = MayaAccessibilityService.V;
                str15 = MayaAccessibilityService.W;
                if (str15 == null) {
                    str16 = "";
                } else {
                    str16 = str15;
                }
                obj = c5766lQ3.O;
                if (obj == null) {
                    interfaceC9665zz0H2 = mayaAccessibilityService3.s().h();
                    if (interfaceC9665zz0H2 instanceof C9129xz0) {
                        C0794Hq c0794Hq10 = ((C9129xz0) interfaceC9665zz0H2).a;
                        c9222yJ2.R = null;
                        c9222yJ2.S = null;
                        c9222yJ2.T = null;
                        c9222yJ2.U = null;
                        c9222yJ2.V = null;
                        c9222yJ2.W = null;
                        c9222yJ2.e0 = 5;
                        objQ = aj5.q(mayaAccessibilityService3, c0794Hq10, str14, z9, j2, c9222yJ2);
                        if (objQ == xu) {
                            return xu;
                        }
                        return objQ;
                    }
                    i4 = ((C9397yz0) interfaceC9665zz0H2).a;
                    windows = mayaAccessibilityService3.getWindows();
                    if (windows.isEmpty()) {
                        z17 = false;
                    } else {
                        it4 = windows.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z17 = false;
                            } else if (((AccessibilityWindowInfo) it4.next()).getType() == 2) {
                                z17 = true;
                            }
                        }
                    }
                    nu3 = Boolean.valueOf(z17);
                    obj2 = Boolean.FALSE;
                    if (nu3 instanceof NU1) {
                        nu3 = obj2;
                    }
                    zBooleanValue = ((Boolean) nu3).booleanValue();
                    File file1117 = AbstractC3806e6.a;
                    long jCurrentTimeMillis1112 = System.currentTimeMillis() - j2;
                    if (i4 == 1) {
                        str25 = "OLD_ANDROID";
                    } else if (i4 == 2) {
                        str25 = "NOT_GRANTED";
                    } else {
                        if (i4 != 3) {
                            throw null;
                        }
                        str25 = "NO_KEYBOARD";
                    }
                    String lowerCase1113 = str25.toLowerCase(Locale.ROOT);
                    StringBuilder sbL7 = AbstractC0094Ax.l("TYPE no_field wait_ms=", jCurrentTimeMillis1112, str3, str10);
                    sbL7.append(" ime=");
                    sbL7.append(lowerCase1113);
                    sbL7.append(" kb=");
                    sbL7.append(zBooleanValue);
                    sbL7.append(str39);
                    sbL7.append(str16);
                    AbstractC3806e6.c(sbL7.toString());
                    if (AbstractC2894ag3.b(str10, str4)) {
                        str26 = ", aur ek akela search button bhi nahi tha";
                    } else {
                        str26 = "";
                    }
                    strE = AbstractC6079mb1.e("Screen pe koi text field nahi mila (2.5 s ruki", str26, ") - kuch type NAHI hua. ");
                    if (zBooleanValue) {
                        iC = AbstractC0094Ax.C(i4);
                        if (iC != 0) {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        } else {
                            if (i4 == 1) {
                                str28 = "Android 12 ya purana hai, jo ";
                            } else {
                                str28 = "Android ";
                            }
                            strE2 = AbstractC6079mb1.e("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", str28, "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                        }
                        strG = AbstractC3708dj.j(strE, strE2);
                        i5 = 3;
                    } else {
                        i5 = 3;
                        strG = NK.g(strE, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i4 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                    }
                    if (zBooleanValue) {
                        str27 = "not_found";
                    } else {
                        str27 = "not_found";
                    }
                    jSONObjectR3 = AbstractC0094Ax.r(str8, str9, strG, false);
                    if (!AbstractC8011tn2.o(str27)) {
                        jSONObjectR3.put(str7, str27);
                    }
                    return jSONObjectR3;
                }
                str17 = str7;
                xu2 = xu;
                str18 = str8;
                str19 = str9;
                List list14 = C5037ih0.a;
                hintText = ((AccessibilityNodeInfo) obj).getHintText();
                if (hintText != null) {
                    string3 = hintText.toString();
                    break;
                } else {
                    string3 = null;
                }
                nu1 = string3;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str4110 = (String) nu1;
                labeledBy = ((AccessibilityNodeInfo) c5766lQ3.O).getLabeledBy();
                if (labeledBy == null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                nu2 = string2;
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                String str4111 = (String) nu2;
                viewIdResourceName = ((AccessibilityNodeInfo) c5766lQ3.O).getViewIdResourceName();
                z12 = z9;
                if (viewIdResourceName != null) {
                    strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                } else {
                    strJ0 = null;
                }
                contentDescription = ((AccessibilityNodeInfo) c5766lQ3.O).getContentDescription();
                if (contentDescription != null) {
                    string = contentDescription.toString();
                } else {
                    string = null;
                }
                enumC4770hh0C = C5037ih0.c(str4110, str4111, strJ0, string);
                if (enumC4770hh0C != null) {
                    File file1118 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("TYPE refused field=", enumC4770hh0C.name().toLowerCase(Locale.ROOT), str39, str16);
                    jSONObjectR2 = AbstractC0094Ax.r(str18, str19, AbstractC6079mb1.e("Ye ", enumC4770hh0C.O, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR2.put(str17, "blocked_by_policy");
                    }
                    return jSONObjectR2;
                }
                zIsPassword = ((AccessibilityNodeInfo) c5766lQ3.O).isPassword();
                S72 s72D7 = S72.g.d(aj5.a);
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str10;
                c9222yJ2.V = c5766lQ3;
                c9222yJ2.W = str16;
                c9222yJ2.Y = z8;
                c9222yJ2.Z = z12;
                str20 = str16;
                z13 = z8;
                j5 = j2;
                c9222yJ2.b0 = j5;
                c9222yJ2.a0 = zIsPassword;
                c9222yJ2.e0 = 6;
                objQ = AbstractC7301r83.d(s72D7.f, c9222yJ2);
                xu3 = xu2;
                if (objQ == xu3) {
                    return xu3;
                }
                str21 = str19;
                j6 = j5;
                str22 = str17;
                z14 = z13;
                str23 = str20;
                c5766lQ7 = c5766lQ3;
                z15 = zIsPassword;
                str24 = str10;
                z16 = z12;
                c4205fb1 = (C4205fb1) objQ;
                aj5.getClass();
                str29 = str18;
                enumC6799pG2 = EnumC6799pG2.P;
                if (z14) {
                    z18 = c4205fb1.d0;
                    EnumC6799pG2 enumC6799pG13 = EnumC6799pG2.O;
                    if (z18) {
                        str30 = str39;
                    } else {
                        str30 = str39;
                        listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                        if (!listE0.isEmpty()) {
                            it5 = listE0.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    str31 = (String) it5.next();
                                    if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                    }
                                    it5 = it5;
                                }
                            }
                        }
                    }
                    enumC6799pG3 = enumC6799pG13;
                    if (enumC6799pG3 == enumC6799pG2) {
                        AccessibilityNodeInfo accessibilityNodeInfo117 = (AccessibilityNodeInfo) c5766lQ7.O;
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 8;
                        objQ = mayaAccessibilityService3.R(accessibilityNodeInfo117, str14, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        z19 = z16;
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        AJ2 aj11116 = aj5;
                        enumC6799pG4 = enumC6799pG3;
                        aj7 = aj11116;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        mayaAccessibilityService7 = mayaAccessibilityService5;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService1111116 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService1111116;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService1111117 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file1119 = AbstractC3806e6.a;
                        int length116 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase1114 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis1113 = System.currentTimeMillis() - j6;
                        AJ2 aj11117 = aj8;
                        C9222yJ2 c9222yJ117 = c9222yJ2;
                        StringBuilder sbD115 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD115, length116, " got_len=", iIntValue, " empty=");
                        sbD115.append(z25);
                        sbD115.append(" pwd=");
                        sbD115.append(z15);
                        sbD115.append(" mode=");
                        AbstractC0707Gu0.p(sbD115, lowerCase1114, str3, str33, " wait_ms=");
                        sbD115.append(jCurrentTimeMillis1113);
                        sbD115.append(str30);
                        sbD115.append(str23);
                        AbstractC3806e6.c(sbD115.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo118 = (AccessibilityNodeInfo) c5766lQ7.O;
                    lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                    if (lowerCase.equals("slow")) {
                        enumC7067qG2 = EnumC7067qG2.O;
                    } else if (lowerCase.equals("fast")) {
                        enumC7067qG2 = EnumC7067qG2.Q;
                    } else {
                        enumC7067qG2 = EnumC7067qG2.P;
                    }
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 7;
                    objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo118, str14, enumC7067qG2, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    enumC6799pG5 = enumC6799pG3;
                    z20 = z15;
                    aj7 = aj5;
                    mayaAccessibilityService6 = mayaAccessibilityService3;
                    str32 = str23;
                    z21 = z16;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    str23 = str32;
                    mayaAccessibilityService7 = mayaAccessibilityService6;
                    enumC6799pG4 = enumC6799pG5;
                    z19 = z21;
                    z15 = z20;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService1111118 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService1111118;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService1111119 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file11110 = AbstractC3806e6.a;
                    int length117 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase1115 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis1114 = System.currentTimeMillis() - j6;
                    AJ2 aj11118 = aj8;
                    C9222yJ2 c9222yJ118 = c9222yJ2;
                    StringBuilder sbD116 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD116, length117, " got_len=", iIntValue, " empty=");
                    sbD116.append(z25);
                    sbD116.append(" pwd=");
                    sbD116.append(z15);
                    sbD116.append(" mode=");
                    AbstractC0707Gu0.p(sbD116, lowerCase1115, str3, str33, " wait_ms=");
                    sbD116.append(jCurrentTimeMillis1114);
                    sbD116.append(str30);
                    sbD116.append(str23);
                    AbstractC3806e6.c(sbD116.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                str30 = str39;
                enumC6799pG3 = enumC6799pG2;
                if (enumC6799pG3 == enumC6799pG2) {
                    AccessibilityNodeInfo accessibilityNodeInfo119 = (AccessibilityNodeInfo) c5766lQ7.O;
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 8;
                    objQ = mayaAccessibilityService3.R(accessibilityNodeInfo119, str14, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    z19 = z16;
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    AJ2 aj11119 = aj5;
                    enumC6799pG4 = enumC6799pG3;
                    aj7 = aj11119;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    mayaAccessibilityService7 = mayaAccessibilityService5;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService11111110 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService11111110;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService11111111 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file11111 = AbstractC3806e6.a;
                    int length118 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase1116 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis1115 = System.currentTimeMillis() - j6;
                    AJ2 aj111110 = aj8;
                    C9222yJ2 c9222yJ119 = c9222yJ2;
                    StringBuilder sbD117 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD117, length118, " got_len=", iIntValue, " empty=");
                    sbD117.append(z25);
                    sbD117.append(" pwd=");
                    sbD117.append(z15);
                    sbD117.append(" mode=");
                    AbstractC0707Gu0.p(sbD117, lowerCase1116, str3, str33, " wait_ms=");
                    sbD117.append(jCurrentTimeMillis1115);
                    sbD117.append(str30);
                    sbD117.append(str23);
                    AbstractC3806e6.c(sbD117.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                AccessibilityNodeInfo accessibilityNodeInfo1110 = (AccessibilityNodeInfo) c5766lQ7.O;
                lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                if (lowerCase.equals("slow")) {
                    enumC7067qG2 = EnumC7067qG2.O;
                } else if (lowerCase.equals("fast")) {
                    enumC7067qG2 = EnumC7067qG2.Q;
                } else {
                    enumC7067qG2 = EnumC7067qG2.P;
                }
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str24;
                c9222yJ2.V = c5766lQ7;
                c9222yJ2.W = str23;
                c9222yJ2.X = enumC6799pG3;
                c9222yJ2.Y = z16;
                c9222yJ2.b0 = j6;
                c9222yJ2.Z = z15;
                c9222yJ2.e0 = 7;
                objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo1110, str14, enumC7067qG2, c9222yJ2);
                if (objQ == xu3) {
                    return xu3;
                }
                enumC6799pG5 = enumC6799pG3;
                z20 = z15;
                aj7 = aj5;
                mayaAccessibilityService6 = mayaAccessibilityService3;
                str32 = str23;
                z21 = z16;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                str23 = str32;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                enumC6799pG4 = enumC6799pG5;
                z19 = z21;
                z15 = z20;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService11111112 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService11111112;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService11111113 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file11112 = AbstractC3806e6.a;
                int length119 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase1117 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis1116 = System.currentTimeMillis() - j6;
                AJ2 aj111111 = aj8;
                C9222yJ2 c9222yJ1110 = c9222yJ2;
                StringBuilder sbD118 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD118, length119, " got_len=", iIntValue, " empty=");
                sbD118.append(z25);
                sbD118.append(" pwd=");
                sbD118.append(z15);
                sbD118.append(" mode=");
                AbstractC0707Gu0.p(sbD118, lowerCase1117, str3, str33, " wait_ms=");
                sbD118.append(jCurrentTimeMillis1116);
                sbD118.append(str30);
                sbD118.append(str23);
                AbstractC3806e6.c(sbD118.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 5:
                Gg3.i(objQ);
                return objQ;
            case 6:
                boolean z31 = c9222yJ2.a0;
                long j8 = c9222yJ2.b0;
                boolean z32 = c9222yJ2.Z;
                z14 = c9222yJ2.Y;
                String str53 = (String) c9222yJ2.W;
                C5766lQ1 c5766lQ10 = c9222yJ2.V;
                str24 = c9222yJ2.U;
                MayaAccessibilityService mayaAccessibilityService22 = c9222yJ2.T;
                String str54 = c9222yJ2.S;
                AJ2 aj23 = c9222yJ2.R;
                Gg3.i(objQ);
                str3 = " search=";
                str22 = "_reason";
                z16 = z32;
                str18 = "success";
                str21 = "message";
                j6 = j8;
                c5766lQ7 = c5766lQ10;
                xu3 = xu4;
                z15 = z31;
                str14 = str54;
                str23 = str53;
                aj5 = aj23;
                str39 = " pkg=";
                mayaAccessibilityService3 = mayaAccessibilityService22;
                c4205fb1 = (C4205fb1) objQ;
                aj5.getClass();
                str29 = str18;
                enumC6799pG2 = EnumC6799pG2.P;
                if (z14) {
                    z18 = c4205fb1.d0;
                    EnumC6799pG2 enumC6799pG14 = EnumC6799pG2.O;
                    if (z18) {
                        str30 = str39;
                    } else {
                        str30 = str39;
                        listE0 = AbstractC5868ln2.e0(c4205fb1.e0, new String[]{","});
                        if (!listE0.isEmpty()) {
                            it5 = listE0.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    str31 = (String) it5.next();
                                    if (AbstractC5868ln2.s0(str31).toString().length() <= 0) {
                                    }
                                    it5 = it5;
                                }
                            }
                        }
                    }
                    enumC6799pG3 = enumC6799pG14;
                    if (enumC6799pG3 == enumC6799pG2) {
                        AccessibilityNodeInfo accessibilityNodeInfo1111 = (AccessibilityNodeInfo) c5766lQ7.O;
                        c9222yJ2.R = aj5;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService3;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG3;
                        c9222yJ2.Y = z16;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 8;
                        objQ = mayaAccessibilityService3.R(accessibilityNodeInfo1111, str14, c9222yJ2);
                        if (objQ == xu3) {
                            return xu3;
                        }
                        z19 = z16;
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        AJ2 aj111112 = aj5;
                        enumC6799pG4 = enumC6799pG3;
                        aj7 = aj111112;
                        zBooleanValue2 = ((Boolean) objQ).booleanValue();
                        mayaAccessibilityService7 = mayaAccessibilityService5;
                        if (zBooleanValue2) {
                            c9222yJ2.R = aj7;
                            c9222yJ2.S = str14;
                            c9222yJ2.T = mayaAccessibilityService7;
                            c9222yJ2.U = str24;
                            c9222yJ2.V = c5766lQ7;
                            c9222yJ2.W = str23;
                            c9222yJ2.X = enumC6799pG4;
                            c9222yJ2.Y = z19;
                            c9222yJ2.b0 = j6;
                            c9222yJ2.Z = z15;
                            c9222yJ2.e0 = 9;
                            mayaAccessibilityService9 = mayaAccessibilityService7;
                            if (R03.b(400L, c9222yJ2) == xu3) {
                                return xu3;
                            }
                            aj9 = aj7;
                            z23 = z15;
                            z24 = z19;
                            str34 = str24;
                            mayaAccessibilityService10 = mayaAccessibilityService9;
                            c5766lQ8 = c5766lQ7;
                            zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                            mayaAccessibilityService8 = mayaAccessibilityService10;
                            str33 = str34;
                            enumC6799pG6 = enumC6799pG4;
                            c5766lQ7 = c5766lQ8;
                            aj8 = aj9;
                            z22 = zI;
                            z19 = z24;
                            z15 = z23;
                        } else {
                            MayaAccessibilityService mayaAccessibilityService11111114 = mayaAccessibilityService7;
                            zI = zBooleanValue2;
                            mayaAccessibilityService8 = mayaAccessibilityService11111114;
                            enumC6799pG6 = enumC6799pG4;
                            aj8 = aj7;
                            str33 = str24;
                            z22 = false;
                        }
                        ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                        text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                        if (text2 != null) {
                            length = text2.length();
                        } else {
                            length = 0;
                        }
                        nu4 = new Integer(length);
                        MayaAccessibilityService mayaAccessibilityService11111115 = mayaAccessibilityService8;
                        num = new Integer(-1);
                        if (nu4 instanceof NU1) {
                            nu4 = num;
                        }
                        iIntValue = ((Number) nu4).intValue();
                        File file11113 = AbstractC3806e6.a;
                        int length1110 = str14.length();
                        if (iIntValue <= 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        str35 = str14;
                        String lowerCase1118 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                        long jCurrentTimeMillis1117 = System.currentTimeMillis() - j6;
                        AJ2 aj111113 = aj8;
                        C9222yJ2 c9222yJ1111 = c9222yJ2;
                        StringBuilder sbD119 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                        AbstractC0094Ax.x(sbD119, length1110, " got_len=", iIntValue, " empty=");
                        sbD119.append(z25);
                        sbD119.append(" pwd=");
                        sbD119.append(z15);
                        sbD119.append(" mode=");
                        AbstractC0707Gu0.p(sbD119, lowerCase1118, str3, str33, " wait_ms=");
                        sbD119.append(jCurrentTimeMillis1117);
                        sbD119.append(str30);
                        sbD119.append(str23);
                        AbstractC3806e6.c(sbD119.toString());
                        if (!zI) {
                        }
                        if (zI) {
                            return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                        }
                        str36 = str29;
                        str37 = str21;
                        if (!z15) {
                        }
                        str38 = str22;
                        jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                        if (!AbstractC8011tn2.o("unverified")) {
                            jSONObjectR4.put(str38, "unverified");
                        }
                        return jSONObjectR4;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo1112 = (AccessibilityNodeInfo) c5766lQ7.O;
                    lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                    if (lowerCase.equals("slow")) {
                        enumC7067qG2 = EnumC7067qG2.O;
                    } else if (lowerCase.equals("fast")) {
                        enumC7067qG2 = EnumC7067qG2.Q;
                    } else {
                        enumC7067qG2 = EnumC7067qG2.P;
                    }
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 7;
                    objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo1112, str14, enumC7067qG2, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    enumC6799pG5 = enumC6799pG3;
                    z20 = z15;
                    aj7 = aj5;
                    mayaAccessibilityService6 = mayaAccessibilityService3;
                    str32 = str23;
                    z21 = z16;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    str23 = str32;
                    mayaAccessibilityService7 = mayaAccessibilityService6;
                    enumC6799pG4 = enumC6799pG5;
                    z19 = z21;
                    z15 = z20;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService11111116 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService11111116;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService11111117 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file11114 = AbstractC3806e6.a;
                    int length1111 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase1119 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis1118 = System.currentTimeMillis() - j6;
                    AJ2 aj111114 = aj8;
                    C9222yJ2 c9222yJ1112 = c9222yJ2;
                    StringBuilder sbD1110 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD1110, length1111, " got_len=", iIntValue, " empty=");
                    sbD1110.append(z25);
                    sbD1110.append(" pwd=");
                    sbD1110.append(z15);
                    sbD1110.append(" mode=");
                    AbstractC0707Gu0.p(sbD1110, lowerCase1119, str3, str33, " wait_ms=");
                    sbD1110.append(jCurrentTimeMillis1118);
                    sbD1110.append(str30);
                    sbD1110.append(str23);
                    AbstractC3806e6.c(sbD1110.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                str30 = str39;
                enumC6799pG3 = enumC6799pG2;
                if (enumC6799pG3 == enumC6799pG2) {
                    AccessibilityNodeInfo accessibilityNodeInfo1113 = (AccessibilityNodeInfo) c5766lQ7.O;
                    c9222yJ2.R = aj5;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService3;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG3;
                    c9222yJ2.Y = z16;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 8;
                    objQ = mayaAccessibilityService3.R(accessibilityNodeInfo1113, str14, c9222yJ2);
                    if (objQ == xu3) {
                        return xu3;
                    }
                    z19 = z16;
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    AJ2 aj111115 = aj5;
                    enumC6799pG4 = enumC6799pG3;
                    aj7 = aj111115;
                    zBooleanValue2 = ((Boolean) objQ).booleanValue();
                    mayaAccessibilityService7 = mayaAccessibilityService5;
                    if (zBooleanValue2) {
                        c9222yJ2.R = aj7;
                        c9222yJ2.S = str14;
                        c9222yJ2.T = mayaAccessibilityService7;
                        c9222yJ2.U = str24;
                        c9222yJ2.V = c5766lQ7;
                        c9222yJ2.W = str23;
                        c9222yJ2.X = enumC6799pG4;
                        c9222yJ2.Y = z19;
                        c9222yJ2.b0 = j6;
                        c9222yJ2.Z = z15;
                        c9222yJ2.e0 = 9;
                        mayaAccessibilityService9 = mayaAccessibilityService7;
                        if (R03.b(400L, c9222yJ2) == xu3) {
                            return xu3;
                        }
                        aj9 = aj7;
                        z23 = z15;
                        z24 = z19;
                        str34 = str24;
                        mayaAccessibilityService10 = mayaAccessibilityService9;
                        c5766lQ8 = c5766lQ7;
                        zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                        mayaAccessibilityService8 = mayaAccessibilityService10;
                        str33 = str34;
                        enumC6799pG6 = enumC6799pG4;
                        c5766lQ7 = c5766lQ8;
                        aj8 = aj9;
                        z22 = zI;
                        z19 = z24;
                        z15 = z23;
                    } else {
                        MayaAccessibilityService mayaAccessibilityService11111118 = mayaAccessibilityService7;
                        zI = zBooleanValue2;
                        mayaAccessibilityService8 = mayaAccessibilityService11111118;
                        enumC6799pG6 = enumC6799pG4;
                        aj8 = aj7;
                        str33 = str24;
                        z22 = false;
                    }
                    ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                    text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    nu4 = new Integer(length);
                    MayaAccessibilityService mayaAccessibilityService11111119 = mayaAccessibilityService8;
                    num = new Integer(-1);
                    if (nu4 instanceof NU1) {
                        nu4 = num;
                    }
                    iIntValue = ((Number) nu4).intValue();
                    File file11115 = AbstractC3806e6.a;
                    int length1112 = str14.length();
                    if (iIntValue <= 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    str35 = str14;
                    String lowerCase11110 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                    long jCurrentTimeMillis1119 = System.currentTimeMillis() - j6;
                    AJ2 aj111116 = aj8;
                    C9222yJ2 c9222yJ1113 = c9222yJ2;
                    StringBuilder sbD1111 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                    AbstractC0094Ax.x(sbD1111, length1112, " got_len=", iIntValue, " empty=");
                    sbD1111.append(z25);
                    sbD1111.append(" pwd=");
                    sbD1111.append(z15);
                    sbD1111.append(" mode=");
                    AbstractC0707Gu0.p(sbD1111, lowerCase11110, str3, str33, " wait_ms=");
                    sbD1111.append(jCurrentTimeMillis1119);
                    sbD1111.append(str30);
                    sbD1111.append(str23);
                    AbstractC3806e6.c(sbD1111.toString());
                    if (!zI) {
                    }
                    if (zI) {
                        return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                    }
                    str36 = str29;
                    str37 = str21;
                    if (!z15) {
                    }
                    str38 = str22;
                    jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR4.put(str38, "unverified");
                    }
                    return jSONObjectR4;
                }
                AccessibilityNodeInfo accessibilityNodeInfo1114 = (AccessibilityNodeInfo) c5766lQ7.O;
                lowerCase = c4205fb1.f0.toLowerCase(Locale.ROOT);
                if (lowerCase.equals("slow")) {
                    enumC7067qG2 = EnumC7067qG2.O;
                } else if (lowerCase.equals("fast")) {
                    enumC7067qG2 = EnumC7067qG2.Q;
                } else {
                    enumC7067qG2 = EnumC7067qG2.P;
                }
                c9222yJ2.R = aj5;
                c9222yJ2.S = str14;
                c9222yJ2.T = mayaAccessibilityService3;
                c9222yJ2.U = str24;
                c9222yJ2.V = c5766lQ7;
                c9222yJ2.W = str23;
                c9222yJ2.X = enumC6799pG3;
                c9222yJ2.Y = z16;
                c9222yJ2.b0 = j6;
                c9222yJ2.Z = z15;
                c9222yJ2.e0 = 7;
                objQ = mayaAccessibilityService3.a0(accessibilityNodeInfo1114, str14, enumC7067qG2, c9222yJ2);
                if (objQ == xu3) {
                    return xu3;
                }
                enumC6799pG5 = enumC6799pG3;
                z20 = z15;
                aj7 = aj5;
                mayaAccessibilityService6 = mayaAccessibilityService3;
                str32 = str23;
                z21 = z16;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                str23 = str32;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                enumC6799pG4 = enumC6799pG5;
                z19 = z21;
                z15 = z20;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService111111110 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService111111110;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService111111111 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file11116 = AbstractC3806e6.a;
                int length1113 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase11111 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis11110 = System.currentTimeMillis() - j6;
                AJ2 aj111117 = aj8;
                C9222yJ2 c9222yJ1114 = c9222yJ2;
                StringBuilder sbD1112 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD1112, length1113, " got_len=", iIntValue, " empty=");
                sbD1112.append(z25);
                sbD1112.append(" pwd=");
                sbD1112.append(z15);
                sbD1112.append(" mode=");
                AbstractC0707Gu0.p(sbD1112, lowerCase11111, str3, str33, " wait_ms=");
                sbD1112.append(jCurrentTimeMillis11110);
                sbD1112.append(str30);
                sbD1112.append(str23);
                AbstractC3806e6.c(sbD1112.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 7:
                boolean z33 = c9222yJ2.Z;
                long j9 = c9222yJ2.b0;
                z21 = c9222yJ2.Y;
                enumC6799pG5 = c9222yJ2.X;
                str32 = (String) c9222yJ2.W;
                C5766lQ1 c5766lQ11 = c9222yJ2.V;
                str24 = c9222yJ2.U;
                z20 = z33;
                mayaAccessibilityService6 = c9222yJ2.T;
                String str55 = c9222yJ2.S;
                aj7 = c9222yJ2.R;
                Gg3.i(objQ);
                str3 = " search=";
                str22 = "_reason";
                str29 = "success";
                str21 = "message";
                str30 = " pkg=";
                j6 = j9;
                c5766lQ7 = c5766lQ11;
                xu3 = xu4;
                str14 = str55;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                str23 = str32;
                mayaAccessibilityService7 = mayaAccessibilityService6;
                enumC6799pG4 = enumC6799pG5;
                z19 = z21;
                z15 = z20;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService111111112 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService111111112;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService111111113 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file11117 = AbstractC3806e6.a;
                int length1114 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase11112 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis11111 = System.currentTimeMillis() - j6;
                AJ2 aj111118 = aj8;
                C9222yJ2 c9222yJ1115 = c9222yJ2;
                StringBuilder sbD1113 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD1113, length1114, " got_len=", iIntValue, " empty=");
                sbD1113.append(z25);
                sbD1113.append(" pwd=");
                sbD1113.append(z15);
                sbD1113.append(" mode=");
                AbstractC0707Gu0.p(sbD1113, lowerCase11112, str3, str33, " wait_ms=");
                sbD1113.append(jCurrentTimeMillis11111);
                sbD1113.append(str30);
                sbD1113.append(str23);
                AbstractC3806e6.c(sbD1113.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 8:
                z15 = c9222yJ2.Z;
                long j10 = c9222yJ2.b0;
                z19 = c9222yJ2.Y;
                enumC6799pG4 = c9222yJ2.X;
                String str56 = (String) c9222yJ2.W;
                C5766lQ1 c5766lQ12 = c9222yJ2.V;
                String str57 = c9222yJ2.U;
                mayaAccessibilityService5 = c9222yJ2.T;
                String str58 = c9222yJ2.S;
                aj7 = c9222yJ2.R;
                Gg3.i(objQ);
                str3 = " search=";
                str22 = "_reason";
                str29 = "success";
                str21 = "message";
                str30 = " pkg=";
                j6 = j10;
                c5766lQ7 = c5766lQ12;
                str24 = str57;
                str14 = str58;
                str23 = str56;
                xu3 = xu4;
                zBooleanValue2 = ((Boolean) objQ).booleanValue();
                mayaAccessibilityService7 = mayaAccessibilityService5;
                if (zBooleanValue2) {
                    c9222yJ2.R = aj7;
                    c9222yJ2.S = str14;
                    c9222yJ2.T = mayaAccessibilityService7;
                    c9222yJ2.U = str24;
                    c9222yJ2.V = c5766lQ7;
                    c9222yJ2.W = str23;
                    c9222yJ2.X = enumC6799pG4;
                    c9222yJ2.Y = z19;
                    c9222yJ2.b0 = j6;
                    c9222yJ2.Z = z15;
                    c9222yJ2.e0 = 9;
                    mayaAccessibilityService9 = mayaAccessibilityService7;
                    if (R03.b(400L, c9222yJ2) == xu3) {
                        return xu3;
                    }
                    aj9 = aj7;
                    z23 = z15;
                    z24 = z19;
                    str34 = str24;
                    mayaAccessibilityService10 = mayaAccessibilityService9;
                    c5766lQ8 = c5766lQ7;
                    zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                    mayaAccessibilityService8 = mayaAccessibilityService10;
                    str33 = str34;
                    enumC6799pG6 = enumC6799pG4;
                    c5766lQ7 = c5766lQ8;
                    aj8 = aj9;
                    z22 = zI;
                    z19 = z24;
                    z15 = z23;
                } else {
                    MayaAccessibilityService mayaAccessibilityService111111114 = mayaAccessibilityService7;
                    zI = zBooleanValue2;
                    mayaAccessibilityService8 = mayaAccessibilityService111111114;
                    enumC6799pG6 = enumC6799pG4;
                    aj8 = aj7;
                    str33 = str24;
                    z22 = false;
                }
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService111111115 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file11118 = AbstractC3806e6.a;
                int length1115 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase11113 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis11112 = System.currentTimeMillis() - j6;
                AJ2 aj111119 = aj8;
                C9222yJ2 c9222yJ1116 = c9222yJ2;
                StringBuilder sbD1114 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD1114, length1115, " got_len=", iIntValue, " empty=");
                sbD1114.append(z25);
                sbD1114.append(" pwd=");
                sbD1114.append(z15);
                sbD1114.append(" mode=");
                AbstractC0707Gu0.p(sbD1114, lowerCase11113, str3, str33, " wait_ms=");
                sbD1114.append(jCurrentTimeMillis11112);
                sbD1114.append(str30);
                sbD1114.append(str23);
                AbstractC3806e6.c(sbD1114.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 9:
                boolean z34 = c9222yJ2.Z;
                long j11 = c9222yJ2.b0;
                z24 = c9222yJ2.Y;
                enumC6799pG4 = c9222yJ2.X;
                String str59 = (String) c9222yJ2.W;
                c5766lQ8 = c9222yJ2.V;
                str34 = c9222yJ2.U;
                z23 = z34;
                MayaAccessibilityService mayaAccessibilityService23 = c9222yJ2.T;
                String str60 = c9222yJ2.S;
                AJ2 aj24 = c9222yJ2.R;
                Gg3.i(objQ);
                str3 = " search=";
                str22 = "_reason";
                aj9 = aj24;
                str29 = "success";
                str21 = "message";
                str30 = " pkg=";
                j6 = j11;
                mayaAccessibilityService10 = mayaAccessibilityService23;
                str14 = str60;
                str23 = str59;
                xu3 = xu4;
                zI = mayaAccessibilityService10.I((AccessibilityNodeInfo) c5766lQ8.O, str14);
                mayaAccessibilityService8 = mayaAccessibilityService10;
                str33 = str34;
                enumC6799pG6 = enumC6799pG4;
                c5766lQ7 = c5766lQ8;
                aj8 = aj9;
                z22 = zI;
                z19 = z24;
                z15 = z23;
                ((AccessibilityNodeInfo) c5766lQ7.O).refresh();
                text2 = ((AccessibilityNodeInfo) c5766lQ7.O).getText();
                if (text2 != null) {
                    length = text2.length();
                } else {
                    length = 0;
                }
                nu4 = new Integer(length);
                MayaAccessibilityService mayaAccessibilityService111111116 = mayaAccessibilityService8;
                num = new Integer(-1);
                if (nu4 instanceof NU1) {
                    nu4 = num;
                }
                iIntValue = ((Number) nu4).intValue();
                File file11119 = AbstractC3806e6.a;
                int length1116 = str14.length();
                if (iIntValue <= 0) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                str35 = str14;
                String lowerCase11114 = enumC6799pG6.name().toLowerCase(Locale.ROOT);
                long jCurrentTimeMillis11113 = System.currentTimeMillis() - j6;
                AJ2 aj1111110 = aj8;
                C9222yJ2 c9222yJ1117 = c9222yJ2;
                StringBuilder sbD1115 = AbstractC2868ab2.d("TYPE ok=", " reread=", " len=", zI, z22);
                AbstractC0094Ax.x(sbD1115, length1116, " got_len=", iIntValue, " empty=");
                sbD1115.append(z25);
                sbD1115.append(" pwd=");
                sbD1115.append(z15);
                sbD1115.append(" mode=");
                AbstractC0707Gu0.p(sbD1115, lowerCase11114, str3, str33, " wait_ms=");
                sbD1115.append(jCurrentTimeMillis11113);
                sbD1115.append(str30);
                sbD1115.append(str23);
                AbstractC3806e6.c(sbD1115.toString());
                if (!zI) {
                }
                if (zI) {
                    return AbstractC0094Ax.r(str29, str21, AbstractC6079mb1.e("Type kar diya: \"", str35, "\" ✍️"), true);
                }
                str36 = str29;
                str37 = str21;
                if (!z15) {
                }
                str38 = str22;
                jSONObjectR4 = AbstractC0094Ax.r(str36, str37, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR4.put(str38, "unverified");
                }
                return jSONObjectR4;
            case 10:
                Gg3.i(objQ);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(int i, InterfaceC4174fU interfaceC4174fU) {
        C9490zJ2 c9490zJ2;
        int i2;
        if (interfaceC4174fU instanceof C9490zJ2) {
            c9490zJ2 = (C9490zJ2) interfaceC4174fU;
            int i3 = c9490zJ2.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c9490zJ2.U = i3 - Integer.MIN_VALUE;
            } else {
                c9490zJ2 = new C9490zJ2(this, interfaceC4174fU);
            }
        } else {
            c9490zJ2 = new C9490zJ2(this, interfaceC4174fU);
        }
        Object obj = c9490zJ2.S;
        XU xu = XU.O;
        int i4 = c9490zJ2.U;
        if (i4 == 0) {
            Gg3.i(obj);
            i2 = AbstractC9316yf3.i(i, 1, 120);
            c9490zJ2.R = i2;
            c9490zJ2.U = 1;
            if (R03.b(((long) i2) * 1000, c9490zJ2) == xu) {
                return xu;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c9490zJ2.R;
            Gg3.i(obj);
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("Ruk gayi ", i2, " second — ab aage ka kaam kar sakti ho."), true);
    }
}
