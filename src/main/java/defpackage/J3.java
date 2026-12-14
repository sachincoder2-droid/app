package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class J3 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J3(int i, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(1);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        boolean z = true;
        switch (this.P) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    Context context = this.Q;
                    AbstractC3434ch3.a = false;
                    AbstractC3434ch3.b = false;
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_safe_start", 0).edit().putLong("until", 0L).putLong("ignore_before", System.currentTimeMillis()).apply();
                        break;
                    } catch (Throwable unused) {
                    }
                    AbstractC3806e6.c("SAFE start cleared by the user — normal mode from now");
                    this.R.setValue(Boolean.FALSE);
                    GD0 gd0 = MayaForegroundService.T5;
                    GD0.l(this.Q, false);
                }
                break;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    C2215Vh1 c2215Vh1 = C2215Vh1.a;
                    Context context2 = this.Q;
                    C2215Vh1.b = 0;
                    C2215Vh1.c = false;
                    try {
                        context2.getApplicationContext().getSharedPreferences("maya_model_runtime", 0).edit().putInt("stage", 0).putLong("handled", System.currentTimeMillis()).putInt("generation", 2).apply();
                        break;
                    } catch (Throwable unused2) {
                    }
                    AbstractC3806e6.c("MODELS guard cleared by the user — every model back on from now");
                    this.R.setValue(Boolean.FALSE);
                    GD0 gd1 = MayaForegroundService.T5;
                    GD0.l(this.Q, false);
                }
                break;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Context context3 = this.Q;
                Ke3.d(context3, "keep_character", zBooleanValue);
                this.R.setValue(Ke3.b(context3));
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                this.R.setValue(bool);
                this.Q.getApplicationContext().getSharedPreferences("maya_tapsend", 0).edit().putBoolean("tap_receive_enabled", zBooleanValue2).apply();
                AbstractC9172y73.d("receive_setting on=" + zBooleanValue2);
                break;
            case 4:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                this.R.setValue(bool2);
                try {
                    this.Q.getApplicationContext().getSharedPreferences("maya_lock", 0).edit().putBoolean("auto_unlock", zBooleanValue3).apply();
                    break;
                } catch (Throwable unused3) {
                }
                break;
            case 5:
                JF2 jf2 = (JF2) obj;
                HF2 hf2 = EF2.a;
                Context context4 = this.Q;
                EF2.b = jf2;
                try {
                    context4.getApplicationContext().getSharedPreferences("maya_turn_remote", 0).edit().putString("local", jf2.O).apply();
                    break;
                } catch (Throwable unused4) {
                }
                try {
                    File file = AbstractC3806e6.a;
                    HF2 hf2B = EF2.b();
                    if (EF2.b == JF2.SERVER) {
                        str = "server";
                    } else {
                        str = "local_" + EF2.b.O;
                    }
                    AbstractC3806e6.c("TURN local " + AbstractC5550kc3.b(hf2B, str));
                    break;
                } catch (Throwable unused5) {
                }
                this.R.setValue(jf2);
                break;
            case 6:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                Context context5 = this.Q;
                Ke3.d(context5, "enabled", zBooleanValue4);
                this.R.setValue(Ke3.b(context5));
                break;
            case 7:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                Context context6 = this.Q;
                Ke3.d(context6, "keep_wake_word", zBooleanValue5);
                this.R.setValue(Ke3.b(context6));
                break;
            case 8:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                Context context7 = this.Q;
                try {
                    context7.getApplicationContext().getSharedPreferences("maya_battery_saver", 0).edit().putBoolean("keep_screen_awareness", zBooleanValue6).apply();
                    break;
                } catch (Throwable unused6) {
                }
                this.R.setValue(Ke3.b(context7));
                break;
            case 9:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                Context context8 = this.Q;
                Ke3.d(context8, "keep_guardian_monitor", zBooleanValue7);
                this.R.setValue(Ke3.b(context8));
                break;
            case 10:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                Context context9 = this.Q;
                Ke3.d(context9, "keep_character", zBooleanValue8);
                this.R.setValue(Ke3.b(context9));
                break;
            case 11:
                Uri uri = (Uri) obj;
                Context context10 = this.Q;
                if (uri != null) {
                    try {
                        context10.getContentResolver().takePersistableUriPermission(uri, 3);
                        break;
                    } catch (Throwable unused7) {
                    }
                    context10.getSharedPreferences("maya_code_export", 0).edit().putString("export_tree_uri", uri.toString()).apply();
                    this.R.setValue(Ch3.b(context10));
                    Toast.makeText(context10, AbstractC8765wc3.h(context10, R.string.toolsui_code_export_set, new Object[0]), 0).show();
                }
                break;
            case 12:
                int i = Build.VERSION.SDK_INT;
                Context context11 = this.Q;
                if (i < 34 ? i < 33 ? AbstractC4986iW.d(context11, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(context11, "android.permission.READ_MEDIA_IMAGES") != 0 : AbstractC4986iW.d(context11, "android.permission.READ_MEDIA_IMAGES") != 0 && AbstractC4986iW.d(context11, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                this.R.setValue(Boolean.valueOf(z));
                break;
            case TYPE_UINT32_VALUE:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue9 = bool3.booleanValue();
                Map map = AbstractC5257jX0.a;
                this.R.setValue(bool3);
                this.Q.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("use_for_personal_social", zBooleanValue9).apply();
                break;
            case TYPE_ENUM_VALUE:
                Boolean bool4 = (Boolean) obj;
                boolean zBooleanValue10 = bool4.booleanValue();
                Map map2 = AbstractC5257jX0.a;
                this.R.setValue(bool4);
                Context context12 = this.Q;
                context12.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("trends_daily", zBooleanValue10).apply();
                MW0.a(context12);
                break;
            case TYPE_SFIXED32_VALUE:
                Boolean bool5 = (Boolean) obj;
                boolean zBooleanValue11 = bool5.booleanValue();
                List list = AbstractC7482rp1.a;
                this.R.setValue(bool5);
                Context context13 = this.Q;
                context13.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("weekly_summary", zBooleanValue11).apply();
                MW0.a(context13);
                break;
            case 16:
                int iIntValue = ((Number) obj).intValue();
                AX0 ax0 = BX0.a;
                List list2 = AbstractC7482rp1.a;
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                interfaceC6123mk1.setValue(BX0.c(this.Q, AX0.a((AX0) interfaceC6123mk1.getValue(), (iIntValue * 5) + ((AX0) interfaceC6123mk1.getValue()).a, 0, 0, 6)));
                break;
            case TYPE_SINT32_VALUE:
                int iIntValue2 = ((Number) obj).intValue();
                AX0 ax1 = BX0.a;
                List list3 = AbstractC7482rp1.a;
                InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                interfaceC6123mk2.setValue(BX0.c(this.Q, AX0.a((AX0) interfaceC6123mk2.getValue(), 0, (iIntValue2 * 5) + ((AX0) interfaceC6123mk2.getValue()).b, 0, 5)));
                break;
            case TYPE_SINT64_VALUE:
                int iIntValue3 = ((Number) obj).intValue();
                AX0 ax2 = BX0.a;
                List list4 = AbstractC7482rp1.a;
                InterfaceC6123mk1 interfaceC6123mk3 = this.R;
                interfaceC6123mk3.setValue(BX0.c(this.Q, AX0.a((AX0) interfaceC6123mk3.getValue(), 0, 0, (iIntValue3 * 5) + ((AX0) interfaceC6123mk3.getValue()).c, 3)));
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int i2 = Build.VERSION.SDK_INT;
                Context context14 = this.Q;
                if (i2 < 34 ? i2 < 33 ? AbstractC4986iW.d(context14, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(context14, "android.permission.READ_MEDIA_IMAGES") != 0 : AbstractC4986iW.d(context14, "android.permission.READ_MEDIA_IMAGES") != 0 && AbstractC4986iW.d(context14, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                this.R.setValue(Boolean.valueOf(z));
                break;
            default:
                Boolean bool6 = (Boolean) obj;
                boolean zBooleanValue12 = bool6.booleanValue();
                this.R.setValue(bool6);
                SharedPreferences sharedPreferencesR = C4309fz1.a.r(this.Q);
                if (sharedPreferencesR != null && (editorEdit = sharedPreferencesR.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("auto_grid", zBooleanValue12)) != null) {
                    editorPutBoolean.apply();
                }
                break;
        }
        return UG2.a;
    }
}
