package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9148y3 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9148y3(Context context, InterfaceC0035Ai0 interfaceC0035Ai0, C8322uy1 c8322uy1, BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, BU0 bu1) {
        super(3);
        this.P = 7;
        this.R = context;
        this.Q = interfaceC0035Ai0;
        this.S = c8322uy1;
        this.T = bu0;
        this.U = interfaceC6123mk1;
        this.V = bu1;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    private final Object c(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        String strG;
        EnumC4161fQ2 enumC4161fQ2;
        int i2;
        String strI;
        int i3;
        String strI2;
        String str;
        Object nu1;
        String strJ;
        int i4 = 3;
        int i5 = 0;
        int i6 = 2;
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C8322uy1 c8322uy1 = (C8322uy1) this.S;
            c8322uy1.h();
            String strI3 = AbstractC5952m63.i(R.string.settings_core_perm_intro, c7639sQ);
            C4506gi.a.a();
            DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, 16));
            int iH = c8322uy1.h();
            c7639sQ.b0(1754487748);
            boolean zE = c7639sQ.e(iH);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            Context context = (Context) this.R;
            if (zE || objQ == c6536oI) {
                C1281Mi c1281Mi = C1281Mi.a;
                int i7 = Build.VERSION.SDK_INT;
                C1385Ni c1385NiE = C1281Mi.e(context);
                if (i7 < 34 || (i = c1385NiE.a) == 0) {
                    z = false;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean zB = C1281Mi.b(context);
                    if (i7 < 34 || zB || i <= 0) {
                        z = false;
                    } else {
                        long j = c1385NiE.b;
                        if (j <= 0 || jCurrentTimeMillis - j >= 604800000) {
                            z = false;
                        } else {
                            z = true;
                        }
                    }
                }
                objQ = Boolean.valueOf(z);
                c7639sQ.l0(objQ);
            }
            boolean zBooleanValue = ((Boolean) objQ).booleanValue();
            c7639sQ.r(false);
            int iH2 = c8322uy1.h();
            c7639sQ.b0(1754494760);
            boolean zE2 = c7639sQ.e(iH2);
            Object objQ2 = c7639sQ.Q();
            if (zE2 || objQ2 == c6536oI) {
                C1281Mi c1281Mi2 = C1281Mi.a;
                objQ2 = Boolean.valueOf(C1281Mi.e(context).i > 0);
                c7639sQ.l0(objQ2);
            }
            boolean zBooleanValue2 = ((Boolean) objQ2).booleanValue();
            c7639sQ.r(false);
            String strI4 = AbstractC5952m63.i(R.string.settings_core_perm_assistant_title, c7639sQ);
            String strI5 = AbstractC5952m63.i(R.string.settings_core_perm_assistant_desc, c7639sQ);
            boolean z2 = MayaVoiceInteractionService.O;
            boolean zG = T03.g(context);
            C5066io c5066io = new C5066io(zBooleanValue, context, i4);
            if (zBooleanValue) {
                strG = zBooleanValue2 ? AbstractC7896tN0.g(c7639sQ, 1754520173, R.string.shell_assistant_nudge_declined, c7639sQ, false) : AbstractC7896tN0.g(c7639sQ, 1754522729, R.string.shell_assistant_nudge_body, c7639sQ, false);
            } else {
                c7639sQ.b0(-1444492729);
                c7639sQ.r(false);
                strG = null;
            }
            Za3.b(strI4, strI5, zG, "MAYA", c5066io, null, strG, AbstractC5952m63.i(R.string.shell_assistant_nudge_skip, c7639sQ), (!zBooleanValue || zBooleanValue2) ? null : new C7849tB1(context, c8322uy1, i6), c7639sQ, 3072, 32);
            int iH3 = c8322uy1.h();
            c7639sQ.b0(1754549091);
            boolean zE3 = c7639sQ.e(iH3);
            Object objQ3 = c7639sQ.Q();
            if (zE3 || objQ3 == c6536oI) {
                C3626dQ2 c3626dQ2 = C3626dQ2.a;
                Context applicationContext = context.getApplicationContext();
                Set set = C5767lQ2.a;
                C5499kQ2 c5499kQ2C = C3626dQ2.c(applicationContext);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (AbstractC4986iW.d(applicationContext, "android.permission.RECORD_AUDIO") == 0 && C5767lQ2.f(c5499kQ2C.l, jCurrentTimeMillis2, 86400000L)) {
                    enumC4161fQ2 = EnumC4161fQ2.MIC_PERMISSION;
                } else if (C5767lQ2.f(c5499kQ2C.n, jCurrentTimeMillis2, 86400000L)) {
                    enumC4161fQ2 = EnumC4161fQ2.MIC_SILENCED;
                } else {
                    if (C5767lQ2.f(c5499kQ2C.m, jCurrentTimeMillis2, 86400000L)) {
                        enumC4161fQ2 = EnumC4161fQ2.MIC_BUSY;
                    } else {
                        objQ3 = null;
                    }
                    c7639sQ.l0(objQ3);
                }
                objQ3 = enumC4161fQ2;
                c7639sQ.l0(objQ3);
            }
            EnumC4161fQ2 enumC4161fQ3 = (EnumC4161fQ2) objQ3;
            c7639sQ.r(false);
            String strI6 = AbstractC5952m63.i(R.string.settings_core_perm_mic_title, c7639sQ);
            String strI7 = AbstractC5952m63.i(R.string.settings_core_perm_mic_desc, c7639sQ);
            boolean z3 = AbstractC4986iW.d(context, "android.permission.RECORD_AUDIO") == 0;
            BU0 bu0 = (BU0) this.T;
            C8518vh c8518vh = new C8518vh(bu0, 23);
            c7639sQ.b0(1754563521);
            if (enumC4161fQ3 == null) {
                strI = null;
            } else {
                switch (enumC4161fQ3) {
                    case MIC_PERMISSION:
                        i2 = R.string.shell_wake_health_mic_permission;
                        break;
                    case MIC_SILENCED:
                        i2 = R.string.shell_wake_health_mic_silenced;
                        break;
                    case MIC_BUSY:
                        i2 = R.string.shell_wake_health_mic_busy;
                        break;
                    case LEASE:
                        i2 = R.string.shell_wake_health_lease;
                        break;
                    case BATTERY:
                        i2 = R.string.shell_wake_health_battery;
                        break;
                    case AUTOSTART:
                    case SWIPE_KILL:
                        i2 = R.string.shell_wake_health_autostart;
                        break;
                    default:
                        throw new C6288nN();
                }
                strI = AbstractC5952m63.i(i2, c7639sQ);
            }
            c7639sQ.r(false);
            c7639sQ.b0(1754567331);
            if (enumC4161fQ3 == null) {
                strI2 = null;
            } else {
                switch (enumC4161fQ3) {
                    case MIC_PERMISSION:
                        i3 = R.string.shell_wake_health_button_mic;
                        break;
                    case MIC_SILENCED:
                    case MIC_BUSY:
                        i3 = R.string.shell_wake_health_button_listen;
                        break;
                    case LEASE:
                        i3 = R.string.shell_wake_health_button_rearm;
                        break;
                    case BATTERY:
                        i3 = R.string.shell_wake_health_button_battery;
                        break;
                    case AUTOSTART:
                    case SWIPE_KILL:
                        i3 = R.string.shell_wake_health_button_autostart;
                        break;
                    default:
                        throw new C6288nN();
                }
                strI2 = AbstractC5952m63.i(i3, c7639sQ);
            }
            c7639sQ.r(false);
            c7639sQ.b0(1754567026);
            if (strI2 == null) {
                strI2 = AbstractC5952m63.i(R.string.settings_core_perm_fix, c7639sQ);
            }
            String str2 = strI2;
            c7639sQ.r(false);
            Za3.b(strI6, strI7, z3, null, c8518vh, null, strI, str2, enumC4161fQ3 != null ? new TW0(context, enumC4161fQ3, c8322uy1, 15) : null, c7639sQ, 0, 40);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.U;
            C1033Jx2 c1033Jx2 = (C1033Jx2) interfaceC6123mk1.getValue();
            if (c1033Jx2 == null || !c1033Jx2.a) {
                c1033Jx2 = null;
            }
            c7639sQ.b0(1754598831);
            if (c1033Jx2 != null) {
                c7639sQ.b0(635209346);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    objQ4 = new C8250uh(21, c8322uy1);
                    c7639sQ.l0(objQ4);
                }
                c7639sQ.r(false);
                Za3.d(c1033Jx2, (InterfaceC0035Ai0) objQ4, c7639sQ, 48);
            }
            c7639sQ.r(false);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_camera_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_camera_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.CAMERA") == 0, null, new C8518vh(bu0, 24), null, null, null, null, c7639sQ, 0, 488);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_calls_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_calls_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.CALL_PHONE") == 0, null, new C8518vh(bu0, 15), null, null, null, null, c7639sQ, 0, 488);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_location_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_location_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || AbstractC4986iW.d(context, "android.permission.ACCESS_COARSE_LOCATION") == 0, null, new C8518vh(bu0, 16), null, null, null, null, c7639sQ, 0, 488);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_contacts_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_contacts_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0, null, new C8518vh(bu0, 17), null, null, null, null, c7639sQ, 0, 488);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_sms_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_sms_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.SEND_SMS") == 0, null, new C8518vh(bu0, 18), null, null, null, null, c7639sQ, 0, 488);
            String strI8 = AbstractC5952m63.i(R.string.settings_core_perm_gallery_title, c7639sQ);
            String strI9 = AbstractC5952m63.i(R.string.settings_core_perm_gallery_desc, c7639sQ);
            int i8 = Build.VERSION.SDK_INT;
            Za3.b(strI8, strI9, i8 < 33 ? AbstractC4986iW.d(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 : AbstractC4986iW.d(context, "android.permission.READ_MEDIA_IMAGES") == 0, null, new C8518vh(bu0, 19), null, null, null, null, c7639sQ, 0, 488);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_answer_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_answer_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.READ_PHONE_STATE") == 0 && AbstractC4986iW.d(context, "android.permission.ANSWER_PHONE_CALLS") == 0 && AbstractC4986iW.d(context, "android.permission.READ_CALL_LOG") == 0, null, new C8518vh(bu0, 20), null, null, null, null, c7639sQ, 0, 488);
            c7639sQ.b0(1754720179);
            if (i8 >= 31) {
                Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_bluetooth_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_bluetooth_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.BLUETOOTH_CONNECT") == 0, null, new C8518vh(bu0, 21), null, null, null, null, c7639sQ, 0, 488);
            }
            c7639sQ.r(false);
            c7639sQ.b0(1754735733);
            if (i8 >= 33) {
                Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_app_notif_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_app_notif_desc, c7639sQ), AbstractC4986iW.d(context, "android.permission.POST_NOTIFICATIONS") == 0, null, new C8518vh(bu0, 22), null, null, null, null, c7639sQ, 0, 488);
            }
            c7639sQ.r(false);
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            boolean zA = C7324rE0.A(context);
            c7639sQ.b0(1754766744);
            Object objQ5 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ5 == c6536oI) {
                objQ5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ5);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ5;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C7581sB1(null, interfaceC6123mk2, context), Integer.valueOf(c8322uy1.h()));
            String strI10 = AbstractC5952m63.i(R.string.settings_core_perm_notif_access_title, c7639sQ);
            String strI11 = AbstractC5952m63.i(R.string.settings_core_perm_notif_access_desc, c7639sQ);
            DV0 dv0 = new DV0(context, 23);
            c7639sQ.b0(1754797655);
            String strJ2 = ((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? AbstractC5952m63.j(R.string.settings_core_perm_notif_broken, new Object[]{AbstractC5952m63.i(R.string.settings_core_perm_repair, c7639sQ)}, c7639sQ) : null;
            c7639sQ.r(false);
            Za3.b(strI10, strI11, zA, null, dv0, null, strJ2, AbstractC5952m63.i(R.string.settings_core_perm_repair, c7639sQ), new C7849tB1(context, c8322uy1, i5), c7639sQ, 0, 40);
            C3775e c3775e = C3775e.a;
            EnumC6721p enumC6721pL = C3775e.l(context);
            int iOrdinal = enumC6721pL.ordinal();
            if (iOrdinal != 1) {
                str = iOrdinal != 2 ? "For WhatsApp/YouTube control and screen reading (enable 'Maya' in the list)." : "Switched on, but Android isn't running it — Maya can't tap or read the screen until it's restarted.";
            } else {
                str = "Reconnecting…";
            }
            String str3 = str;
            EnumC6721p enumC6721p = EnumC6721p.O;
            EnumC6721p enumC6721p2 = EnumC6721p.P;
            Za3.b("Accessibility service", str3, enumC6721pL == enumC6721p || enumC6721pL == enumC6721p2, enumC6721pL == enumC6721p2 ? "Connecting" : "Granted", new C7849tB1(context, c8322uy1, 1), null, enumC6721pL == EnumC6721p.Q ? "Open Accessibility > Maya and turn it OFF, then ON again — that's the only thing that revives it. The Accessibility page says why it stopped." : null, "Open page", (InterfaceC0035Ai0) this.Q, c7639sQ, 12582918, 32);
            c7639sQ.b0(1754879288);
            Object objQ6 = c7639sQ.Q();
            if (objQ6 == c6536oI) {
                objQ6 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ6);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ6;
            c7639sQ.r(false);
            String strI12 = AbstractC5952m63.i(R.string.settings_core_perm_battery_title, c7639sQ);
            String strI13 = AbstractC5952m63.i(R.string.settings_core_perm_battery_desc, c7639sQ);
            boolean zIsIgnoringBatteryOptimizations = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
            String strI14 = AbstractC5952m63.i(R.string.settings_core_perm_battery_exempt, c7639sQ);
            C1833Rq c1833Rq = new C1833Rq(15, interfaceC6123mk3, context);
            c7639sQ.b0(1754908437);
            String strI15 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? AbstractC5952m63.i(R.string.settings_core_perm_battery_missing, c7639sQ) : null;
            c7639sQ.r(false);
            Za3.b(strI12, strI13, zIsIgnoringBatteryOptimizations, strI14, c1833Rq, null, strI15, null, null, c7639sQ, 100663296, 160);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_overlay_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_overlay_desc, c7639sQ), Settings.canDrawOverlays(context), null, new DV0(context, 24), null, null, null, null, c7639sQ, 0, 488);
            int iH4 = c8322uy1.h();
            c7639sQ.b0(1754936858);
            boolean zE4 = c7639sQ.e(iH4);
            Object objQ7 = c7639sQ.Q();
            EnumC8012to enumC8012to = EnumC8012to.R;
            if (zE4 || objQ7 == c6536oI) {
                try {
                    nu1 = AbstractC8280uo.c(context);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = enumC8012to;
                }
                objQ7 = (EnumC8012to) nu1;
                c7639sQ.l0(objQ7);
            }
            EnumC8012to enumC8012to2 = (EnumC8012to) objQ7;
            c7639sQ.r(false);
            c7639sQ.b0(1754942540);
            if (enumC8012to2 != EnumC8012to.O) {
                c7639sQ.b0(1754944152);
                Object objQ8 = c7639sQ.Q();
                if (objQ8 == c6536oI) {
                    objQ8 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objQ8);
                }
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ8;
                c7639sQ.r(false);
                String strI16 = AbstractC5952m63.i(R.string.settings_core_perm_bg_title, c7639sQ);
                int iOrdinal2 = enumC8012to2.ordinal();
                if (iOrdinal2 == 2) {
                    c7639sQ.b0(1754952670);
                    strJ = AbstractC5952m63.j(R.string.settings_core_perm_bg_denied, new Object[]{AbstractC5952m63.i(R.string.settings_core_perm_grant, c7639sQ)}, c7639sQ);
                    c7639sQ.r(false);
                } else if (iOrdinal2 != 3) {
                    strJ = AbstractC7896tN0.g(c7639sQ, 1754962732, R.string.settings_core_perm_bg_allowed, c7639sQ, false);
                } else {
                    c7639sQ.b0(1754958495);
                    strJ = AbstractC5952m63.j(R.string.settings_core_perm_bg_unknown, new Object[]{AbstractC5952m63.i(R.string.settings_core_perm_check, c7639sQ)}, c7639sQ);
                    c7639sQ.r(false);
                }
                boolean z4 = enumC8012to2 == EnumC8012to.P;
                String strG2 = enumC8012to2 == enumC8012to ? AbstractC7896tN0.g(c7639sQ, 1754969735, R.string.settings_core_perm_check, c7639sQ, false) : AbstractC7896tN0.g(c7639sQ, 1754971495, R.string.settings_core_perm_grant, c7639sQ, false);
                c7639sQ.b0(1754977075);
                String strI17 = ((Boolean) interfaceC6123mk4.getValue()).booleanValue() ? AbstractC5952m63.i(R.string.settings_core_perm_bg_missing, c7639sQ) : null;
                c7639sQ.r(false);
                Za3.b(strI16, strJ, z4, null, new C1833Rq(16, interfaceC6123mk4, context), strG2, strI17, null, null, c7639sQ, 100663296, 136);
            }
            c7639sQ.r(false);
            Za3.b(AbstractC5952m63.i(R.string.settings_core_perm_capture_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_perm_capture_desc, c7639sQ), false, AbstractC5952m63.i(R.string.settings_core_perm_capture_test_grant, c7639sQ), new C8117uB1(nm, context, (BU0) this.V), null, null, null, null, c7639sQ, 384, 480);
            C1033Jx2 c1033Jx3 = (C1033Jx2) interfaceC6123mk1.getValue();
            C1033Jx2 c1033Jx4 = (c1033Jx3 == null || !(c1033Jx3.a ^ true)) ? null : c1033Jx3;
            if (c1033Jx4 != null) {
                c7639sQ.b0(635622370);
                Object objQ9 = c7639sQ.Q();
                if (objQ9 == c6536oI) {
                    objQ9 = new C8250uh(20, c8322uy1);
                    c7639sQ.l0(objQ9);
                }
                c7639sQ.r(false);
                Za3.d(c1033Jx4, (InterfaceC0035Ai0) objQ9, c7639sQ, 48);
            }
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C6536oI c6536oI;
        C7639sQ c7639sQ;
        boolean z;
        C3315cG c3315cG;
        C6986pz0 c6986pz0;
        InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ2.g(interfaceC3385cX1) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.S;
            boolean z2 = ((IF) interfaceC2232Vl2.getValue()).a || ((IF) interfaceC2232Vl2.getValue()).b;
            c7639sQ2.b0(-1862938877);
            C3315cG c3315cG2 = (C3315cG) this.Q;
            boolean zA = c3315cG2.a();
            C6536oI c6536oI2 = C6300nQ.a;
            if (zA) {
                FW1 fw1 = (FW1) this.R;
                boolean z3 = !(fw1 != null && fw1.c());
                c7639sQ2.b0(-1862932614);
                boolean z4 = c3315cG2.l;
                WU wu = (WU) this.T;
                if (z3) {
                    c3315cG = c3315cG2;
                    z = false;
                    c7639sQ = c7639sQ2;
                    AbstractC7956tb3.b(interfaceC3385cX1, AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.toolsui_proom_act_maya, c7639sQ2), new JB((C3639dU) wu, 16), (!z4 || c3315cG2.v || z2) ? false : true, AbstractC4532go0.v, c7639sQ, (i & 14) | 196608, 0);
                } else {
                    c3315cG = c3315cG2;
                    c7639sQ = c7639sQ2;
                    z = false;
                }
                c7639sQ.r(z);
                c7639sQ.b0(-1862924161);
                if (z3) {
                    AbstractC7956tb3.b(interfaceC3385cX1, AbstractC9058xh3.a(), AbstractC5952m63.i(R.string.toolsui_proom_act_suggest, c7639sQ), new JB((C3639dU) wu, 17), (!z4 || z2) ? z : true, null, c7639sQ, i & 14, 16);
                }
                c7639sQ.r(z);
                C6986pz0 c6986pz1 = AbstractC3409cc3.b;
                if (c6986pz1 != null) {
                    c6986pz0 = c6986pz1;
                } else {
                    C6450nz0 c6450nz0 = new C6450nz0("Rounded.Handshake", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i2 = ZJ2.a;
                    C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(16.48f, 10.41f);
                    c0724Gy1C.d(-0.39f, 0.39f, -1.04f, 0.39f, -1.43f, 0.0f);
                    c0724Gy1C.h(-4.47f, -4.46f);
                    c0724Gy1C.h(-7.05f, 7.04f);
                    c0724Gy1C.h(-0.66f, -0.63f);
                    c0724Gy1C.d(-1.17f, -1.17f, -1.17f, -3.07f, 0.0f, -4.24f);
                    c0724Gy1C.h(4.24f, -4.24f);
                    c0724Gy1C.d(1.17f, -1.17f, 3.07f, -1.17f, 4.24f, 0.0f);
                    c0724Gy1C.g(16.48f, 9.0f);
                    c0724Gy1C.c(16.87f, 9.39f, 16.87f, 10.02f, 16.48f, 10.41f);
                    c0724Gy1C.b();
                    c0724Gy1C.i(17.18f, 8.29f);
                    c0724Gy1C.d(0.78f, 0.78f, 0.78f, 2.05f, 0.0f, 2.83f);
                    c0724Gy1C.d(-1.27f, 1.27f, -2.61f, 0.22f, -2.83f, 0.0f);
                    c0724Gy1C.h(-3.76f, -3.76f);
                    c0724Gy1C.h(-5.57f, 5.57f);
                    c0724Gy1C.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1C.d(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
                    c0724Gy1C.h(4.62f, -4.62f);
                    c0724Gy1C.h(0.71f, 0.71f);
                    c0724Gy1C.h(-4.62f, 4.62f);
                    c0724Gy1C.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1C.d(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
                    c0724Gy1C.h(4.62f, -4.62f);
                    c0724Gy1C.h(0.71f, 0.71f);
                    c0724Gy1C.h(-4.62f, 4.62f);
                    c0724Gy1C.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1C.d(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    c0724Gy1C.h(4.62f, -4.62f);
                    c0724Gy1C.h(0.71f, 0.71f);
                    c0724Gy1C.h(-4.62f, 4.62f);
                    c0724Gy1C.d(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    c0724Gy1C.d(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    c0724Gy1C.h(8.32f, -8.34f);
                    c0724Gy1C.d(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
                    c0724Gy1C.h(-4.24f, -4.24f);
                    c0724Gy1C.d(-1.15f, -1.15f, -3.01f, -1.17f, -4.18f, -0.06f);
                    c0724Gy1C.g(17.18f, 8.29f);
                    c0724Gy1C.b();
                    C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    C6986pz0 c6986pz0B = c6450nz0.b();
                    AbstractC3409cc3.b = c6986pz0B;
                    c6986pz0 = c6986pz0B;
                }
                int i3 = i & 14;
                AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0, AbstractC5952m63.i(R.string.toolsui_proom_act_draw, c7639sQ), new JB((C3639dU) wu, 18), c3315cG.r == 1 ? true : z, null, c7639sQ, i3, 16);
                C6986pz0 c6986pz0R = AbstractC6726p03.r();
                String strI = AbstractC5952m63.i(R.string.toolsui_proom_act_resign, c7639sQ);
                c7639sQ.b0(-1862907947);
                Object objQ = c7639sQ.Q();
                c6536oI = c6536oI2;
                if (objQ == c6536oI) {
                    objQ = new O91((InterfaceC6123mk1) this.U, 19);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(z);
                AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0R, strI, (InterfaceC0035Ai0) objQ, false, AbstractC4532go0.w, c7639sQ, i3 | 199680, 8);
            } else {
                c6536oI = c6536oI2;
                c7639sQ = c7639sQ2;
                interfaceC3385cX1 = interfaceC3385cX1;
                z = false;
            }
            c7639sQ.r(z);
            C6986pz0 c6986pz0M = AbstractC6726p03.m();
            String strI2 = AbstractC5952m63.i(R.string.toolsui_proom_act_chat, c7639sQ);
            c7639sQ.b0(-1862903152);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new O91((InterfaceC6123mk1) this.V, 20);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(z);
            AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0M, strI2, (InterfaceC0035Ai0) objQ2, false, null, c7639sQ, (i & 14) | 3072, 24);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_core_personal_yt_channel, c7639sQ));
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
            String str = (String) interfaceC6123mk1.getValue();
            C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            C3639dU c3639dU = (C3639dU) ((WU) this.R);
            S72 s72 = (S72) this.S;
            IH.i(str, new G3(19, c3639dU, interfaceC6123mk1, s72), interfaceC3170bi1D, false, false, null, null, AbstractC7635sP.g, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 12583296, 12582912, 0, 1965944);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ, R.string.settings_core_personal_yt_key, c7639sQ));
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.T;
            String str2 = (String) interfaceC6123mk2.getValue();
            c7639sQ.b0(-757565208);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.U;
            if (objQ == c6536oI) {
                objQ = new C6201n3(interfaceC6123mk2, interfaceC6123mk3, 18);
                c7639sQ.l0(objQ);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ;
            c7639sQ.r(false);
            String strI = AbstractC5952m63.i(R.string.settings_core_personal_yt_key_hint, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.V;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk4.getValue()).booleanValue();
            c7639sQ.b0(-757553574);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C9176y82(interfaceC6123mk4, 3);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC4510gi3.e(str2, interfaceC0139Bi0, strI, zBooleanValue, (InterfaceC0035Ai0) objQ2, c7639sQ, 24624);
            AbstractC4510gi3.d(((Boolean) AbstractC6494o8.s(c2527Yh1, 10, c7639sQ, interfaceC6123mk3)).booleanValue(), false, null, new C8908x82(1, interfaceC6123mk2, interfaceC6123mk3, s72), c7639sQ, 0, 6);
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        String strQ;
        boolean z4;
        boolean z5;
        int i = 11;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        C6536oI c6536oI = C6300nQ.a;
        UG2 ug2 = UG2.a;
        Object obj4 = this.V;
        Object obj5 = this.S;
        Object obj6 = this.R;
        Object obj7 = this.U;
        Object obj8 = this.T;
        Object obj9 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.i(Gh3.a(), AbstractC5952m63.i(R.string.settings_core_advanced_guardian_title, c7639sQ), (InterfaceC0035Ai0) obj9, null, AbstractC5952m63.i(R.string.settings_core_advanced_guardian_sub, c7639sQ), null, 0L, false, "page.guardian", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.H(), AbstractC5952m63.i(R.string.settings_core_advanced_faces_title, c7639sQ), (InterfaceC0035Ai0) obj6, null, AbstractC5952m63.i(R.string.settings_core_advanced_faces_sub, c7639sQ), null, 0L, false, "page.faces", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.A(), AbstractC5952m63.i(R.string.settings_core_advanced_sos_title, c7639sQ), (InterfaceC0035Ai0) obj5, null, AbstractC5952m63.i(R.string.settings_core_advanced_sos_sub, c7639sQ), null, 0L, false, "page.sos", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC6726p03.y0(), AbstractC5952m63.i(R.string.settings_core_advanced_touch_guard_title, c7639sQ), (InterfaceC0035Ai0) obj8, null, AbstractC5952m63.i(R.string.settings_core_advanced_touch_guard_sub, c7639sQ), null, 0L, false, "page.touch_guard", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_core_advanced_screen_lock_title, c7639sQ), (InterfaceC0035Ai0) obj7, null, AbstractC5952m63.i(R.string.settings_core_advanced_screen_lock_sub, c7639sQ), null, 0L, false, "page.screen_lock", c7639sQ, 100663296, 232);
                    AbstractC2904ai3.i(Gh3.a(), AbstractC5952m63.i(R.string.settings_core_advanced_permissions_title, c7639sQ), (InterfaceC0035Ai0) obj4, null, AbstractC5952m63.i(R.string.settings_core_advanced_permissions_sub, c7639sQ), null, 0L, false, "page.permissions", c7639sQ, 113246208, 104);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj9;
                    MD1.b(((Boolean) interfaceC6123mk1.getValue()).booleanValue(), new C3945ed((C3639dU) ((WU) obj6), (InterfaceC6123mk1) obj9, (Context) obj5, (Context) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj4, 2), false, c7639sQ2, 0);
                    boolean z6 = !((Boolean) AbstractC6494o8.s(c2527Yh1, 10, c7639sQ2, interfaceC6123mk1)).booleanValue();
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ2.b0(-187599844);
                    Object objQ = c7639sQ2.Q();
                    if (objQ == c6536oI) {
                        objQ = new r((InterfaceC6123mk1) obj7, 17);
                        c7639sQ2.l0(objQ);
                    }
                    c7639sQ2.r(false);
                    IH.g((InterfaceC0035Ai0) objQ, interfaceC3170bi1D, z6, null, null, null, null, null, null, TN.d, c7639sQ2, 805306422, 504);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj9;
                    boolean z7 = ((Integer) interfaceC6123mk2.getValue()) == null;
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(new C8518vh((BU0) obj6, 2), d.d(c2527Yh1, 1.0f), z7, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ3, 14), null, null, null, null, ZF2.m(981023349, c7639sQ3, new C3698dh(interfaceC6123mk2, 2)), c7639sQ3, 805306416, 488);
                    if (((Integer) AbstractC6494o8.s(c2527Yh1, 10, c7639sQ3, interfaceC6123mk2)) == null) {
                        f = 1.0f;
                        z = true;
                    } else {
                        f = 1.0f;
                        z = false;
                    }
                    IH.g(new C0474Eo((C3639dU) ((WU) obj5), (InterfaceC6123mk1) obj9, (Context) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj4), d.d(c2527Yh1, f), z, null, null, null, null, null, null, XN.a, c7639sQ3, 805306416, 504);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj5;
                    String str = (String) interfaceC6123mk3.getValue();
                    c7639sQ4.b0(-685763307);
                    Object objQ2 = c7639sQ4.Q();
                    Object obj10 = objQ2;
                    if (objQ2 == c6536oI) {
                        C7540s3 c7540s3 = new C7540s3(interfaceC6123mk3, 22);
                        c7639sQ4.l0(c7540s3);
                        obj10 = c7540s3;
                    }
                    c7639sQ4.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    JN jn = AbstractC6292nO.a;
                    JN jn2 = AbstractC6292nO.b;
                    C4506gi.a.a();
                    IH.i(str, (InterfaceC0139Bi0) obj10, interfaceC3170bi1D2, false, false, null, null, jn, jn2, null, null, null, null, false, null, null, null, true, 0, 0, RW1.b(C4506gi.b().P * 20), AbstractC2904ai3.n(c7639sQ4), c7639sQ4, 113246640, 12582912, 0, 917112);
                    InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(AbstractC9355yo2.f(c2527Yh1, AbstractC7156qc1.c, c7639sQ4, c2527Yh1, 1.0f), AbstractC9058xh3.c(0, c7639sQ4, 0, 1));
                    Ki3 ki3 = AbstractC8255ui.a;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC7156qc1.b), C8289uq0.X, c7639sQ4, 6);
                    int i2 = c7639sQ4.P;
                    AB1 ab1N = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD0);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ4, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ4, i2, mp);
                    }
                    Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C);
                    String strI = AbstractC5952m63.i(R.string.shell_conn_all, c7639sQ4);
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj8;
                    boolean z8 = ((EnumC4162fR) interfaceC6123mk4.getValue()) == null;
                    c7639sQ4.b0(-421432711);
                    Object objQ3 = c7639sQ4.Q();
                    Object obj11 = objQ3;
                    if (objQ3 == c6536oI) {
                        C7879tJ c7879tJ = new C7879tJ(interfaceC6123mk4, 6);
                        c7639sQ4.l0(c7879tJ);
                        obj11 = c7879tJ;
                    }
                    c7639sQ4.r(false);
                    AbstractC5312ji3.j(strI, z8, (InterfaceC0035Ai0) obj11, c7639sQ4, 384);
                    c7639sQ4.b0(-421430573);
                    List list = AbstractC3894eR.a;
                    EnumC4162fR[] enumC4162fRArrValues = EnumC4162fR.values();
                    ArrayList<EnumC4162fR> arrayList = new ArrayList();
                    for (EnumC4162fR enumC4162fR : enumC4162fRArrValues) {
                        List list2 = AbstractC3894eR.a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((C8715wR) it.next()).c == enumC4162fR) {
                                    arrayList.add(enumC4162fR);
                                }
                                break;
                            }
                        }
                    }
                    for (EnumC4162fR enumC4162fR2 : arrayList) {
                        String str2 = enumC4162fR2.O;
                        boolean z9 = ((EnumC4162fR) interfaceC6123mk4.getValue()) == enumC4162fR2;
                        c7639sQ4.b0(756825274);
                        boolean zG = c7639sQ4.g(enumC4162fR2);
                        Object objQ4 = c7639sQ4.Q();
                        if (zG || objQ4 == c6536oI) {
                            objQ4 = new D1(22, enumC4162fR2, interfaceC6123mk4);
                            c7639sQ4.l0(objQ4);
                        }
                        c7639sQ4.r(false);
                        AbstractC5312ji3.j(str2, z9, (InterfaceC0035Ai0) objQ4, c7639sQ4, 0);
                    }
                    c7639sQ4.r(false);
                    c7639sQ4.r(true);
                    c7639sQ4.b0(-685730637);
                    List list3 = (List) obj9;
                    InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj4;
                    C8179uR c8179uR = (C8179uR) obj7;
                    if (!list3.isEmpty()) {
                        z2 = false;
                        AbstractC2904ai3.g(PU1.d(c2527Yh1, AbstractC7156qc1.f, c7639sQ4, R.string.shell_conn_group_connected, c7639sQ4), null, ZF2.m(-13873062, c7639sQ4, new KR((ArrayList) list3, c8179uR, interfaceC6123mk5, false ? 1 : 0)), c7639sQ4, 384);
                    } else {
                        z2 = false;
                    }
                    c7639sQ4.r(z2);
                    float f2 = AbstractC7156qc1.f;
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f2));
                    List list4 = (List) obj6;
                    if (list4.isEmpty() && list3.isEmpty()) {
                        c7639sQ4.b0(217766404);
                        A03.d(AbstractC5952m63.j(R.string.shell_conn_no_match, new Object[]{(String) interfaceC6123mk3.getValue()}, c7639sQ4), null, null, c7639sQ4, 0);
                        c7639sQ4.r(false);
                    } else if (!list4.isEmpty()) {
                        c7639sQ4.b0(217901347);
                        AbstractC2904ai3.g(AbstractC5952m63.i(list3.isEmpty() ? R.string.shell_conn_group_connectors : R.string.shell_conn_group_available, c7639sQ4), null, ZF2.m(1172736314, c7639sQ4, new KR((ArrayList) list4, c8179uR, interfaceC6123mk5, 1)), c7639sQ4, 384);
                        c7639sQ4.r(false);
                    } else {
                        c7639sQ4.b0(218447195);
                        c7639sQ4.r(false);
                    }
                    AbstractC2904ai3.a(PU1.d(c2527Yh1, f2, c7639sQ4, R.string.shell_conn_privacy_note, c7639sQ4), null, EnumC4567gx.O, c7639sQ4, 384, 2);
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, f2));
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                    return ug2;
                }
                String strI2 = AbstractC5952m63.i(R.string.settings_safety_docs_intro, c7639sQ5);
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ5, 0, 0, 65530);
                float f3 = 16;
                AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f3));
                c7639sQ5.b0(-1167028486);
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj9;
                if (((List) interfaceC6123mk6.getValue()).isEmpty()) {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_docs_empty, c7639sQ5);
                    c4506gi.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ5, 0, 0, 65530);
                    c7639sQ5.r(false);
                    return ug2;
                }
                Iterator it2 = ((List) AbstractC6494o8.h(c7639sQ5, false, -1167015890, interfaceC6123mk6)).iterator();
                while (it2.hasNext()) {
                    File file = (File) it2.next();
                    C4506gi.a.a();
                    Object obj12 = obj4;
                    Context context = (Context) obj6;
                    T00 t00 = (T00) obj5;
                    IH.f(a.e(androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), false, null, null, new C7263r10(context, t00, file, 0), 7), RW1.b(f3), AbstractC6642og3.b(C4506gi.c().h, c7639sQ5), null, null, ZF2.m(2083118374, c7639sQ5, new C3261c4(file, t00, context, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj7)), c7639sQ5, 196608, 24);
                    it2 = it2;
                    obj4 = obj12;
                }
                Object obj13 = obj4;
                c7639sQ5.r(false);
                File file2 = (File) ((InterfaceC6123mk1) obj8).getValue();
                c7639sQ5.b0(-1166869183);
                if (file2 != null) {
                    String absolutePath = file2.getAbsolutePath();
                    c7639sQ5.b0(1454579058);
                    boolean zG2 = c7639sQ5.g(absolutePath);
                    Object objQ5 = c7639sQ5.Q();
                    if (zG2 || objQ5 == c6536oI) {
                        objQ5 = T03.h(AbstractC5868ln2.o0(file2.getName(), "."), H53.Y);
                        c7639sQ5.l0(objQ5);
                    }
                    InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ5;
                    Object objI = AbstractC9355yo2.i(1454584284, c7639sQ5, false);
                    InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj8;
                    if (objI == c6536oI) {
                        objI = new C7879tJ(interfaceC6123mk8, 8);
                        c7639sQ5.l0(objI);
                    }
                    c7639sQ5.r(false);
                    Q93.a((InterfaceC0035Ai0) objI, ZF2.m(184521172, c7639sQ5, new C3945ed((T00) obj5, file2, (Context) obj6, interfaceC6123mk7, interfaceC6123mk8, (C8322uy1) obj13, 4)), null, ZF2.m(314385750, c7639sQ5, new C7808t3(interfaceC6123mk8, 11)), null, AbstractC7363rO.f, ZF2.m(-1638301031, c7639sQ5, new S8(10, interfaceC6123mk7, file2)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ5, 1772598, 0, 16276);
                }
                c7639sQ5.r(false);
                InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) obj7;
                File file3 = (File) interfaceC6123mk9.getValue();
                if (file3 == null) {
                    return ug2;
                }
                c7639sQ5.b0(1454648225);
                Object objQ6 = c7639sQ5.Q();
                if (objQ6 == c6536oI) {
                    objQ6 = new C7879tJ(interfaceC6123mk9, 10);
                    c7639sQ5.l0(objQ6);
                }
                c7639sQ5.r(false);
                int i3 = 12;
                Q93.a((InterfaceC0035Ai0) objQ6, ZF2.m(113269707, c7639sQ5, new Z6((T00) obj5, file3, interfaceC6123mk9, (C8322uy1) obj13, 6)), null, ZF2.m(359077581, c7639sQ5, new C7808t3(interfaceC6123mk9, i3)), null, AbstractC7363rO.i, ZF2.m(727789392, c7639sQ5, new K(file3, i3)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ5, 1772598, 0, 16276);
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    List list5 = (List) ((InterfaceC6123mk1) obj9).getValue();
                    if (list5 == null) {
                        c7639sQ6.b0(-178257561);
                        String strI4 = AbstractC5952m63.i(R.string.settings_safety_common_loading, c7639sQ6);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ6, 0, 0, 65530);
                        c7639sQ6.r(false);
                    } else if (list5.isEmpty()) {
                        c7639sQ6.b0(-1114123764);
                        AbstractC4743hb3.b(d.d(c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC7899tO.a, c7639sQ6, 12582918, 126);
                        c7639sQ6.r(false);
                    } else {
                        c7639sQ6.b0(-177679287);
                        c7639sQ6.b0(-1114109743);
                        for (Iterator it3 = list5.iterator(); it3.hasNext(); it3 = it3) {
                            C8124uD0 c8124uD0 = (C8124uD0) it3.next();
                            c7639sQ6.b0(1585556908);
                            boolean zG3 = c7639sQ6.g(c8124uD0);
                            Object objQ7 = c7639sQ6.Q();
                            if (zG3 || objQ7 == c6536oI) {
                                objQ7 = new D1(27, c8124uD0, (InterfaceC6123mk1) obj6);
                                c7639sQ6.l0(objQ7);
                            }
                            c7639sQ6.r(false);
                            AbstractC8368v73.c(c8124uD0, (InterfaceC0035Ai0) objQ7, new C8637w8((C3639dU) ((WU) obj5), (Context) obj8, c8124uD0, (C8322uy1) obj7), c7639sQ6, 0);
                            AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 8));
                        }
                        Object objI2 = AbstractC9355yo2.i(-1114096135, c7639sQ6, false);
                        Object obj14 = objI2;
                        if (objI2 == c6536oI) {
                            C7879tJ c7879tJ2 = new C7879tJ((InterfaceC6123mk1) obj4, 13);
                            c7639sQ6.l0(c7879tJ2);
                            obj14 = c7879tJ2;
                        }
                        c7639sQ6.r(false);
                        AbstractC6905pf3.c((InterfaceC0035Ai0) obj14, null, false, null, null, null, null, null, null, AbstractC7899tO.b, c7639sQ6, 805306374, 510);
                        c7639sQ6.r(false);
                    }
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 24));
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    c7639sQ7.b0(-1293302110);
                    if (((C5777lT0) obj9).c) {
                        z3 = false;
                        AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_proom_rules_end, c7639sQ7), false, c7639sQ7, 0, 2);
                    } else {
                        z3 = false;
                    }
                    c7639sQ7.r(z3);
                    C6045mT0 c6045mT0 = (C6045mT0) obj6;
                    if (!c6045mT0.c() && c6045mT0.q == null && (!c6045mT0.a() || c6045mT0.u.isEmpty())) {
                        ZB0 zb0O = AbstractC9316yf3.o(0, ((FT0) obj5).a);
                        ArrayList arrayList2 = new ArrayList();
                        YB0 it4 = zb0O.iterator();
                        while (it4.Q) {
                            Object next = it4.next();
                            if (((Number) next).intValue() != c6045mT0.d) {
                                arrayList2.add(next);
                            }
                        }
                        boolean zA = c6045mT0.a();
                        Set set = c6045mT0.y;
                        String strQ2 = (String) obj8;
                        List list6 = (List) obj7;
                        if (zA) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj15 : arrayList2) {
                                if (!set.contains(Integer.valueOf(((Number) obj15).intValue()))) {
                                    arrayList3.add(obj15);
                                }
                            }
                            strQ = AbstractC6552oM.Q(arrayList3, ", ", null, null, new C2393Xa(26, (ArrayList) list6), 30);
                        } else {
                            strQ = strQ2;
                        }
                        if (c6045mT0.a()) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj16 : arrayList2) {
                                if (set.contains(Integer.valueOf(((Number) obj16).intValue()))) {
                                    arrayList4.add(obj16);
                                }
                            }
                            strQ2 = AbstractC6552oM.Q(arrayList4, ", ", null, null, new C2393Xa(25, (ArrayList) list6), 30);
                        }
                        if (c6045mT0.o) {
                            c7639sQ7.b0(-1293280157);
                            AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_waiting, new Object[]{strQ}, c7639sQ7), false, c7639sQ7, 0, 2);
                            c7639sQ7.r(false);
                        } else {
                            c7639sQ7.b0(-1436875754);
                            c7639sQ7.b0(-1293276304);
                            if (c6045mT0.p) {
                                z4 = false;
                                AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_rematch_them, new Object[]{strQ2}, c7639sQ7), false, c7639sQ7, 0, 2);
                            } else {
                                z4 = false;
                            }
                            c7639sQ7.r(z4);
                            AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_proom_rematch, c7639sQ7), new JB((C3639dU) ((WU) obj4), 6), null, AbstractC6726p03.k0(), false, c7639sQ7, 0, 20);
                            c7639sQ7.r(false);
                        }
                    }
                }
                return ug2;
            case 7:
                return c(obj, obj2, obj3);
            case 8:
                return e(obj, obj2, obj3);
            case 9:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_optional_search_note, c7639sQ8), null, EnumC4567gx.O, c7639sQ8, 384, 2);
                    float f4 = 10;
                    AbstractC4857i13.a(c7639sQ8, d.f(c2527Yh1, f4));
                    InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) obj9;
                    String str3 = (String) interfaceC6123mk10.getValue();
                    c7639sQ8.b0(234890637);
                    Object objQ8 = c7639sQ8.Q();
                    InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) obj6;
                    if (objQ8 == c6536oI) {
                        objQ8 = new C6201n3(interfaceC6123mk10, interfaceC6123mk11, 15);
                        c7639sQ8.l0(objQ8);
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ8;
                    c7639sQ8.r(false);
                    String strI5 = AbstractC5952m63.i(R.string.settings_core_optional_tavily_hint, c7639sQ8);
                    InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) obj5;
                    boolean zH = AbstractC4510gi3.h(interfaceC6123mk12);
                    c7639sQ8.b0(234897090);
                    Object objQ9 = c7639sQ8.Q();
                    if (objQ9 == c6536oI) {
                        objQ9 = new O91(interfaceC6123mk12, 29);
                        c7639sQ8.l0(objQ9);
                    }
                    c7639sQ8.r(false);
                    AbstractC4510gi3.e(str3, interfaceC0139Bi0, strI5, zH, (InterfaceC0035Ai0) objQ9, c7639sQ8, 24624);
                    float f5 = 8;
                    AbstractC4857i13.a(c7639sQ8, d.f(c2527Yh1, f5));
                    InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) obj8;
                    String str4 = (String) interfaceC6123mk13.getValue();
                    c7639sQ8.b0(234902732);
                    Object objQ10 = c7639sQ8.Q();
                    if (objQ10 == c6536oI) {
                        objQ10 = new C6201n3(interfaceC6123mk13, interfaceC6123mk11, 16);
                        c7639sQ8.l0(objQ10);
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ10;
                    c7639sQ8.r(false);
                    String strI6 = AbstractC5952m63.i(R.string.settings_core_optional_brave_hint, c7639sQ8);
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk12.getValue()).booleanValue();
                    c7639sQ8.b0(234909122);
                    Object objQ11 = c7639sQ8.Q();
                    if (objQ11 == c6536oI) {
                        z5 = false;
                        objQ11 = new C9176y82(interfaceC6123mk12, false ? 1 : 0);
                        c7639sQ8.l0(objQ11);
                    } else {
                        z5 = false;
                    }
                    c7639sQ8.r(z5);
                    AbstractC4510gi3.e(str4, interfaceC0139Bi1, strI6, zBooleanValue, (InterfaceC0035Ai0) objQ11, c7639sQ8, 24624);
                    AbstractC4857i13.a(c7639sQ8, d.f(c2527Yh1, f5));
                    InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) obj7;
                    String str5 = (String) interfaceC6123mk14.getValue();
                    c7639sQ8.b0(234914731);
                    Object objQ12 = c7639sQ8.Q();
                    if (objQ12 == c6536oI) {
                        objQ12 = new C6201n3(interfaceC6123mk14, interfaceC6123mk11, 17);
                        c7639sQ8.l0(objQ12);
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi2 = (InterfaceC0139Bi0) objQ12;
                    c7639sQ8.r(false);
                    String strI7 = AbstractC5952m63.i(R.string.settings_core_optional_serp_hint, c7639sQ8);
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk12.getValue()).booleanValue();
                    c7639sQ8.b0(234921058);
                    Object objQ13 = c7639sQ8.Q();
                    if (objQ13 == c6536oI) {
                        objQ13 = new C9176y82(interfaceC6123mk12, 1);
                        c7639sQ8.l0(objQ13);
                    }
                    c7639sQ8.r(false);
                    AbstractC4510gi3.e(str5, interfaceC0139Bi2, strI7, zBooleanValue2, (InterfaceC0035Ai0) objQ13, c7639sQ8, 24624);
                    AbstractC4510gi3.d(((Boolean) AbstractC6494o8.s(c2527Yh1, f4, c7639sQ8, interfaceC6123mk11)).booleanValue(), false, null, new C2397Xb((S72) obj4, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj6, 19), c7639sQ8, 0, 6);
                }
                return ug2;
            case 10:
                return f(obj, obj2, obj3);
            case 11:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    for (C0369Dn2 c0369Dn2 : AbstractC0473En2.a) {
                        JN jnM = ZF2.m(-483752814, c7639sQ9, new C9009xX1(c0369Dn2, i));
                        c7639sQ9.b0(-1630584113);
                        boolean zG4 = c7639sQ9.g(c0369Dn2);
                        Object objQ14 = c7639sQ9.Q();
                        if (zG4 || objQ14 == c6536oI) {
                            objQ14 = new FR(16, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj4, c0369Dn2, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj7);
                            c7639sQ9.l0(objQ14);
                        }
                        c7639sQ9.r(false);
                        AbstractC0630Gb.b(jnM, (InterfaceC0035Ai0) objQ14, null, null, null, false, null, null, null, c7639sQ9, 6, 508);
                        i = 11;
                    }
                }
                return ug2;
            default:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    c7639sQ10.b0(756919794);
                    Float f6 = (Float) obj9;
                    boolean zG5 = c7639sQ10.g(f6);
                    Object objQ15 = c7639sQ10.Q();
                    if (zG5 || objQ15 == c6536oI) {
                        objQ15 = new C2397Xb((Float) obj9, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj7, 23);
                        c7639sQ10.l0(objQ15);
                    }
                    c7639sQ10.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ15, null, false, null, null, null, null, null, null, ZF2.m(-1957736910, c7639sQ10, new C4129fI2(f6, 7)), c7639sQ10, 805306368, 510);
                    c7639sQ10.b0(756935079);
                    Object objQ16 = c7639sQ10.Q();
                    if (objQ16 == c6536oI) {
                        objQ16 = new QN2((C2628Zg2) obj4, 0);
                        c7639sQ10.l0(objQ16);
                    }
                    c7639sQ10.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ16, null, false, null, null, null, null, null, null, OP.l, c7639sQ10, 805306374, 510);
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9148y3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(3);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.V = obj6;
    }
}
