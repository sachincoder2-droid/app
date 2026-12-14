package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;

/* JADX INFO: renamed from: f73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4083f73 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static C6986pz0 b;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-268334795);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1219263057);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = V70.b.r(context);
                c7639sQ.l0(objQ);
            }
            V70 v70 = (V70) objQ;
            Object objI = AbstractC9355yo2.i(-1219261158, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI == obj) {
                objI = T03.h(Boolean.valueOf(v70.c()), h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1219258820, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(Boolean.valueOf(v70.a.getBoolean("_speak_asleep", true)), h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1219256420, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h(Boolean.valueOf(v70.a.getBoolean("_speak_when_silent", false)), h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-1219251428, c7639sQ, false);
            Object obj2 = objI4;
            if (objI4 == obj) {
                C3166bh2 c3166bh2 = new C3166bh2();
                C5954m70 c5954m70 = D70.o0;
                C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
                while (c2974b0K.hasNext()) {
                    D70 d70 = (D70) c2974b0K.next();
                    v70.getClass();
                    c3166bh2.put(d70, Boolean.valueOf(v70.a.getBoolean(d70.O, d70.R)));
                }
                c7639sQ.l0(c3166bh2);
                obj2 = c3166bh2;
            }
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1626307329, c7639sQ, new C3261c4(interfaceC6123mk1, v70, interfaceC6123mk2, interfaceC6123mk3, (C3166bh2) obj2, 4)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 21);
        }
    }

    public static final int b(D70 d70) {
        switch (d70.ordinal()) {
            case 0:
                return R.string.settings_safety_triggers_kind_power_connected;
            case 1:
                return R.string.settings_safety_triggers_kind_power_disconnected;
            case 2:
                return R.string.settings_safety_triggers_kind_battery_full;
            case 3:
                return R.string.settings_safety_triggers_kind_battery_low;
            case 4:
                return R.string.settings_safety_triggers_kind_battery_critical;
            case 5:
                return R.string.settings_safety_triggers_kind_power_save_on;
            case 6:
                return R.string.settings_safety_triggers_kind_power_save_off;
            case 7:
                return R.string.settings_safety_triggers_kind_headset_in;
            case 8:
                return R.string.settings_safety_triggers_kind_headset_out;
            case 9:
                return R.string.settings_safety_triggers_kind_bt_connected;
            case 10:
                return R.string.settings_safety_triggers_kind_bt_disconnected;
            case 11:
                return R.string.settings_safety_triggers_kind_wifi_connected;
            case 12:
                return R.string.settings_safety_triggers_kind_wifi_lost;
            case TYPE_UINT32_VALUE:
                return R.string.settings_safety_triggers_kind_airplane_on;
            case TYPE_ENUM_VALUE:
                return R.string.settings_safety_triggers_kind_airplane_off;
            case TYPE_SFIXED32_VALUE:
                return R.string.settings_safety_triggers_kind_silent_on;
            case 16:
                return R.string.settings_safety_triggers_kind_silent_off;
            case TYPE_SINT32_VALUE:
                return R.string.settings_safety_triggers_kind_app_installed;
            case TYPE_SINT64_VALUE:
                return R.string.settings_safety_triggers_kind_app_removed;
            default:
                throw new C6288nN();
        }
    }

    public static C4542gq2 c(EnumC4274fq2 enumC4274fq2, int i, int i2, int i3) {
        float f;
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        int iOrdinal = enumC4274fq2.ordinal() + (i < 0 ? 0 : i);
        int length = EnumC4274fq2.values().length - 1;
        if (iOrdinal > length) {
            iOrdinal = length;
        }
        EnumC4274fq2 enumC4274fq3 = EnumC4274fq2.values()[iOrdinal];
        float f2 = i2;
        int i4 = i < 0 ? 0 : i;
        if (i4 != 0) {
            f = i4 != 1 ? 0.28f : 0.72f;
        } else {
            f = 0.5f;
        }
        float f3 = f2 * f;
        float f4 = i3;
        float f5 = enumC4274fq3.Q;
        float f6 = f4 * f5;
        float f7 = enumC4274fq3.R;
        return new C4542gq2(f3, f6, f3, f4 * f7, AbstractC9316yf3.j(((i >= 0 ? i : 0) * 170) + AbstractC7404rY0.l(((f5 - f7) / 0.46f) * 380), 240L, 900L));
    }
}
